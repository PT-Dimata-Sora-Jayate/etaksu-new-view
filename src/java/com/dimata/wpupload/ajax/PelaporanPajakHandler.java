package com.dimata.wpupload.ajax;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

import com.dimata.abt_pdam.entity.abtKode.Abtkode;
import com.dimata.abt_pdam.entity.abtKode.PstAbtkode;
import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.common.entity.system.SystemProperty;
import com.dimata.dtaxintegration.entity.payment.PaymentPhr;
import com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.tagihan.TagihanDelete;
import com.dimata.dtaxintegration.session.DTaxIntegrationMonitor;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.gui.jsp.ControlLine;
import com.dimata.gui.jsp.ControlList;
import com.dimata.iklan.entity.jenis_rek.PstRekJenis;
import com.dimata.iklan.entity.jenis_rek.RekJenis;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.FRMMessage;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.saras.entity.admin.AppUser;
import com.dimata.saras.entity.admin.PstAppUser;
import com.dimata.util.Command;
import com.dimata.util.Formater;
import com.dimata.webclient.AppSetting;
import com.dimata.webclient.EchoTagihanDeleteById;
import com.dimata.webclient.EchoTest;
import com.dimata.wponline.entity.abt.ABTJenis;
import com.dimata.wponline.entity.abt.ABTMasterDetail;
import com.dimata.wponline.entity.abt.AbtMasterMain;
import com.dimata.wponline.entity.abt.PstABTJenis;
import com.dimata.wponline.entity.abt.PstABTMasterDetail;
import com.dimata.wponline.entity.abt.PstAbtMasterMain;
import com.dimata.wpupload.email.Email;
import com.dimata.wpupload.email.PstEmail;
import com.dimata.wpupload.email.emailconf;
import com.dimata.wpupload.entity.compareesptpd.CompareEsptpd;
import com.dimata.wpupload.entity.compareesptpd.PstCompareEsptpd;
import com.dimata.wpupload.entity.esptpd.CountBunga;
import com.dimata.wpupload.entity.esptpd.ESPTPD;
import com.dimata.wpupload.entity.esptpd.Mapping_pajak;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import static com.dimata.wpupload.entity.esptpd.PstESPTPD.TBL_ESPTPD;
import com.dimata.wpupload.entity.esptpd.PstViewNpwpd;
import com.dimata.wpupload.entity.wpnamabadan.NamaBadan;
import com.dimata.wpupload.entity.wpuser.PstAppUserWP;
import com.dimata.wpupload.entity.esptpd.ViewAllSimpatda;
import com.dimata.wpupload.entity.esptpd.PstViewAllSimpatda;
import com.dimata.wpupload.entity.esptpd.PstViewBelumBayar;
import com.dimata.wpupload.entity.esptpd.PstViewDenda;
import com.dimata.wpupload.entity.esptpd.PstHitungPiutang;
import com.dimata.wpupload.entity.esptpd.PstMapping_pajak;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.PstViewJenisKetetapan;
import com.dimata.wpupload.entity.esptpd.PstViewPembayaran;
import com.dimata.wpupload.entity.esptpd.ViewPembayaranSimpatda;
import com.dimata.wpupload.entity.esptpd.PstViewPembayaranSimpatda;
import com.dimata.wpupload.entity.esptpd.PstViewSudahBayar;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdDetail;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.ViewBelumBayar;
import com.dimata.wpupload.entity.esptpd.ViewDenda;
import com.dimata.wpupload.entity.esptpd.ViewJenisKetetapan;
import com.dimata.wpupload.entity.esptpd.ViewNpwpd;
import com.dimata.wpupload.entity.esptpd.ViewPembayaran;
import com.dimata.wpupload.entity.esptpd.ViewSudahBayar;
import com.dimata.wpupload.entity.esptpd.hitungDenda;
import com.dimata.wpupload.entity.esptpd.updateDenda;
import com.dimata.wpupload.entity.history.History;
import com.dimata.wpupload.entity.history.PstHistory;
import com.dimata.wpupload.entity.piutang.Piutang;
import com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha;
import com.dimata.wpupload.form.esptpd.CtrlESPTPD;
import com.dimata.wpupload.form.esptpd.FrmESPTPD;
import com.dimata.wpupload.form.esptpd.FrmReklameSkpdMain;
import com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan;
import com.dimata.wpupload.logoffice.log_office;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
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
import javax.servlet.http.HttpSession;
import org.apache.http.HttpRequest;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/**
 *
 * @author Ardiadi
 */
public class PelaporanPajakHandler extends HttpServlet {
    
    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;
    private updateDenda updatedenda;
    private SystemProperty  systemProperty;
    
    public static int DROP_DOWN_JNS_PJK = 9832;
    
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

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	response.setContentType("text/html;charset=UTF-8");
	
	
	//GET REQUEST
	int iCommand = FRMQueryString.requestCommand(request);
        
        
        
	String masaPajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]);
	String tahunPajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]);
        String npwpdpelapor = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]);
        int jmhVolume = FRMQueryString.requestInt(request, "FRM_FIELD_E_JUMLAM_OMZET_ABT");
	String npwpdId = FRMQueryString.requestString(request, "user");
        String kodeId = FRMQueryString.requestString(request, "kodeId");
        String bulan = FRMQueryString.requestString(request, "bulanwp");
        String typein = FRMQueryString.requestString(request, "FRM_DIFF_IN");
        String user = FRMQueryString.requestString(request,"username");
        String userid = FRMQueryString.requestString(request,"userid");
        String kategoriblmbayar = FRMQueryString.requestString(request,"kategori");
        String modul = FRMQueryString.requestString(request,"modul");
        
        
	int comparePeriod = 0;
        
        // start 201900523 - dedy
        if(iCommand == Command.POST){
            String pattern = "#.##";
            DecimalFormat totValfrmt = new DecimalFormat(pattern);
            
            String patterns = "###,###.###";
            DecimalFormat rupiah = new DecimalFormat(patterns);
            
            String oidbadan = FRMQueryString.requestString(request,"oidbadan");
            String dataproses = FRMQueryString.requestString(request,"dataproses");
            double totalVal = Double.valueOf(FRMQueryString.requestString(request,"totalVal"));
            String tglInput = FRMQueryString.requestString(request,"tglinput");
            
            NamaBadan entBadan = new NamaBadan();
            AbtMasterMain entAbtMasterMain = new AbtMasterMain();
            AbtMasterMain entAbtMasterMainGetTarif = new AbtMasterMain();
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
//            untuk print abt 
//            if (dataproses.equals("coutvolume")) {
//                data+="<center>\n" +
//"                                                    <table border=\"1\" width='100%'><tr>\n" +
//"                                                        <td>Volume</td>\n" +
//"                                                        <td>Harga Dasar Air (M3)</td>\n" +
//"                                                        <td>NPAT</td>\n" +
//"                                                        <td>Tarif</td>\n" +
//                                                        "<td>Pajak Terutang (Rp.)</td>"+
//                                                        "<td>Keterangan</td>"+
//"                                                    </tr>\n";
//            //get tarif abt on system prop
//            SystemProperty systemProperty = new SystemProperty();
//            Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`=504404730508748501", ""); 
//            systemProperty = (SystemProperty) listViewSysProp.get(0);
//                
//                Vector listgetabtjenis = PstNamaBadan.list(0, 0, PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"="+oidbadan+"", "");
//                 if (listgetabtjenis.size() > 0) {
//                    entBadan = (NamaBadan) listgetabtjenis.get(0);
//                    //get range
//                    Vector listtypeabt = PstAbtMasterMain.list(0, 0, PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+"="+entBadan.getAbtJenisId()+"", "");
//                    for (int i =0 ; i<=listtypeabt.size()-1;i++){
//                        entAbtMasterMain = (AbtMasterMain) listtypeabt.get(i);
//                        //get tarif
//                        Vector listtarif = PstABTMasterDetail.list(0, 0, PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_ABT_MAIN_ID]+"="+entAbtMasterMain.getOID()+" AND "+PstABTMasterDetail.fieldNames[PstABTMasterDetail.FLD_USAHA_ID]+"="+entBadan.getNbJenisUsaha()+"", "");
//                        entABTMasterDetail = (ABTMasterDetail) listtarif.get(0);
//                        //50 <= 600, 500 <= 600:100, 1000 <= 600
//                        if(entAbtMasterMain.getRANGE_END() <= partotalVal){
//                            if(entAbtMasterMain.getRANGE_END() != 0){
//                                double Npat = (entAbtMasterMain.getRANGE_END()-valtmp) * entABTMasterDetail.getAbtTarif();
//                                data +=  "<tr>"
//                                        + "<td>"+(entAbtMasterMain.getRANGE_END()-valtmp)+"</td>"
//                                        + "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"
//                                        + "<td>"+rupiah.format(Npat)+"</td>"
//                                        + "<td>"+systemProperty.getValue()+"</td>"
//                                        + "<td>"+rupiah.format((Npat * Double.valueOf(systemProperty.getValue()))/100)+"</td>"
//                                        + "<td>-</td>"
//                                       + "</tr>";
//                                
//                                total += ((entAbtMasterMain.getRANGE_END()-valtmp)*entABTMasterDetail.getAbtTarif());
//                                tPajakTerutang += (Npat * Double.valueOf(systemProperty.getValue()))/100;
//                                valtmp = entAbtMasterMain.getRANGE_END();
//                            } else {
//                                if((partotalVal-valtmp) == 0){
//                                    break;
//                                }else{
//                                    double Npat =((partotalVal-valtmp)*entABTMasterDetail.getAbtTarif());
//                                    data +=  "<tr>"
//                                            + "<td> > "+(partotalVal-valtmp)+"</td>"
//                                            + "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"
//                                            + "<td>"+rupiah.format(Npat)+"</td>"
//                                            + "<td>"+systemProperty.getValue()+"</td>"
//                                            + "<td>"+rupiah.format((Npat*Double.valueOf(systemProperty.getValue()))/100)+"</td>"
//                                            + "<td>-</td>"
//                                           + "</tr>";
//                                    total += ((partotalVal-valtmp)*entABTMasterDetail.getAbtTarif());
//                                    tPajakTerutang += (Npat*Double.valueOf(systemProperty.getValue()))/100;
//                                    break;
//                                }
//                            }
//                        } else {
//                            if((partotalVal-valtmp) == 0){
//                                break;
//                            }else{
//                                double Npat = ((partotalVal-valtmp)*entABTMasterDetail.getAbtTarif());
//                                data +=  "<tr>"
//                                        + "<td>"+(partotalVal-valtmp)+"</td>"
//                                        + "<td>"+entABTMasterDetail.getAbtTarif()+"</td>"
//                                        + "<td>"+rupiah.format(Npat)+"</td>"
//                                        + "<td>"+systemProperty.getValue()+"</td>"
//                                        + "<td>"+rupiah.format((Npat*Double.valueOf(systemProperty.getValue()))/100)+"</td>"
//                                        + "<td>-</td>"
//                                       + "</tr>";
//                                total += ((partotalVal-valtmp)*entABTMasterDetail.getAbtTarif());
//                                tPajakTerutang += (Npat*Double.valueOf(systemProperty.getValue()))/100;
//                                break;
//                            }
//                        }
////                        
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
//                    }
//                 }else{
//                 
//                 }
//                data +="\n" +
//"                                                    <tr>\n" +
//                                                        "<td colspan=\"\"></td>\n" +
//"                                                       <td colspan=\"\"></td>\n" +
//"                                                       <td colspan=\"\">Jumlah Ketetapan Pokok Pajak</td>\n" +
//                                                        "<td colspan=\"\"></td>\n" +
//                                                        "<td colspan=\"\">"+rupiah.format(tPajakTerutang)+"</td>\n" +
//                                                        "<td colspan=\"\"></td>\n" +
//"                                                    </tr>\n" +
//"                                                    <tr>\n" +
//                                                        "<td colspan=\"\"></td>\n" +
//"                                                       <td colspan=\"\"></td>\n" +
//"                                                       <td colspan=\"\">Jumlah Ketetapan Pokok Pajak</td>\n" +
//                                                        "<td colspan=\"\">a. Bunga</td>\n" +
//                                                        "<td colspan=\"\"></td>\n" +
//                                                        "<td colspan=\"\"></td>\n" +
//"                                                    </tr>\n" +
//"                                                    <tr>\n" +
//                                                        "<td colspan=\"\"></td>\n" +
//"                                                       <td colspan=\"\"></td>\n" +
//"                                                       <td colspan=\"\"></td>\n" +
//                                                        "<td colspan=\"\">b. Kenaikan</td>\n" +
//                                                        "<td colspan=\"\"></td>\n" +
//                                                        "<td colspan=\"\"></td>\n" +
//"                                                    </tr>\n" +
//"                                                    <tr>\n" +
//                                                        "<td colspan=\"\"></td>\n" +
//"                                                       <td colspan=\"\"></td>\n" +
//"                                                       <td colspan=\"\">Jumlah Keseluruhan</td>\n" +
//                                                        "<td colspan=\"\"></td>\n" +
//                                                        "<td colspan=\"\">"+rupiah.format(tPajakTerutang)+"</td>\n" +
//                                                        "<td colspan=\"\"></td>\n" +
//"                                                    </tr>\n" +
//"                                                    <tr>\n" +
//                                                        "<td colspan='2'><center>Dengan huruf</center></td>\n" +
//"                                                       <td colspan='4'></td>\n" +
//"                                                    </tr>\n" +
//"                                                </center>";
//                
//                pajak = (total*20)/100;
//                
//                ja.put(data);
//                array.put(""+rupiah.format(pajak));
//                try {
//                    result.put("datatable",ja);
//                    result.put("jmlpajak",array);
//                } catch (JSONException ex) {
//                    Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
//                }
//                response.getWriter().print(result);
//            }
//        }
        if (dataproses.equals("coutvolume")) { 
            //get tarif aktif
            String wrClauseGetTarif = " "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+"=99";
            wrClauseGetTarif += " AND "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" <= '"+tglInput+"'";
            wrClauseGetTarif += " ORDER BY `START_DATE` DESC LIMIT 1 ";
            Vector getTarifAbt = PstAbtMasterMain.list(0, 0, wrClauseGetTarif, "");
            if(getTarifAbt.size()>0){
                entAbtMasterMainGetTarif = (AbtMasterMain) getTarifAbt.get(0);
            }
             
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
                    String wrClause = " "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_ABT_JANGKAUAN]+"="+entBadan.getAbtJenisId()+"";
                    wrClause += " AND "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_START_DATE]+" <= '"+tglInput+"'";
                    wrClause += " AND "+PstAbtMasterMain.fieldNames[PstAbtMasterMain.FLD_PARENT_ABT]+" = '"+entAbtMasterMainGetTarif.getOID()+"'";
                    Vector listtypeabt = PstAbtMasterMain.list(0, 0, wrClause, "");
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
        if(iCommand == Command.SAVE_TANGGAL && modul.equals(""+Command.MOD_TANGGAL_TERIMA)){
            String dataOid = FRMQueryString.requestString(request,"DataOid");
            String tanggalTerima = FRMQueryString.requestString(request,FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TANGGAL_TERIMA]);
            String jatuhTempo = FRMQueryString.requestString(request,FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_JATUH_TEMPO]);

            try {
                ESPTPD entEsptpd = new ESPTPD();
                DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
                entEsptpd.setTanggal_terima(format.parse(tanggalTerima));
                entEsptpd.setJatuh_tempo(format.parse(jatuhTempo));
                entEsptpd.seteOid(Long.valueOf(dataOid));
                long status = PstESPTPD.updateJatuhTempo(entEsptpd, user, userid);
                if(status == 0){
                    response.getWriter().print(""+Command.SAVE);
                }
            } catch (Exception e) {
            }
        }
        if(iCommand == Command.SHOW_MODAL && modul.equals(""+Command.MOD_TANGGAL_TERIMA)){
            String dataOid = FRMQueryString.requestString(request,"DataOid");
            ESPTPD entEsptpd = new ESPTPD();
            Vector listData = PstESPTPD.list(0, 0, PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"="+dataOid, "");
            if(listData.size()>0){
                entEsptpd = (ESPTPD) listData.get(0);
            }
            String Datahtml = "<div class='form-horizontal'> \n" +
                    "                                    <div class='control-group'> \n" +
                    "                                        <label class='control-label' FOR='FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]' >Tanggal Terima</label> \n" +
                    "                                        <div class='controls'> \n" +
                                                                "<input TYPE='hidden' id='oidPembayaran'  NAME='oidPembayaran' class='span4' VALUE='"+dataOid+"'> \n" +
                    "                                            <input TYPE='Date' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TANGGAL_TERIMA]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TANGGAL_TERIMA]+"' class='span4' VALUE='"+entEsptpd.getTanggal_terima()+"'> \n" +
                    "                                        </div> \n" +
                    "                                    </div>"+
                    "                                     <div class='control-group'> \n" +
                    "                                        <label class='control-label' FOR='FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]' >Jatuh Tempo</label> \n" +
                    "                                        <div class='controls'> \n" +
                    "                                            <input TYPE='Date' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_JATUH_TEMPO]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_JATUH_TEMPO]+"' class='span4' VALUE='"+entEsptpd.getJatuh_tempo()+"' readonly> \n" +
                    "                                        </div> \n" +
                    "                                    </div>\n" +
                    "                                </div>";
            response.getWriter().print(Datahtml);
        }
        if(iCommand == Command.LIST && !kodeId.equals(null)){
            try {
                Vector listESPTPD = PstESPTPD.list(0, 0, "KODE_ID_ESPTPD='"+kodeId+"'", "");
                if(listESPTPD.size()>0){
                    try{
                        ESPTPD entSPTPD = (ESPTPD)listESPTPD.get(0);
                        entSPTPD.setOID(Long.valueOf(kodeId));
                        entSPTPD.setStatusDoc(1);
                        long oid = PstESPTPD.updateStatusDoc(entSPTPD);
                        
                    }catch(Exception ec){
                        
                    }
                }
            } catch (Exception exc) {
            }
            
        }
        // end 201900523 - dedy
        //20191122 - 2017132
        if (iCommand == Command.GENERATESSPD) {
             //respons
            String UserAction = FRMQueryString.requestString(request,"Dthistory");
            JSONObject Jrespon = new JSONObject();
            JSONArray Jstatus = new JSONArray();
            JSONArray jdataAll = new JSONArray();
            JSONArray JdataScc = new JSONArray();
            JSONArray JdataFld = new JSONArray();
            
            String dataUpdate = generateSSpd(UserAction);
            String statusUpdate[] = dataUpdate.split("-");
            
            Jstatus.put(Command.UPDATE_SUCCES);
            JdataScc.put(statusUpdate[0]);
            JdataFld.put(statusUpdate[1]);
            jdataAll.put(statusUpdate[2]);
            
            try {
                Jrespon.put("status", Jstatus);
                Jrespon.put("dataScc", JdataScc);
                Jrespon.put("dataFld", JdataFld);
                Jrespon.put("dataAll", jdataAll);
            } catch (Exception e) {
                System.out.println("com.dimata.wpupload.ajax.PelaporanPajakHandler.processRequest()");
                System.out.println(e);
            }
            response.getWriter().print(Jrespon);
        }
        //end 20191122 - 2017132
        //==============validate dropdown jenis usaha========================== 
        else if(iCommand == 1910){
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray Jdata = new JSONArray();
            
            String oid_periode = FRMQueryString.requestString(request,"oid_periode");//odi periode 
            String nStrategis = FRMQueryString.requestString(request,"nStrategis");//nilai Strategis
            String data = "";
            data += "<option value=\"\" selected=\"\">--- pilih ---</option>";
            Vector getData = PstRekJenis.getPeriode(Long.valueOf(oid_periode),nStrategis);
            if (getData.size() > 0) {
                for (int i = 0; i <=getData.size()-1; i++) {
                    RekJenis entRekJenis = (RekJenis) getData.get(i);
                    data += "<option value='"+entRekJenis.getOID()+"'>"+entRekJenis.getNama_rek_jenis()+"</option>";
                }
            }else{ data = "<option value='0'>Data Tidak Relevan(Kosong)</option>"; }
            
            Jdata.put(data);
            
            try {
                Jrespon.put("dDropdown", Jdata);
            } catch (JSONException ex) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //==========end validate dropdown jenis usaha==========================

        else if(iCommand == 2321){//cek massa pajak
            JSONObject result = new JSONObject();
            result = cekmasapajak(request, response, Long.parseLong(kodeId),bulan,kategoriblmbayar);
            response.getWriter().print(result);
        }else if(iCommand == Command.UPDATE_DENDA){//update denda
            JSONObject result = new JSONObject();
            result = updatedendaauto(request, response, user, userid);
            response.getWriter().print(result);
        }else if(iCommand == Command.AUTO_COMPLETE){//search npwpd
            JSONObject result = new JSONObject();
            String npwpd = request.getParameter("npwpddata");
//            result = listViewNpwpd(request,response,npwpdconvert(npwpd));
            result = listViewNpwpd(request,response,npwpd);
            response.getWriter().print(result);
        }else if(iCommand == Command.ABT_JENIS_D_DOWN){//tampil abt jenis
            JSONObject result = new JSONObject();
            String level = request.getParameter("level");
            result = listAbtJenis(request, response,level);
            response.getWriter().print(result);
        }else if(iCommand == 1223){//tampil jenis ketetapan
            JSONObject result = new JSONObject();
            String level = request.getParameter("level");
            result = listJenisKetetapan(request, response,level);
            response.getWriter().print(result);
        }else if(iCommand == DROP_DOWN_JNS_PJK){//tampil jenis pajak
            JSONObject result = new JSONObject();
            result = listJenisPajak(request, response);
            response.getWriter().print(result);
        }else if(iCommand == 1224){//mengambil jumlah piutang
            JSONObject result = new JSONObject();
            result = listPiuatng(request, response);
            response.getWriter().print(result);
        }else if(iCommand == 1225){//membuat form pada official
            JSONObject result = new JSONObject();
            JSONArray array = new JSONArray();JSONArray array2 = new JSONArray();
            JSONObject resultfnhs = new JSONObject();
            String pattern = "#.##";
            DecimalFormat decimalFormat = new DecimalFormat(pattern);
            
            
            int massaangsur = Integer.parseInt(request.getParameter("mssaangsur"));
            int massaangsurbln = massaangsur;
            int jmlhangsur = Integer.valueOf(request.getParameter("jmlhangsur"));
            int tahunnow = Integer.valueOf(request.getParameter("tahunnow"));
            
            double totpiutang = (Double.valueOf(request.getParameter("totpiutang"))/jmlhangsur);
            String beforeutang = decimalFormat.format(totpiutang);
            String strArray[] = beforeutang.split(",");
            String afterutang = "";
            for(int i=0; i < strArray.length; i++){
                afterutang += strArray[i];
            }
            
            String frm = "";
            String ket = "angsuran pada bulan ";
            
            
            for(int k = 1;k <= jmlhangsur;k++){
                frm +="<div class='mb-12 row mt-4' >";
                frm +="<div class='col-sm-3'>";
                frm +=  "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_FRMANGSUR] +""+k+"'>Angsuran "+k+"</label>";
                frm +="</div>";
                frm +="<div class='col-sm-8'>";
                if(massaangsur>=12){
                    massaangsur = 0;
                    ket +=""+indoMonth[11]+",";
                    massaangsurbln = 0; 
                    frm +="<input value='"+tahunnow+"' type='hidden' id='FRM_TAHUN_ANGSUR"+k+"' name='FRM_TAHUN_ANGSUR"+k+"' class='span4' >";
                    frm +="<input value='12' type='hidden' id='FRM_BULAN_ANGSUR"+k+"' name='FRM_BULAN_ANGSUR"+k+"' class='span4' >";
                    tahunnow = tahunnow+1;
                }else{
                    if(massaangsurbln>=12){
                        frm +="<input value='"+tahunnow+"' type='hidden' id='FRM_TAHUN_ANGSUR"+k+"' name='FRM_TAHUN_ANGSUR"+k+"' class='span4' >";
                        frm +="<input value='"+massaangsurbln+"' type='hidden' id='FRM_BULAN_ANGSUR"+k+"' name='FRM_BULAN_ANGSUR"+k+"' class='span4' >";
                        massaangsurbln = 0;
                        if (massaangsurbln==12) {
                            ket +=""+indoMonth[0]+",";
                        }else if(massaangsurbln==0){
                            ket +=""+indoMonth[11]+",";
                        }else{
                            ket +=""+indoMonth[massaangsurbln]+",";
                        }
                        tahunnow = tahunnow+1;
                    }else{
                        String bln = "";
                        int btsbln = massaangsurbln;
                        ket +=""+indoMonth[massaangsurbln-1]+",";
                        if(btsbln<10){
                            bln = "0"+btsbln;
                        }else{
                            bln = ""+btsbln;
                        }
                        frm +="<input value='"+tahunnow+"' type='hidden' id='FRM_TAHUN_ANGSUR"+k+"' name='FRM_TAHUN_ANGSUR"+k+"' class='span4' >";
                        frm +="<input value='"+bln+"' type='hidden' id='FRM_BULAN_ANGSUR"+k+"' name='FRM_BULAN_ANGSUR"+k+"' class='span4' >";
                    }
                }
                frm +="<input value='"+afterutang+"' type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_FRMANGSUR]+""+k+"' name='"+ FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_FRMANGSUR]+""+k+"' class='form-control form-control-sm' >";
                frm +="</div>";
                frm +="</div>";
                massaangsurbln++;
            }
            array2.put(ket);
            
//            for(int i = 1;i<=jmlhangsur;i++){
//                
//                frm +="<div class='control-group' >";
//                frm +="<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_FRMANGSUR] +""+i+"'>Angsuran "+i+"</label>";
//                frm +="<div class='controls'>";
//                frm +="<input value='' type='text' id='FRM_BULAN_ANGSUR' name='FRM_BULAN_ANGSUR"+i+"' class='span4' >";
//                frm +="<input value='"+df.format(totpiutang)+"' type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_FRMANGSUR] +"' name='"+ FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_FRMANGSUR]+""+i+"' class='span4' >";
//                frm +="</div>";
//                frm +="</div>";
//            }
            array.put(frm);
            
            try {
                result.put("frmdata",array);
                result.put("keterangan",array2);
            } catch (JSONException ex) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(result);
        }else if(iCommand == 1226){
            String pattern = "###,###.###";
            DecimalFormat decimalFormat = new DecimalFormat(pattern);
            String data = request.getParameter("jlhansur");
            int jlhansur = Integer.parseInt(request.getParameter("ansuran"))-1;
            double jlmhpiutang = Double.parseDouble(request.getParameter("totpiutang"));
            
            String strArray[] = data.split(",");
            double balance = 0;
            for(int i = 0;i<=jlhansur;i++){
                balance = balance + Double.parseDouble(strArray[i]);
            }
            response.getWriter().print(decimalFormat.format(balance-jlmhpiutang));
        }
        
        if(!masaPajak.equals("") && !masaPajak.equals(null)){
            if(Integer.parseInt(masaPajak) >= 10){
                masaPajak = masaPajak;
                comparePeriod = Integer.parseInt(tahunPajak+""+masaPajak);
            }else{
                comparePeriod = Integer.parseInt(tahunPajak+"0"+Integer.parseInt(masaPajak));
                masaPajak = "0"+Integer.parseInt(masaPajak);
            }
        }else{
            masaPajak = "1";
        }
	
	int currentPeriod = Integer.parseInt(Formater.formatDate(new Date(), "yyyyMM"));
	
	HttpSession session = request.getSession();
	String approot = FRMQueryString.requestString(request, "approot");
	String[] indoMonth = {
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
	
	String masaPajakDisplay = indoMonth[Integer.parseInt(masaPajak)-1];
	String msgString = "";
	int iErrCode = FRMMessage.NONE;
	
	//GET CURRENT MONTH
	Calendar cal = Calendar.getInstance();
	cal.setTime(new Date());
	int month = cal.get(Calendar.MONTH);
	
	
	//GET CURRENT YEAR
	int currentYearCheck = Calendar.getInstance().get(Calendar.YEAR);
	
	CtrlESPTPD ctrlESPTPD = new CtrlESPTPD(request);
        PelaporanPajakHandler pelaporan = new PelaporanPajakHandler();
	ControlLine ctrLine = new ControlLine();
        ESPTPD listprint = new ESPTPD();
        
        if (iCommand == Command.SAVE) {
            if (typein.equals("01")) {
               int angsuran = Integer.parseInt(FRMQueryString.requestString(request, "JUMLAM_ANGSURAN"));
               long id_badan = Long.parseLong(request.getParameter("FRM_FIELD_ID_NAMA_BADAN"));
               iErrCode = ctrlESPTPD.action(Command.EDIT, 0, request,0,id_badan,0,user,userid,"");

               for(int i = 1;i<=angsuran;i++){
                   try {
                       iErrCode = pelaporan.generateOid(request, response, iCommand, i, ctrlESPTPD,user,userid,listprint);
                   } catch (JSONException ex) {
                       Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                   }
               }

           }else{
               try {
                   iErrCode = pelaporan.generateOid(request, response, iCommand, 0, ctrlESPTPD,user,userid,listprint);
                   msgString = ctrlESPTPD.getMessage();//get message
   //                if (msgString.equals("SUCCESS") && typein.equals("02") ) {
   //                    String Eemail = request.getParameter("REQUEST_FRM_EMAIL");
   //                    String targetemail = request.getParameter("FRM_EMAIL");
   //                    String id_badan = request.getParameter("FRM_FIELD_ID_NAMA_BADAN");
   //                    String kategori = "0";
   //                    try {
   //                        SendeMail(targetemail, Eemail,npwpdpelapor,id_badan,kategori,"1","");
   //                    } catch (JSONException ex) {
   //                        Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
   //                    }
   //                }
               } catch (JSONException ex) {
                   Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
               }
           }
        }
	FrmESPTPD frmESPTPD = ctrlESPTPD.getForm();
	
	ESPTPD esptpd = ctrlESPTPD.getESPTPD();
	
        msgString = ctrlESPTPD.getMessage();//get message
	
	String returnData ="";
        
        JSONObject result = new JSONObject();
        
        
        
        
	if(iCommand == Command.SAVE && npwpdId != null){
//                if(comparePeriod <= currentPeriod){
                    if(msgString.equals("EXIST")){
                        returnData+=""
                                + "<h3 class='alert alert-error'><i class='icon icon-warning-sign'></i> Gagal Menyimpan Laporan Pajak</h3>"
                                + "<p>"
                                + "Laporan pajak anda dengan masa pajak bulan <b>"+masaPajakDisplay+"</b> dan tahun pajak <b>"+tahunPajak+"</b> sudah ada, mohon cek kembali laporan pajak anda<br><br>"
                                + "Daftar laporan pajak anda dapat dilihat pada halaman <b><a href='"+approot+"/wpupload/wp-listlaporan.jsp'>Daftar Pelaporan Pajak</a></b>"
                                + "</p>"
                                + "<input type='hidden' name='messageString' value='"+msgString+"' id='msgString'>"
                                + "<input type='hidden' name='npwpdpajaklapor' value='"+npwpdpelapor+"' id='npwpdpajaklapor'>"
                                + "<input type='hidden' name='masapajaklapor' value='"+masaPajak+"' id='masapajaklapor'>"
                                + "<input type='hidden' name='rootpro' value='"+approot+"' id='rootpro'>"
                                + "<input type='hidden' name='tahunpajaklapor' value='"+tahunPajak+"' id='tahunpajaklapor'>"
                                + "<input type='hidden' name='jmhVolume' value='"+jmhVolume+"' id='jmhVolume'>"
                                + "<input type='hidden' name='dataoid' value='0' id='dataoid'>";
                    }else{
                        returnData += "<h3 class='alert alert-success'><i class='icon icon-ok'></i> Berhasil Menyimpan Laporan Pajak</h3>"
                                + "<p>"
                                + "Laporan pajak anda dengan masa pajak bulan <b>"+masaPajakDisplay+"</b> dan tahun pajak <b>"+tahunPajak+"</b> berhasil disimpan<br><br>"
                                + "Daftar laporan pajak anda dapat dilihat pada halaman <b><a href='"+approot+"/wpupload/wp-listlaporan.jsp'>Daftar Pelaporan Pajak</a></b>"
                                + "</p>"
                                + "<br><br>"
                                + "<input type='hidden' name='messageString' value='"+msgString+"' id='msgString'>"
                                + "<input type='hidden' name='npwpdpajaklapor' value='"+npwpdpelapor+"' id='npwpdpajaklapor'>"
                                + "<input type='hidden' name='masapajaklapor' value='"+masaPajak+"' id='masapajaklapor'>"
                                + "<input type='hidden' name='rootpro' value='"+approot+"' id='rootpro'>"
                                + "<input type='hidden' name='jmhVolume' value='"+jmhVolume+"' id='jmhVolume'>"
                                + "<input type='hidden' name='tahunpajaklapor' value='"+tahunPajak+"' id='tahunpajaklapor'>"
                                + "<input type='hidden' name='dataoid' value='"+listprint.geteOid()+"' id='dataoid'>";
                        
                        String Eemail = request.getParameter("REQUEST_FRM_EMAIL");
                        String targetemail = request.getParameter("FRM_EMAIL");
                        String id_badan = request.getParameter("FRM_FIELD_ID_NAMA_BADAN");
                        String kategori = "0";
                        if (typein.equals("04")) {
                            try {
                                SendeMail(targetemail, Eemail,npwpdpelapor,id_badan,kategori,"1","");
                            } catch (JSONException ex) {
                                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                            }
                        }
                        
                    }
//                }else{
//                    returnData+=""
//                            + "<h3 class='alert alert-error'><i class='icon icon-warning-sign'></i> Gagal Menyimpan Laporan Pajak</h3>"
//                            + "<p>"
//                            + "Tidak bisa menyimpan laporan pajak anda pada periode berjalan dan periode kedepan<br>"
//                            + "Periode berjalan saat ini adalah <b>"+indoMonth[month]+" "+currentYearCheck+"</b>"
//                            + "</p>"+
//                            "<input type='hidden' name='messageString' value='notok' id='msgString'>"
//                            + "<input type='hidden' name='npwpdpajaklapor' value='"+npwpdpelapor+"' id='npwpdpajaklapor'>"
//                            + "<input type='hidden' name='masapajaklapor' value='"+masaPajak+"' id='masapajaklapor'>"
//                            + "<input type='hidden' name='tahunpajaklapor' value='"+tahunPajak+"' id='tahunpajaklapor'>"
//                            + "<input type='hidden' name='jmhVolume' value='"+jmhVolume+"' id='jmhVolume'>"
//                            + "<input type='hidden' name='rootpro' value='"+approot+"' id='rootpro'>";
//                }
                
            try {
                result.put("respon",returnData);
                result.put("dataoid",listprint.geteOid());
                
                
            } catch (JSONException ex) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(result);
                
	}else if(iCommand == Command.NONE && npwpdId != null){
	    Vector listNamaBadan = new Vector(1,1);
	    Vector listESPTPD = new Vector (1,1);
            Vector listCompareESPTPD = new Vector(1,1);
            
	    ESPTPD getEsptpd = new ESPTPD();
	    NamaBadan namaBadan = new NamaBadan();
            CompareEsptpd compareEsptpd = new CompareEsptpd();
            double jumlahService=0;
            

	    listNamaBadan = PstNamaBadan.listJoin(0, 0, 
		    "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+ npwpdId+"'", "");

	    //listESPTPD = PstESPTPD.listJoin(0, 0, 
		   // "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+ npwpdId+"' "
		    //+ "AND sptpd."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+masaPajak+"' "
		    //+ "AND sptpd."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+tahunPajak+"'", "");
            listCompareESPTPD = PstCompareEsptpd.listJoin(0, 0, "viewUser."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+npwpdId+"' and sptpd."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+masaPajak+"' and sptpd."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+tahunPajak+"'","","","0","0");
	
	    if(listNamaBadan.size() != 0){
		namaBadan = (NamaBadan) listNamaBadan.get(0);
	    }

	    //if(listESPTPD.size() != 0){
		//esptpd = (ESPTPD) listESPTPD.get(0);
	    //}
            if (listCompareESPTPD.size()!=0){
                compareEsptpd = (CompareEsptpd) listCompareESPTPD.get(0);
                
                //add opie-eyek tambahan kolom untuk input service tax
                if(compareEsptpd.getCompareEServiceTax()!=0){
                    jumlahService = compareEsptpd.getCompareEServiceTax() * compareEsptpd.getCompareETarif();
                }else{
                    jumlahService=0;
                }
            }
	    
	    returnData+=
	    
	    "<div class='row'>"
		+ "<div class='100%' style='margin-left:25px;'>"
		    + "<div class='widget'>"
			+ "<div class='widget-header'>"
			    + "<i class='icon icon-info-sign'></i> "
			    + "<h3>INFORMASI NAMA BADAN</h3>"
			+ " </div>"
			+ "<div class='widget-content'>"
			    + "<div class='form-horizontal'>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]+"'>No NPWPD</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NPWPD]+"' class='span4' value='"+namaBadan.getNbNPWPD()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA]+"'>Nama Wajib Pajak</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA]+"' class='span4' value='"+namaBadan.getNbNama()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN]+"'>Nama Badan</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_NAMA_BADAN]+"' class='span4' value='"+namaBadan.getNbNamaBadan()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT]+"'>Alamat</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_ALAMAT]+"' class='span4' value='"+namaBadan.getNbAlamat()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN]+"'>Kelurahan</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KELURAHAN]+"' class='span4'  value='"+namaBadan.getNbKelurahan()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN]+"'>Kecamatan</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KECAMATAN]+"' class='span4' value='"+namaBadan.getNbKecamatan()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN]+"'>Kabupaten</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+ FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KABUPATEN]+"' class='span4' value='"+namaBadan.getNbKabupaten()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_REKAM]+"'>Tanggal Rekam</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_REKAM]+"' name='"+ FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TGL_REKAM] +"' class='span4' value='"+Formater.formatDate(compareEsptpd.getCompareETglRekam(), "yyyy-MM-dd")+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+ FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_REKAM] +"'>User ID Rekam</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_REKAM]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_REKAM]+"' class='span4' value='"+compareEsptpd.getCompareEIdRekam()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"
			    + "</div>"
			+ "</div>"
		    + "</div>"
		    + "<div class='widget'>"
			+ "<div class='widget-header'>"
			    + "<i class='icon icon-info-sign'></i>"
			    + "<h3>INFORMASI PENTING</h3>"
			+ "</div>"
			+ "<div class='widget-content'>"
			    + "<div class='form-horizontal'>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_USAHA]+"'>Pajak</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_USAHA]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_USAHA]+"' class='span1' readonly='readonly' value='"+compareEsptpd.getCompareEKodePajak()+"'> &nbsp; "
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_JENIS_USAHA]+"' class='span3' readonly='readonly' value='"+namaBadan.getNbJenisUsaha()+"'>"
				    + "</div>"
				+ "</div>" 
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]+"'>Rekening</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KODE_JENIS_WP]+"' class='span1' readonly='readonly' value='"+compareEsptpd.getCompareENoRekening()+"'> &nbsp; "
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_SUBJENIS_WP]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_SUBJENIS_WP]+"' class='span3' readonly='readonly' value='"+compareEsptpd.getCompareENoSubrekening()+"'>"
				    + "</div>"
				+ "</div>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KD_LOKASI]+"'>Sub Lokasi</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KD_LOKASI]+"' name='"+FrmNamaBadan.fieldNames[FrmNamaBadan.FRM_FIELD_KD_LOKASI]+"' class='span1' value='"+compareEsptpd.getCompareEKodeLokasi()+"' > &nbsp; "
					+ "<input type='text' id='sublokasi' name='sublokasi' class='span3'>"
				    + "</div>"
				+ "</div>"
			    + "</div>"
			+ "</div>"
		    + "</div>"
		    +"</div>"
		+ "<div class='100%' style='margin-left:25px;'>"
		    + "<div class='widget'>"
			+ "<div class='widget-header'>"
			    + "<i class='icon icon-reorder'></i>" 
			    + "<h3>PELAPORAN PAJAK</h3>"
			+ "</div>"
			+ "<div class='widget-content'>"
			    + "<div class='form-horizontal'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"' value='"+compareEsptpd.getCompareENpwpd()+"'>"
				+ "<input type='hidden' name='command' value='"+Command.SAVE+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NIP_REKAM]+"' value='"+compareEsptpd.getCompareENIPRekam()+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NIP_UBAH]+"' value='"+namaBadan.getNbNip()+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_REKAM]+"' value='"+compareEsptpd.getCompareEIdRekam()+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_ID_UBAH]+"' value='"+namaBadan.getNbUserId()+"'>"   
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_PAJAK]+"' value='"+compareEsptpd.getCompareEKodePajak()+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_REKENING]+"' value='"+compareEsptpd.getCompareENoRekening()+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SUBREKENING]+"' value='"+compareEsptpd.getCompareENoSubrekening()+"'>"
				+ "<input type='hidden' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_LOKASI]+"' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KODE_LOKASI]+"' value='"+compareEsptpd.getCompareEKodeLokasi()+"'>"
				+ "<input type='hidden' name='approot' value='11."+approot+"'>"
				+ "<div class='control-group'>"
				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD]+"'>No PTPD</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NO_SPTPD]+"' class='span4' disabled='true' value='"+compareEsptpd.getCompareENoSPTPD()+"'>"
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-1'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]+"'>Masa Pajak</label>"
				    + "<div class='controls'>";
					    
					    String monthDisplay = "";
					    if(Integer.parseInt(masaPajak)<10){
						monthDisplay="0"+Integer.parseInt(masaPajak);
					    }else{
						monthDisplay=""+Integer.parseInt(masaPajak);
					    }


					    Vector month_key = new Vector(1,1);
					    Vector month_value = new Vector(1,1);
					    
					    for(int i=0;i<12;i++){
						
						int getDisplayKey = i+1;
						if(Integer.parseInt(masaPajak) == getDisplayKey){
						    if(getDisplayKey<10){
							month_key.add("0"+getDisplayKey);
						    }else{
							month_key.add(""+getDisplayKey);
						    }
						    month_value.add(""+indoMonth[i]);
						}
					    }
					    returnData+=ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK], null, monthDisplay, month_key, month_value, "required='required' readonly", "span4");
				    returnData+=
				    "</div>"
				+ "</div> "

				+ "<div class='control-group' id='target-2'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]+"'>Tahun</label>"
				    + "<div class='controls'>";
					    int currentYear = Integer.parseInt(tahunPajak);
					    Vector years_key = new Vector(1,1);
					    Vector years_value = new Vector(1,1);
					    for(int i=currentYear-5;i<=currentYear;i++){
						if(currentYear == i){
						years_key.add(""+i);
						years_value.add(""+i);
						}
					    }
					    
					    returnData+=ControlCombo.drawBootsratap(FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK], null, String.valueOf(currentYear), years_key, years_value, "required='required' readonly", "span4");
				    returnData+=""
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-3'>"

				    + "<label class='control-label' for='jatuh_tempo'>Tanggal Jatuh Tempo</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='jatuh_tempo' name='jatuh_tempo' class='span4' readonly='readonly' required='required'>"
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-4'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"'>Jumlah Omset</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"' class='span4 calPajak inputform'  value='"+compareEsptpd.getCompareEJumlahOmzet()+"'>"
				    + "</div>"
				+ "</div>"
                                            
                                //update opie-eyek tambah jumlah service
                               + "<div class='control-group' id='target-5'>"
				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE]+"'>Jumlah Service</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE]+"' class='span4 calPajak inputform'  value='"+Formater.formatNumber(jumlahService, "###.###")+"'>"
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-6'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF]+"'>Tarif</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF]+"' class='span4 calPajak' required='required' value='"+compareEsptpd.getCompareETarif()+"' readonly='readonly'>"
				    + "</div>"
				+ "</div> "

				+ "<div class='control-group' id='target-7'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"'>Jumlah Pajak</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"' class='span4 calPajak' required='required' value='"+Formater.formatNumber(compareEsptpd.getCompareEJumlahPajak(), "###.###")+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-8'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"'>Service Tax</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"' class='span4 calPajak' required='required' value='"+Formater.formatNumber(compareEsptpd.getCompareEServiceTax(), "###.###")+"' readonly='readonly' >"
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-9'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"'>Harus Dibayar</label>"
				    + "<div class='controls'>"
					+ "<input type='text' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"' class='span4' required='required' value='"+Formater.formatNumber(compareEsptpd.getCompareEHarusBayar(), "###.###")+"' readonly='readonly'>"
				    + "</div>"
				+ "</div>"

				+ "<div class='control-group' id='target-10'>"

				    + "<label class='control-label' for='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN]+"'>Keterangan</label>"
				    + "<div class='controls'>"
					+ "<textarea id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN]+"' name='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_KETERANGAN]+"' class='span4 inputform' >"+compareEsptpd.getCompareEKeterangan()+"</textarea>"
				    + "</div>"
				+ "</div>"
				

			    + "</div>"
			+ "</div>"

		   + "</div>"

		+ "</div>"

	    + "</div>";
	}else if(iCommand == Command.SHOWTYPBAYAR && npwpdId != null){
            int typbayar = FRMQueryString.requesttypelaor(request);
            if(typbayar == 0){
                returnData = ""; 
           }else if(typbayar == 1){
            }else if(typbayar == 2){
            }
        }else if(iCommand == 1345){
            ESPTPD ubahlapor = new ESPTPD();
            Vector listlapor = PstESPTPD.list(0,0,"`KODE_ID_ESPTPD`="+userid+"","");
            if(listlapor.size()>0){
                ubahlapor= (ESPTPD) listlapor.get(0);
            }
            
            ViewBelumBayar viewBelumBayar = new ViewBelumBayar();
            Vector listnama = PstViewBelumBayar.listJoin(0,0,"`KODE_ID_ESPTPD`="+userid+"","");
            if(listnama.size()>0){
                viewBelumBayar= (ViewBelumBayar) listnama.get(0);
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
                jmlhOmset = viewBelumBayar.getHARUS_DIBAYAR();
            }else{
                jmlhOmset = viewBelumBayar.getOMSET();
            }
            //services
            double dataServices = 0;
            double services = 0;
            if(viewBelumBayar.getSERVICE()!=0){
                dataServices = (viewBelumBayar.getSERVICE()/entNamaBadan.getNbTarif())*100;
                services = (dataServices == Double.NaN) ?  0 : dataServices;
            }
            
            //change title omset
            String titleOmset = "Jumlah Omset";
            if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_ABT)){
                titleOmset = "Total Volume";
            }
            
            String form = "";
            form +="<div class='form-horizontal'> "
                    + "<div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"' >NPWPD</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='hidden' id='jenisWp' NAME='jenisWp' class='span4' VALUE='"+entNamaBadan.getNbKDJenisWP()+"'> \n" +
"                                            <input TYPE='hidden' id='getOid' NAME='getOid' class='span4' VALUE='"+userid+"'> \n" +
"                                            <input TYPE='hidden' id='badanid' NAME='badanid' class='span4' VALUE='"+viewBelumBayar.getID_BADAN()+"'> \n" +
"                                            <input TYPE='hidden' id='oid_badan' NAME='oid_badan' class='span4' VALUE='"+viewBelumBayar.getID_BADAN()+"'> \n" +        
"                                            <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_NPWPD]+"' class='span4' VALUE='"+ubahlapor.getENPWPD()+"' required='required' readonly> \n" +
"                                        </div> \n" +
"                                    </div>\n" +
"                                      <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='nama' >Nama</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='TEXT' id='nama'  NAME='nama' class='span4' VALUE='"+viewBelumBayar.getNama()+"' required='required' readonly> \n" +
"                                        </div> \n" +
"                                    </div>\n" ;
form +="                                      <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]+"' >Tahun</label> \n" +
"                                        <div class='controls'> \n";
                                            
                                            int currentYear =  cal.get(Calendar.YEAR);
                                            Vector years_key = new Vector(1,1);
                                            Vector years_value = new Vector(1,1);
                                            for(int i=currentYear-5;i<=currentYear;i++){
                                                years_key.add(""+i);
                                                years_value.add(""+i);
                                            }
                                            form += ControlCombo.drawBootsratap("edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK] ,"", ubahlapor.getETahunPajak(), years_key, years_value, "required='required'", "span4 period");
form +="                                        </div> \n" +
"                                    </div>";
form +="                                       <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]+"' >Bulan</label> \n" +
"                                        <div class='controls'> \n" ;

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
                                            
                                            form += ControlCombo.drawBootsratap("edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK],"", ubahlapor.getEMasaPajak(), month_key, month_value, "", "massa_pajak span4 period");
form +="                                        </div> \n" +
"                                    </div>\n";

form +="                                   <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"' >"+titleOmset+"</label> \n" +
"                                        <div class='controls'> \n";
            if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_ABT)){
form +="                                             <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"_ABT'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"_ABT' class='span4 calPajak totalvolume' VALUE='"+decimalFormat.format(jmlhOmset)+"' required='required'> \n";
            }else{
form +="                                             <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_OMZET]+"' class='span4 calPajak' VALUE='"+decimalFormat.format(jmlhOmset)+"' required='required'> \n";
            }
form +="                                         </div> \n" +
"                                    </div>\n"+
"                                   <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"' >Jumlah Service</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE]+"'  NAME='IN_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAM_SERVICE]+"' class='span4 calPajak' VALUE='"+decimalFormat.format(services)+"' required='required'> \n" +
"                                        </div> \n" +
"                                    </div>\n"+
"                                   <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF]+"' >Tarif(%)</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TARIF]+"' class='span4' VALUE='"+entNamaBadan.getNbTarif()+"' required='required' readonly> \n" +
"                                        </div> \n" +
"                                    </div>\n"+
"                                   <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"' >Jumlah Pajak</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_JUMLAH_PAJAK]+"' class='span4 jmlpajak' VALUE='"+decimalFormat.format(viewBelumBayar.getJUMLAH_PAJAK())+"' required='required' readonly> \n" +
"                                        </div> \n" +
"                                    </div>\n"+
"                                   <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"' >Service Tax</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_SERVICE_TAX]+"' class='span4' VALUE='"+decimalFormat.format(viewBelumBayar.getSERVICE())+"' required='required' readonly> \n" +
"                                        </div> \n" +
"                                    </div>\n"+
"                                   <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA]+"' >Denda(<b><span id='n_denda' name=\"n_denda\"></span>%</b>)</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_DENDA]+"' class='span4' VALUE='"+decimalFormat.format(viewBelumBayar.getDENDA())+"' required='required' readonly> \n" +
"                                        </div> \n" +
"                                    </div>\n"+
"                                   <div class='control-group'> \n" +
"                                        <label class='control-label' FOR='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"' >Total Bayar</label> \n" +
"                                        <div class='controls'> \n" +
"                                            <input TYPE='TEXT' id='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"'  NAME='"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_HARUS_DIBAYAR]+"' class='span4 hrsbayar' VALUE='"+decimalFormat.format(viewBelumBayar.getHARUS_DIBAYAR())+"' required='required' readonly> \n" +
"                                        </div> \n" +
"                                    </div>\n" 
                    + "</div>";
            
            response.getWriter().print(form);
        }else if(iCommand == 1346){
            String msgstring = "";
            ESPTPD entEsptpd = new ESPTPD();
            ESPTPD entEsptpdOld = new ESPTPD();
            //deleye tagihan di bank
            TagihanDelete tagihanDelete = new TagihanDelete();
            EchoTagihanDeleteById echoTagihanDeleteById = new EchoTagihanDeleteById();
            DTaxIntegrationMonitor dTax = new DTaxIntegrationMonitor();
            String respon = "00";
            
            try {
                //get data old 
                long oidTagihan = FRMQueryString.requestLong(request, "kodeoid");
                Vector listlapor = PstESPTPD.list(0,0,"`KODE_ID_ESPTPD`="+oidTagihan+"","");
                if(listlapor.size()>0){
                    entEsptpdOld= (ESPTPD) listlapor.get(0);
                }
                
                String jenisWp = FRMQueryString.requestString(request, "jenisWp");

                entEsptpd.setOID(Long.valueOf(FRMQueryString.requestString(request, "kodeoid")));
                entEsptpd.setEMasaPajak(FRMQueryString.requestString(request, "edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]));
                entEsptpd.setETahunPajak(FRMQueryString.requestString(request, "edt_"+FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]));

                DateFormat format1 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                //get time now
                SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");  
                Date date = new Date();
                //get date
                String  date_input = FRMQueryString.requestString(request,"FRM_FIELD_E_TGL_INPUT")+" "+formatter.format(date);
                Date tanggalTerbit = format1.parse(date_input);
                entEsptpd.setETglInput(tanggalTerbit);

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
                //chek koneksi ke bank
                EchoTest echo = new EchoTest();
                respon = echo.chekKoneksiKeBank();
                
                //ubah jatuh tempo
                String jthTempoNew= "";
                int mothTempo = 0;
                if(entEsptpdOld.geteKodeAbt() == 2){
                    mothTempo = Integer.valueOf(entEsptpd.getEMasaPajak())+1;
                }else{
                    mothTempo = Integer.valueOf(entEsptpd.getEMasaPajak());
                }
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
                msgString = updatelapor(entEsptpd, user, userid);
                //delete di bank
                if(respon.equals("00") && msgString.equals("SUCCES")){
                    String UPLOAD_BANK = PstSystemProperty.getValueByName("UPLOAD_ON_BANK");
                    if(UPLOAD_BANK.equals("1")){
                        if(jenisWp.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            tagihanDelete.setsUser(AppSetting.USERNAME_REKLAME);
                            tagihanDelete.setsPassword(AppSetting.PWD_REKLAME);
                            tagihanDelete.setsInstansi(AppSetting.INSTANSI_REKLAME);
                        }else if(jenisWp.equals(""+AppSetting.TYPE_REPORT_ABT)){
                            tagihanDelete.setsUser(AppSetting.USERNAME_ABT);
                            tagihanDelete.setsPassword(AppSetting.PWD_ABT);
                            tagihanDelete.setsInstansi(AppSetting.INSTANSI_ABT);
                        }else if(jenisWp.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
                            tagihanDelete.setsUser(AppSetting.USERNAME_JALAN);
                            tagihanDelete.setsPassword(AppSetting.PWD_JALAN);
                            tagihanDelete.setsInstansi(AppSetting.INSTANSI_JALAN);
                        }else if(jenisWp.equals(""+AppSetting.TYPE_REPORT_PARKIR)){
                            tagihanDelete.setsUser(AppSetting.USERNAME_PARKIR);
                            tagihanDelete.setsPassword(AppSetting.PWD_PARKIR);
                            tagihanDelete.setsInstansi(AppSetting.INSTANSI_PARKIR);
                        }
                        tagihanDelete.setsNoId(""+entEsptpd.getOID());
                        echoTagihanDeleteById.action(tagihanDelete);

                        //insert to bank
                        if(jenisWp.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                            dTax.prosesSimpatdaReklameByid(""+entEsptpd.getOID());
                        }else if(jenisWp.equals(""+AppSetting.TYPE_REPORT_ABT)){
                            dTax.prosesSimpatdaAbtByid(""+entEsptpd.getOID());
                        }else if(jenisWp.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
                            dTax.prosesSimpatdaJalanById(""+entEsptpd.getOID());
                        }else if(jenisWp.equals(""+AppSetting.TYPE_REPORT_PARKIR)){
                            dTax.prosesSimpatdaParkirById(""+entEsptpd.getOID());
                        }
                    }
                }
            } catch (ParseException ex) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(msgString+""+respon);
        }
//	response.getWriter().print(returnData);
        
        
    }
    
//==========================================================================function================================================================================================

        //cek denda
    public JSONObject cekmasapajak (HttpServletRequest request, HttpServletResponse response,long id_badan,String massa,String kategory){
        JSONObject result = new JSONObject();
        try {
            String msgString = "";
            CompareEsptpd compareEsptpd = new CompareEsptpd();
            Vector listCompareESPTPD = PstCompareEsptpd.listJoinDenda(0, 0,"`ID_NAMA_BADAN` = "+id_badan+" AND `MASA_PAJAK` = "+massa+"","",kategory,"0","0","0","0","0");
            if (listCompareESPTPD.size()>0) {
                msgString = "1";
            }
            result.put("msgString", msgString);
        } catch (JSONException ex) {
            try {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                result.put("error", "404");
            } catch (JSONException ex1) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex1);
            }
        }
        return result;
    }
    //cek denda
    public JSONObject cekdenda (HttpServletRequest request, HttpServletResponse response,long userid,double denda){
        hitungDenda enthitungDenda = new hitungDenda();
        JSONObject result = new JSONObject();
        
        String status = "";
        
        try {
            
            Vector listViewDenda = PstViewDenda.selectupdate(start, amount,"`KODE_ID_ESPTPD` = "+userid+" ","");
            enthitungDenda = (hitungDenda) listViewDenda.get(0);
            if (enthitungDenda.getDENDA() == denda) {
                status = "SUCCES";
                
            }
            result.put("cekstatus",status);
            
        } catch (JSONException ex) {
            Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return result;
        
    }
    //update denta auto
    public JSONObject updatedendaauto (HttpServletRequest request, HttpServletResponse response,String user,String userid){
        Email email = new Email();
        JSONObject result = new JSONObject();
        hitungDenda enthitungDenda = new hitungDenda();
        hitungDenda sendmsg = new hitungDenda();
        JSONObject cekstatus = new JSONObject();
        JSONArray array = new JSONArray();
        String whereClause = "";
        String order ="";
        String status = "";
        String massage = "";
        String massagegagal = "";
        String stupdate = "";
        int gagal = 0;
        int berhasil = 0;
        String error = "";
        String cekst = "";
        //format decimal

        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        DecimalFormat df = new DecimalFormat("#.##");
        try {
            Vector listViewDenda = PstViewDenda.selectupdate(0, 0,whereClause,order);
            
            for (int i =0 ; i<=listViewDenda.size()-1;i++){
                enthitungDenda = (hitungDenda) listViewDenda.get(i);
                JSONArray ja = new JSONArray();
                //d hrsbayar = enthitungDenda.getJUMLAH_PAJAK();
                double bayar_denda = denda(enthitungDenda.getMASA_PAJAK(), enthitungDenda.getTAHUN_PAJAK(), enthitungDenda.getJUMLAH_PAJAK(),enthitungDenda.getSERVICES());
                double besar_denda = denda_perbln(enthitungDenda.getMASA_PAJAK(), enthitungDenda.getTAHUN_PAJAK());
                double harus_bayar = Double.parseDouble(df.format(keselu_denda(enthitungDenda.getMASA_PAJAK(), enthitungDenda.getTAHUN_PAJAK(), enthitungDenda.getJUMLAH_PAJAK(),enthitungDenda.getSERVICES())));

                stupdate = updatedenda(String.valueOf(enthitungDenda.getKODE_ID_ESPTPD()),bayar_denda,harus_bayar,user,userid);
                
                //cek update
                cekstatus = cekdenda(request, response, enthitungDenda.getKODE_ID_ESPTPD(), bayar_denda);
                
                cekst = String.valueOf(cekstatus.get("cekstatus"));
                if (cekst.equals("SUCCES")) {
                    berhasil++;
                    massagegagal += "Npwpd : "+enthitungDenda.getNPWPD()+" |No Tagihan : "+enthitungDenda.getKODE_ID_ESPTPD()+" | Masa Pajak : "+indoMonth[enthitungDenda.getMASA_PAJAK()-1]+" "+enthitungDenda.getTAHUN_PAJAK()+" | Jumlah Pajak Rp."+decimalFormat.format(enthitungDenda.getJUMLAH_PAJAK()+enthitungDenda.getSERVICES())+" | Denda Rp."+decimalFormat.format(enthitungDenda.getDENDA())+" | Total Bayar Rp."+decimalFormat.format(enthitungDenda.getHARUS_DIBAYAR())+" | Status : Berhasil \n \n \n";
                }else{ 
                    gagal++;
                    massagegagal += "Npwpd : "+enthitungDenda.getNPWPD()+" |No Tagihan : "+enthitungDenda.getKODE_ID_ESPTPD()+" | Masa Pajak : "+indoMonth[enthitungDenda.getMASA_PAJAK()-1]+" "+enthitungDenda.getTAHUN_PAJAK()+" | Jumlah Pajak Rp."+decimalFormat.format(enthitungDenda.getJUMLAH_PAJAK()+enthitungDenda.getSERVICES())+" | Denda Rp."+decimalFormat.format(enthitungDenda.getDENDA())+" | Total Bayar Rp."+decimalFormat.format(enthitungDenda.getHARUS_DIBAYAR())+" | Status : Gagal Update Denda Sebesar "+decimalFormat.format(bayar_denda)+" \n \n \n";
                }
                Vector sendmsgemail = PstViewDenda.selectupdate(start, amount,"`KODE_ID_ESPTPD` = "+enthitungDenda.getKODE_ID_ESPTPD()+"",order);
                sendmsg = (hitungDenda) sendmsgemail.get(0);
                
                massage += "Npwpd : "+sendmsg.getNPWPD()+" |No Tagihan : "+sendmsg.getKODE_ID_ESPTPD()+" | Masa Pajak : "+indoMonth[sendmsg.getMASA_PAJAK()-1]+" "+sendmsg.getTAHUN_PAJAK()+" | Jumlah Pajak Rp."+decimalFormat.format(sendmsg.getJUMLAH_PAJAK()+sendmsg.getSERVICES())+" | Denda Rp."+decimalFormat.format(sendmsg.getDENDA())+" | Total Bayar Rp."+decimalFormat.format(sendmsg.getHARUS_DIBAYAR())+" | Status : Sukses \n \n \n";
            }
            
            if (stupdate.equals("SUCCES") && gagal<=0) {
                status = "SUCCES";
            }
        } catch (Exception ex) {
            error = String.valueOf(ex);
            System.out.println(ex);
        }
        
        if(status.equals("SUCCES") && cekst.equals("SUCCES")){
            try {
                SendeMail("wirasubawa18@gmail.com", "update","0","0","0",massage,"");
            } catch (JSONException ex) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        
        try {
            result.put("failedcout", massagegagal);
            result.put("error", error);
            result.put("behasil", berhasil);
            result.put("gagal", gagal);
            result.put("status", status);
        } catch (JSONException ex) {
            Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        return result;
    }
    /**
     * membuat tagihan pada kode id abt,reklame,phr
     * @param request
     * @param respon
     * @param cmd -> aksi CRUD
     * @param angsuran -> jumlah angsuran tagihan
     * @param ctrlESPTPD
     * @param user -> username yang login
     * @param userid -> id user yang login
     * @param getdataOid -> mengambil oid
     * @return
     * @throws JSONException 
     */
    synchronized public int generateOid(HttpServletRequest request,HttpServletResponse respon,int cmd,int angsuran,CtrlESPTPD ctrlESPTPD,String user,String userid,ESPTPD getdataOid) throws JSONException{
        String masaPajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]);
        String TahunPajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]);
        String abtKode = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_OID_ABT_KODE]);
        String TypePajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TYPE_PAJAK]);
        int TypeLaporan = FRMQueryString.requestInt(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TYPE_LAPORAN]);
        DTaxIntegrationMonitor dTax = new DTaxIntegrationMonitor();
        
        long dataTarget = 0;
        if(TypePajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            dataTarget = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID]);//for reklame
            if(dataTarget == 0 ){
                dataTarget = Long.valueOf(FRMQueryString.requestString(request,"oidMMainSkpdkb"));
            }
        }
        
        JenisPajak entJenisPajak = new JenisPajak();
        try {
            entJenisPajak = PstJenisPajak.fetchExc(Long.valueOf(TypePajak));
        } catch (DBException ex) {
            Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        String Wrclause = "WHERE "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" LIKE '"+entJenisPajak.getNomor()+"%'";
        ESPTPD DtnoSkpd = new ESPTPD();
        ESPTPD DtnoSptpd = new ESPTPD();
        Vector listgetOid = PstESPTPD.getOid(start, amount,getdataOid,Wrclause);
        //Vector listNoSkpd = PstESPTPD.getNoSkpd(0, 0, DtnoSkpd);
        //Vector listNoSptpd = PstESPTPD.getNoSptd(0, 0, DtnoSptpd);
        double totalPiutang = 0;
        int length = 0;
        int err = 0;
        long oid = 0;
        String noSkpd = "";

        int month = (int) gnSerial(masaPajak);
        
        String SptpdAfter = "0";
        if(listgetOid.size()==0){
           SptpdAfter = entJenisPajak.getNomor()+"0000001";
           oid = Long.valueOf(SptpdAfter);
           //genarate kode skpd
            if(entJenisPajak.getNomor().equals(""+AppSetting.TYPE_REPORT_ABT)){
                noSkpd = gnNoSkpdAbt("0",month, Integer.valueOf(TahunPajak), KodeAbt(Long.valueOf(abtKode)));
            }else if(TypePajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                if(TypeLaporan == AppSetting.TYPE_LAPORAN_SKPDKB){
                    noSkpd = gnNoSkpdReklame2(dataTarget,"SKPDKB",request,TypeLaporan);
                }else{
                    noSkpd = gnNoSkpdReklame2(dataTarget,"SKPD",request);
                }
            }else if(TypePajak.equals(""+AppSetting.TYPE_REPORT_PARKIR) || TypePajak.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN) || TypePajak.equals(""+AppSetting.TYPE_REPORT_PHR)){
                noSkpd = gnNoSptpd(splitNoSptpd(DtnoSptpd.getENoSPTPD()),Integer.valueOf(TahunPajak));
            }
           
            if(entJenisPajak.getOID() == AppSetting.TYPE_REPORT_REKLAME){
                err = ctrlESPTPD.actionForReklame(cmd, 0, request,0,0,oid,user,userid,noSkpd);
            }else{
                err  = ctrlESPTPD.action(cmd, 0, request,0,0,oid,user,userid,noSkpd);
            }
            getdataOid.seteOid(oid);
        }else{
            for (int i =0 ; i<=listgetOid.size()-1;i++){
                getdataOid = (ESPTPD) listgetOid.get(i);
                try{
                    
                    DtnoSkpd = PstESPTPD.fetchExc(getdataOid.getOID());
                }catch(Exception exc){
                    System.out.println("Message Error Fetch SKPD = "+exc.getMessage());
                }
                
                if(TypePajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
                    noSkpd = gnNoSkpdAbt(splitNoSkpd(DtnoSkpd.geteNoSktpd()),month, Integer.valueOf(TahunPajak), KodeAbt(Long.valueOf(abtKode)));
                }else if(TypePajak.equals(""+AppSetting.TYPE_REPORT_PARKIR) || TypePajak.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN) || TypePajak.equals(""+AppSetting.TYPE_REPORT_PHR)){
                    noSkpd = gnNoSptpd(splitNoSptpd(DtnoSptpd.getENoSPTPD()),Integer.valueOf(TahunPajak));
                }else if(TypePajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                    if(TypeLaporan == AppSetting.TYPE_LAPORAN_SKPDKB){
                        noSkpd = gnNoSkpdReklame2(dataTarget,"SKPDKB",request,TypeLaporan);
                    }else{
                        noSkpd = gnNoSkpdReklame2(dataTarget,"SKPD",request);
                    }
                }
                
                oid = getdataOid.geteOid()+1;
                if(entJenisPajak.getOID() == AppSetting.TYPE_REPORT_REKLAME){
                    err = ctrlESPTPD.actionForReklame(cmd, 0, request,angsuran,0,oid,user,userid,noSkpd);
                }else{
                    err = ctrlESPTPD.action(cmd, 0, request,angsuran,0,oid,user,userid,noSkpd);
                }
                getdataOid.seteOid(oid);
            }
        }
        
        //upload data tagihan pada bank
        String UPLOAD_BANK = PstSystemProperty.getValueByName("UPLOAD_ON_BANK");
        if(UPLOAD_BANK.equals("1")){
            if(TypePajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                dTax.prosesSimpatdaReklameByid(""+oid);
            }else if(TypePajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
                dTax.prosesSimpatdaAbtByid(""+oid);
            }else if(TypePajak.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
                dTax.prosesSimpatdaJalanById(""+oid);
            }else if(TypePajak.equals(""+AppSetting.TYPE_REPORT_PARKIR)){
                dTax.prosesSimpatdaParkirById(""+oid);
            }
        }
        return err;
    }
    
    /**
     * menambah tagihan jbb dan generate no tagihan
     * @param request
     * @param respon
     * @param cmd
     * @param angsuran
     * @param ctrlESPTPD
     * @param user
     * @param userid
     * @param getdataOid
     * @return
     * @throws JSONException 
     */
    synchronized public int generateOidJbbReklame(HttpServletRequest request,HttpServletResponse respon,int cmd,int angsuran,CtrlESPTPD ctrlESPTPD,String user,String userid,ESPTPD getdataOid) throws JSONException{
        String masaPajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]);
        String TahunPajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]);
        String TypePajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TYPE_PAJAK]);
        int TypeLaporan = FRMQueryString.requestInt(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TYPE_LAPORAN]);
        long dataTarget = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID]);//for reklame
        if(dataTarget == 0 ){
            dataTarget = Long.valueOf(FRMQueryString.requestString(request,"oidMMainSkpdkb"));
        }
        
        JenisPajak entJenisPajak = new JenisPajak();
        try {
            entJenisPajak = PstJenisPajak.fetchExc(Long.valueOf(TypePajak));
        } catch (DBException ex) {
            Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        String Wrclause = "WHERE "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" LIKE '"+entJenisPajak.getNomor()+"%'";
        Vector listgetOid = PstESPTPD.getOid(start, amount,getdataOid,Wrclause);
        int err = 0;
        long oid = 0;
        String noSkpd = "";

        int month = (int) gnSerial(masaPajak);
        
        //generate skpd reklame Jbb
        if(TypePajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(TypeLaporan == AppSetting.TYPE_LAPORAN_SKPDKB){
                noSkpd = gnNoSkpdReklame2(dataTarget,"SKPDJBBKB",request,TypeLaporan);
            }else{
                noSkpd = gnNoSkpdReklame2(dataTarget,"SKPDJBB",request);
            }
        }
        
        String SptpdAfter = "0";
        if(listgetOid.size()==0){
           SptpdAfter = entJenisPajak.getNomor()+"0000001";
           oid = Long.valueOf(SptpdAfter);
           err = ctrlESPTPD.actionForReklameJbb(cmd, 0, request,0,0,oid,user,userid,noSkpd);
           getdataOid.seteOid(oid);
        }else{
            for (int i =0 ; i<=listgetOid.size()-1;i++){
                getdataOid = (ESPTPD) listgetOid.get(i);
                oid = getdataOid.geteOid()+1;
                err = ctrlESPTPD.actionForReklameJbb(cmd, 0, request,angsuran,0,oid,user,userid,noSkpd);
                getdataOid.seteOid(oid);
            }
        }
        
        //mengirim data tagihan pada bank
        DTaxIntegrationMonitor dTax = new DTaxIntegrationMonitor();
        String UPLOAD_BANK = PstSystemProperty.getValueByName("UPLOAD_ON_BANK");
        if(UPLOAD_BANK.equals("1")){
            if(TypePajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                dTax.prosesSimpatdaReklameByid(""+oid);
            }else if(TypePajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
                dTax.prosesSimpatdaAbtByid(""+oid);
            }else if(TypePajak.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
                dTax.prosesSimpatdaJalanById(""+oid);
            }else if(TypePajak.equals(""+AppSetting.TYPE_REPORT_PARKIR)){
                dTax.prosesSimpatdaParkirById(""+oid);
            }
        }
        return err;
    }
    
    /**
     * menambah data tagihan denda reklame
     * @param request
     * @param respon
     * @param cmd
     * @param angsuran
     * @param ctrlESPTPD
     * @param user
     * @param userid
     * @param getdataOid
     * @return
     * @throws JSONException 
     */
    synchronized public int generateOidDendaReklame(HttpServletRequest request,HttpServletResponse respon,int cmd,int angsuran,CtrlESPTPD ctrlESPTPD,String user,String userid,ESPTPD getdataOid) throws JSONException{
        String masaPajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_MASA_PAJAK]);
        String TahunPajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_E_TAHUN_PAJAK]);
        String TypePajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TYPE_PAJAK]);
        long dataTarget = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID]);//for reklame
        int TypeLaporan = FRMQueryString.requestInt(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TYPE_LAPORAN]);
        if(dataTarget == 0 ){
            dataTarget = Long.valueOf(FRMQueryString.requestString(request,"oidMMainSkpdkb"));
        }
        
        JenisPajak entJenisPajak = new JenisPajak();
        try {
            entJenisPajak = PstJenisPajak.fetchExc(Long.valueOf(TypePajak));
        } catch (DBException ex) {
            Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        String Wrclause = "WHERE "+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" LIKE '"+entJenisPajak.getNomor()+"%'";
        Vector listgetOid = PstESPTPD.getOid(start, amount,getdataOid,Wrclause);
        int err = 0;
        long oid = 0;
        String noSkpd = "";

        int month = (int) gnSerial(masaPajak);
        
        //generate skpd reklame Jbb
        if(TypePajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            if(TypeLaporan == AppSetting.TYPE_LAPORAN_SKPDKB){
                noSkpd = gnNoSkpdReklame2(dataTarget,"SKPDDENDAKB",request,TypeLaporan);
            }else{
                noSkpd = gnNoSkpdReklame2(dataTarget,"SKPDDENDA",request);
            }
        }
        
        String SptpdAfter = "0";
        if(listgetOid.size()==0){
           SptpdAfter = entJenisPajak.getNomor()+"0000001";
           oid = Long.valueOf(SptpdAfter);
           err = ctrlESPTPD.actionForReklameDenda(cmd, 0, request,0,0,oid,user,userid,noSkpd);
           getdataOid.seteOid(oid);
        }else{
            for (int i =0 ; i<=listgetOid.size()-1;i++){
                getdataOid = (ESPTPD) listgetOid.get(i);
                oid = getdataOid.geteOid()+1;
                err = ctrlESPTPD.actionForReklameDenda(cmd, 0, request,angsuran,0,oid,user,userid,noSkpd);
                getdataOid.seteOid(oid);
            }
        }
        /**
         * mengirim data tagihan ke bank
         */
        DTaxIntegrationMonitor dTax = new DTaxIntegrationMonitor();
        String UPLOAD_BANK = PstSystemProperty.getValueByName("UPLOAD_ON_BANK");
        if(UPLOAD_BANK.equals("1")){
            if(TypePajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                dTax.prosesSimpatdaReklameByid(""+oid);
            }else if(TypePajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
                dTax.prosesSimpatdaAbtByid(""+oid);
            }else if(TypePajak.equals(""+AppSetting.TYPE_REPORT_PENERANGAN_JALAN)){
                dTax.prosesSimpatdaJalanById(""+oid);
            }else if(TypePajak.equals(""+AppSetting.TYPE_REPORT_PARKIR)){
                dTax.prosesSimpatdaParkirById(""+oid);
            }
        }
        return err;
    }
    
    //get code abt
    public String KodeAbt(long oid_abt){
        String kodeAbt = "";
        Vector getNoSkpd = PstAbtkode.list(0, 0, PstAbtkode.fieldNames[PstAbtkode.FLD_OID_ABT_KODE]+"="+oid_abt, "");
        if (getNoSkpd.size()>0) {
            Abtkode entAbtkode = (Abtkode) getNoSkpd.get(0);
            kodeAbt = entAbtkode.getAbt_kode();
        }
        return kodeAbt;
    }
    //get serial 
    public String splitNoSkpd(String nSkpd){
        String NoSkpd[] = nSkpd.split("-");
        return NoSkpd[0];
    }
    
    /**
     * get serial sptpd
     * @param nSkpd -> no SKPD
     * @return 
     */
    public String splitNoSptpd(String nSkpd){
        String NoSkpd[] = nSkpd.split("/");
        return NoSkpd[0];
    }
    
    /**
     * membuat nomer skpd Pajak ABT
     * @param Serial -> nomer urut
     * @param month -> massa pajak
     * @param year -> tahun pajak
     * @param typeAbt -> jenis abt 1 = nanometer 2 = Water meter
     * @return 
     */
    public String gnNoSkpdAbt(String Serial,int month,int year,String typeAbt){
        //get formula from sysprop
        String noSkpd = "";
        SystemProperty systemProperty = new SystemProperty();
        Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`="+AppSetting.NO_ABT_FORMULA+"", ""); 
        if(listViewSysProp.size()>0){
            systemProperty = (SystemProperty) listViewSysProp.get(0);
            noSkpd = systemProperty.getValue();
        }
        //end 
        noSkpd = noSkpd.replace("${SERIAL}",gnAddZeroNum(gnSerial(Serial)));
        noSkpd = noSkpd.replace("${MOHT}",gnNumToRow(month));
        noSkpd = noSkpd.replace("${KDABT}",typeAbt);
        noSkpd = noSkpd.replace("${YEAR}",String.valueOf(year));
        
        return noSkpd;
    }
    //make no skpd
    public String gnNoSkpdReklame(long kodeSkpdMain,String jenisLaporan){
        //get formula from sysprop
        String noSkpd = "";
        try {
            String oidFormula = "";
            if(jenisLaporan.equals("SKPD")){
                oidFormula = AppSetting.FORMULA_REKLAME_SKPD;
            }else if(jenisLaporan.equals("SKPDDENDA")){
                oidFormula = AppSetting.FORMULA_REKLAME_SKPD_DENDA;
            }else if(jenisLaporan.equals("SKPDJBB")){
                oidFormula = AppSetting.FORMULA_REKLAME_SKPD_JBB;
            }

            //get dataMain Reklame
            ReklameSkpdMain entReklameSkpdMain = PstReklameSkpdMain.fetchExc(Long.valueOf(kodeSkpdMain));
            
            //gte kode reklame
            String wrGetDetail = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+kodeSkpdMain+"";
            Vector getDetail = PstReklameSkpdDetail.list(0, 0, wrGetDetail, "");
            ReklameSkpdDetail entReklameSkpdDetail = (ReklameSkpdDetail) getDetail.get(0);
            RekJenis entRekJenis = PstRekJenis.fetchExc(entReklameSkpdDetail.getRek_jenis_id());
            
            String date = ""+entReklameSkpdMain.getReg_date();
            String[] dateSplit = date.split("-");

            SystemProperty systemProperty = new SystemProperty();
            Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`="+oidFormula+"", ""); 
            if(listViewSysProp.size()>0){
                systemProperty = (SystemProperty) listViewSysProp.get(0);
                noSkpd = systemProperty.getValue();
            }
            //end 
            noSkpd = noSkpd.replace("${noWp}","0"+entReklameSkpdMain.getNomer_pajak());
            noSkpd = noSkpd.replace("${bulan}",gnNumToRow(Integer.valueOf(dateSplit[1])));
            noSkpd = noSkpd.replace("${noReg}",""+gnAddZeroNumberRegSkpd(entReklameSkpdMain.getNomer_register()));
            noSkpd = noSkpd.replace("${jenisRek}",""+entRekJenis.getKode_rek_jenis());
            noSkpd = noSkpd.replace("${tahun}",String.valueOf(dateSplit[0]));
        } catch (Exception e) {
            noSkpd = e.getMessage();
        }
        
        return noSkpd;
    } 
    /**
     * generate kode skpd reklame
     * @param kodeSkpdMain -> kode SKPD
     * @param jenisLaporan -> jenis laporan
     * @param request
     * @return 
     */
    public String gnNoSkpdReklame2(long kodeSkpdMain,String jenisLaporan,HttpServletRequest request){
        String noSkpd = "";
        noSkpd = gnNoSkpdReklame2(kodeSkpdMain, jenisLaporan, request, 0);
        return noSkpd;
    }
    /**
     * generate kode skpd reklame
     * @param kodeSkpdMain -> kode SKPD
     * @param jenisLaporan -> jenis laporan
     * @param request
     * @param skpdkb -> tipe laporan kurang bayar
     * @return 
     */
    public String gnNoSkpdReklame2(long kodeSkpdMain,String jenisLaporan,HttpServletRequest request,int skpdkb){
        //get formula from sysprop
        String noSkpd = "";
        try {
            String oidFormula = "";
            if(skpdkb == 1){
                if(jenisLaporan.equals("SKPDKB")){
                    oidFormula = AppSetting.FORMULA_REKLAME_SKPDKB;
                }else if(jenisLaporan.equals("SKPDDENDAKB")){
                    oidFormula = AppSetting.FORMULA_REKLAME_SKPD_DENDAKB;
                }else if(jenisLaporan.equals("SKPDJBBKB")){
                    oidFormula = AppSetting.FORMULA_REKLAME_SKPD_JBBKB;
                }
            }else{
                if(jenisLaporan.equals("SKPD")){
                    oidFormula = AppSetting.FORMULA_REKLAME_SKPD;
                }else if(jenisLaporan.equals("SKPDDENDA")){
                    oidFormula = AppSetting.FORMULA_REKLAME_SKPD_DENDA;
                }else if(jenisLaporan.equals("SKPDJBB")){
                    oidFormula = AppSetting.FORMULA_REKLAME_SKPD_JBB;
                }
            }
            
            int chNoReg = FRMQueryString.requestInt(request,"UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_REGISTER]);
            int jenisPelaporan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_JENIS_PERMOHONAN]);

            //get dataMain Reklame
            ReklameSkpdMain entReklameSkpdMain = PstReklameSkpdMain.fetchExc(Long.valueOf(kodeSkpdMain));
            
            //gte kode reklame
            String wrGetDetail = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+kodeSkpdMain+"";
            Vector getDetail = PstReklameSkpdDetail.list(0, 0, wrGetDetail, "");
            ReklameSkpdDetail entReklameSkpdDetail = (ReklameSkpdDetail) getDetail.get(0);
            RekJenis entRekJenis = PstRekJenis.fetchExc(entReklameSkpdDetail.getRek_jenis_id());
            
            SystemProperty systemProperty = new SystemProperty();
            Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`="+oidFormula+"", ""); 
            if(listViewSysProp.size()>0){
                systemProperty = (SystemProperty) listViewSysProp.get(0);
                noSkpd = systemProperty.getValue();
            }
            
            String date = ""+entReklameSkpdMain.getTanggal_mulai_ijin();
            
            if(jenisPelaporan == AppSetting.JNS_PERMOHONAN_PERPANJANG){
                //generate no register
                if(chNoReg!=0){
                    entReklameSkpdMain.setNomer_register(chNoReg);
                }else{
                    int year = Calendar.getInstance().get(Calendar.YEAR);
                    ReklameSkpdMain reeEntReklameSkpdMain = new ReklameSkpdMain();
                    String wrClause = "YEAR("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_EDIT_DATE]+") = "+year;
                    String order2 = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+" DESC LIMIT 1";
                    Vector nomerPajak = PstReklameSkpdMain.list(0, 0, wrClause, order2);
                    if(nomerPajak.size()>0){
                        reeEntReklameSkpdMain = (ReklameSkpdMain) nomerPajak.get(0);
                        long serialNoPajak = reeEntReklameSkpdMain.getNomer_register();
                        entReklameSkpdMain.setNomer_register(serialNoPajak);
                    }else{
                        entReklameSkpdMain.setNomer_register(1);
                    }
                }
                String wrGetRek = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"='"+entReklameSkpdMain.getNomer_pajak()+"'";
                wrGetRek += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"='2'";
                String order = " `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+"` DESC";
                Vector getNewPjk = PstReklameSkpdMain.list(0, 1, wrGetRek, order);
                if(getNewPjk.size()>0){
                    for (int i = 0; i < getNewPjk.size(); i++) {
                        ReklameSkpdMain oldPjk = (ReklameSkpdMain) getNewPjk.get(i);
                        date = ""+oldPjk.getTanggal_mulai_ijin();
                    }
                }
            }else if(jenisPelaporan == AppSetting.JNS_PERMOHONAN_TURUN){
                entReklameSkpdMain.setNomer_register(0);
            }else if(skpdkb == 1){
                //generate no register
                if(chNoReg!=0){
                    entReklameSkpdMain.setNomer_register(chNoReg);
                }else{
                    int year = Calendar.getInstance().get(Calendar.YEAR);
                    ReklameSkpdMain reeEntReklameSkpdMain = new ReklameSkpdMain();
                    String wrClause = "YEAR("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_EDIT_DATE]+") = "+year;
                    wrClause += " AND `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPDKB_KD_PARENT]+"` !=0";
                    String order2 = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+" DESC LIMIT 1";
                    Vector nomerPajak = PstReklameSkpdMain.list(0, 0, wrClause, order2);
                    if(nomerPajak.size()>0){
                        reeEntReklameSkpdMain = (ReklameSkpdMain) nomerPajak.get(0);
                        long serialNoPajak = reeEntReklameSkpdMain.getNomer_register();
                        entReklameSkpdMain.setNomer_register(serialNoPajak);
                    }else{
                        entReklameSkpdMain.setNomer_register(1);
                    }
                }
                
                Date nowDate = new Date();
                SimpleDateFormat dt = new SimpleDateFormat("yyyy-MM-dd"); 
                date = dt.format(nowDate);
            }
            
            String[] dateSplit = date.split("-");
            
            //end 
            if(skpdkb == 1){
                noSkpd = noSkpd.replace("${noWp}","0"+entReklameSkpdMain.getNomer_pajak());
                noSkpd = noSkpd.replace("${bulan}",gnNumToRow(Integer.valueOf(dateSplit[1])));
                noSkpd = noSkpd.replace("${noReg}","0"+gnAddZeroNumberRegSkpd(entReklameSkpdMain.getNomer_register()));
                noSkpd = noSkpd.replace("${jenisRek}",""+entRekJenis.getKode_rek_jenis());
                noSkpd = noSkpd.replace("${tahun}",String.valueOf(dateSplit[0]));
            }else{
                noSkpd = noSkpd.replace("${noWp}","0"+entReklameSkpdMain.getNomer_pajak());
                noSkpd = noSkpd.replace("${bulan}",gnNumToRow(Integer.valueOf(dateSplit[1])));
                noSkpd = noSkpd.replace("${noReg}","0"+gnAddZeroNumberRegSkpd(entReklameSkpdMain.getNomer_register()));
                noSkpd = noSkpd.replace("${jenisRek}",""+entRekJenis.getKode_rek_jenis());
                noSkpd = noSkpd.replace("${tahun}",String.valueOf(dateSplit[0]));
            }
        } catch (Exception e) {
            noSkpd = e.getMessage();
        }
        
        return noSkpd;
    } 
    
    /**
     * generate No SPTPD parkir, penerangan jalan dan phr
     * @param Serial
     * @param year
     * @return 
     */
    public String gnNoSptpd(String Serial,int year){
        //get formula from sysprop
        String noSptpd = "";
        SystemProperty systemProperty = new SystemProperty();
        Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`="+AppSetting.NO_SPTPD_VORMULA+"", ""); 
        if(listViewSysProp.size()>0){
            systemProperty = (SystemProperty) listViewSysProp.get(0);
            noSptpd = systemProperty.getValue();
        }
        //end  ${SERIAL}/SPTPD/${YEAR}
        noSptpd = noSptpd.replace("${SERIAL}",gnAddZeroNumSptpd(gnSerial(Serial)));
        noSptpd = noSptpd.replace("${YEAR}",String.valueOf(year));
        
        return noSptpd;
    }
    
    //put zero number in serial number skpd
    public String gnAddZeroNum(long Serial){
        int LongSerial = AppSetting.LENGHT_SKPD;//0000
        long NoSerial = Serial+1;
        //cout leng No
        String strArray[] = String.valueOf(NoSerial).split("");
        LongSerial = LongSerial - (strArray.length-1);
        
        String npwpd = "";
        for (int i = 1; i <=LongSerial; i++) {
            npwpd += "0";
        }
        npwpd +=""+NoSerial;
        return npwpd;
    }
    
    /**
     * put zero number in serial No SPTPD
     * @param Serial
     * @return 
     */
    public String gnAddZeroNumSptpd(long Serial){
        int LongSerial = AppSetting.LENGHT_SPTPD;//0000
        long NoSerial = Serial+1;
        //cout leng No
        String strArray[] = String.valueOf(NoSerial).split("");
        LongSerial = LongSerial - (strArray.length-1);
        
        String noSptpd = "";
        for (int i = 1; i <=LongSerial; i++) {
            noSptpd += "0";
        }
        noSptpd +=""+NoSerial;
        return noSptpd;
    }
    
    //put zero number register skpd reklame
    public String gnAddZeroNumberRegSkpd(long Serial){
        int LongSerial = 3;//0000
        long NoSerial = Serial;
        //cout leng No
        String strArray[] = String.valueOf(NoSerial).split("");
        LongSerial = LongSerial - (strArray.length-1);
        
        String npwpd = "";
        for (int i = 1; i <=LongSerial; i++) {
            npwpd += "0";
        }
        npwpd +=""+NoSerial;
        return npwpd;
    }
    
    /**
     * menghilangkan karakter 0 
     * @param NoSerial -> karakter yang di split
     * @return 
     */
    public long gnSerial(String NoSerial){
        String SplitNoSerial = "0";
        boolean found = false;
        String strArray[] = String.valueOf(NoSerial).split("");
        for (int i = 1; i <strArray.length; i++) {
            if (!"0".equals(strArray[i]) || found == true) {
                SplitNoSerial += strArray[i];
                found = true;
            }
        }
        return Integer.valueOf(SplitNoSerial);
    }
    //confert number to roman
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
    //============generate sspd============
    public String generateSSpd(String UserAction){
        String[] userAction = UserAction.split(",");
        int coutDataUpdate = 0;
        int statusUpdate = 0;
        int failed = 0;
        int total = 0;
        try{
        Vector getDataPayment = PstViewSudahBayar.listJoinNb(0, 0, "", "", "404", "");
        if(getDataPayment.size()>0){
            for (int i = 0; i <=getDataPayment.size()-1; i++) {
                total++;
                Vector temp = (Vector) getDataPayment.get(i);
                ESPTPD entEsptpd = (ESPTPD) temp.get(0);
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr) temp.get(3);
                if (entEsptpd.getENoSSPD().equals("")) {
                    try {
                        int update = PstESPTPD.setNomerSspd(createSspd(entPaymentPhrforOpenPhr),entEsptpd);
                        if(update==1){
                            statusUpdate = statusUpdate + update;
                        }else{
                            failed++;
                        }
                    } catch (DBException ex) {
                        System.out.println("com.dimata.wpupload.ajax.PelaporanPajakHandler.generateSSpd()");
                        Logger.getLogger(""+ex);
                    }
                }
            }
        }
        String ditail = "Generate SSPD ";
        String urlaction = "http://localhost:8080/dTaxintegration/phrbackoffice/wp-hitungdenda.jsp&command=80&username="+userAction[0]+"&userid="+userAction[1]+"";
        log_office logSysHistory = new log_office();
        logSysHistory.updatetLog(0, ditail, "view_e_sptpd" , userAction[0], urlaction, Long.parseLong(userAction[1]));
        }catch(Exception e){
            System.out.println("com.dimata.wpupload.ajax.PelaporanPajakHandler.generateSSpd()");
            Logger.getLogger(""+e);
        }
        return ""+statusUpdate+"-"+failed+"-"+total;
    }
    public String createSspd(PaymentPhrforOpenPhr entPaymentPhrforOpenPhr){
        String noSSPD = "";
        Vector getSspdbig = PstViewSudahBayar.listJoinNb(0, 0, "", PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SSPD]+" DESC LIMIT 1", "404", "");
        if(getSspdbig.size()>0){
            Vector temp = (Vector) getSspdbig.get(0);
            ESPTPD entEsptpd = (ESPTPD) temp.get(0);
                //get formula from sysprop
                SystemProperty systemProperty = new SystemProperty();
                Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`="+AppSetting.NO_SSPD_FORMULA+"", ""); 
                if(listViewSysProp.size()>0){
                    systemProperty = (SystemProperty) listViewSysProp.get(0);
                    noSSPD = systemProperty.getValue();
                }
                //end 
                noSSPD = noSSPD.replace("${SERIAL}", gnAddZeroNumSspd(gnSerialSspd(splitNoSspd(entEsptpd.getENoSSPD()))));
                noSSPD = noSSPD.replace("${KD_WP}", "T1");
                noSSPD = noSSPD.replace("${BLN_BAYAR}", splitBulan(String.valueOf(entPaymentPhrforOpenPhr.getTglTransaksi())));
                noSSPD = noSSPD.replace("${THN_BAYAR}", splitTahun(String.valueOf(entPaymentPhrforOpenPhr.getTglTransaksi())));

        }
        return noSSPD;
    }
    //get serial 
    public String splitBulan(String nSkpd){
        String NoSkpd[] = nSkpd.split("-");
        int Bulan = Integer.valueOf(NoSkpd[1]);
        return ""+Bulan;
    }
        //get serial 
    public String splitTahun(String nSkpd){
        String NoSkpd[] = nSkpd.split("-");
        return NoSkpd[0];
    }
    //get serial 
    public String splitNoSspd(String nSkpd){
        String NoSkpd[] = nSkpd.split("/");
        return NoSkpd[0];
    }
    //put zero number in serial number skpd
    public String gnAddZeroNumSspd(long Serial){
        int LongSerial = AppSetting.LENGHT_SSPD;//0000
        long NoSerial = Serial+1;
        //cout leng No
        String strArray[] = String.valueOf(NoSerial).split("");
        LongSerial = LongSerial - (strArray.length-1);
        
        String npwpd = "";
        for (int i = 1; i <=LongSerial; i++) {
            npwpd += "0";
        }
        npwpd +=""+NoSerial;
        return npwpd;
    }
    
    //hide zero number
    public long gnSerialSspd(String NoSerial){
        String SplitNoSerial = "0";
        boolean found = false;
        String strArray[] = String.valueOf(NoSerial).split("");
        for (int i = 1; i <strArray.length; i++) {
            if (!"0".equals(strArray[i]) || found == true) {
                SplitNoSerial += strArray[i];
                found = true;
            }
        }
        return Integer.valueOf(SplitNoSerial);
    }
    //==========end generate sspd==========
       
    //convert npwpd
    public String npwpdconvert(String datanpwpd){
        String datanpwpd1 ="";
        String index ="";

        //memisah data menjadi array
        String strArray[] = datanpwpd.split("");
        for(int i=0; i < strArray.length; i++){
            if (strArray[i].equals(".")) {
                index +=i+",";
            }else{
                datanpwpd1 +=strArray[i];
            }
        }

        //menambah format titik
        String npwpdsearch = "";
        String stradd[] = datanpwpd1.split("");
        for(int i=0; i < stradd.length; i++){
            if (i == 1) {
                npwpdsearch += stradd[i]+".";
            }
//            else if (i == 2) {
//                npwpdsearch += stradd[i]+".";
//            }
            else if (i == 8) {
                npwpdsearch += stradd[i]+".";
            }else if (i == 10) {
                npwpdsearch += stradd[i]+".";
            }else{
                npwpdsearch += stradd[i];
            }
        }
        return npwpdsearch;
    }
    //mengambil jumlah piutang dan jmlh angsuran
    public JSONObject listPiuatng (HttpServletRequest request, HttpServletResponse response ){
        JSONObject result = new JSONObject();
        String dtpiutang = request.getParameter("dtpiutang");
       
        String[] cols = {""+PstHitungPiutang.fieldNames[PstHitungPiutang.FLD_MASA_PAJAK]+""};
                         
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
        
        String whereClause = "";
        whereClause = "`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` = "+dtpiutang;
        
      
        int total = -1;
        Vector listJenisKetetapan = PstViewBelumBayar.listAllBelumBayar(0,0, whereClause, "","");
        total =listJenisKetetapan.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataPiutang(total, request,response,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataPiutang(int total, HttpServletRequest request,HttpServletResponse respon,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewPembayaran dataPiutang = new ViewPembayaran();
        String order ="";
        String datanpwpd = "";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);
        
        double totalPiutang = 0;
        JSONArray ja = new JSONArray();
        
        Vector listViewBelumBayar = PstViewBelumBayar.listAllBelumBayar(0, 10,whereClause,"","");
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            HashMap<String,String> data = (HashMap) listViewBelumBayar.get(i);
            totalPiutang += Double.valueOf(data.get("HARUSBAYAR"));
            
        }
        ja.put(decimalFormat.format(totalPiutang));
        
        array.put(ja);
        
        totalAfterFilter = total;
        
        try {
            result.put("jmldenda", array);
        } catch (Exception e) {

        }
        return result;
    }
    
     //tampil Jenis Pajak
    public JSONObject listJenisPajak(HttpServletRequest request, HttpServletResponse response){
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        JenisPajak entJenisPajak = new JenisPajak();
        //sysprope
        String enablePhr = PstSystemProperty.getValueByName("ENABLE_PHR");
        String jenis_pajak = FRMQueryString.requestString(request,"default");
        String tmpJnsPjk = FRMQueryString.requestString(request,"tmpJnsPjk");
        long usrJnsPjk = FRMQueryString.requestLong(request,"usrJnsPjk");
        
        String whereClause = " 1=1 ";  
        if(enablePhr.equals("1")){
            whereClause +=" AND "+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+" NOT IN("+AppSetting.TYPE_REPORT_PHR+")";
        }if(!jenis_pajak.equals("")){
            whereClause +=" AND "+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+" = "+jenis_pajak;
        }if(usrJnsPjk != 0){
            whereClause +=" AND "+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+" = "+usrJnsPjk;
        } 
        Vector listJenisPajak = PstJenisPajak.list(0, 0,whereClause,"");
        
        for (int i =0 ; i<=listJenisPajak.size()-1;i++){
            entJenisPajak = (JenisPajak) listJenisPajak.get(i);
            String select = "";
            if(tmpJnsPjk.equals(""+entJenisPajak.getOID())){
                select = "selected";
            }
            JSONArray ja = new JSONArray();
            ja.put("<option id='ketepanname' value='"+entJenisPajak.getOID()+"' "+select+">"+entJenisPajak.getNama()+"</option>");
            array.put(ja);
        }
        
        try {
            result.put("aaData", array);
        } catch (Exception e) {

        }
        return result;
    }
    
    //tampil abt Jenis Drop down
    public JSONObject listAbtJenis (HttpServletRequest request, HttpServletResponse response,String level){
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        
        String jenis_pajak = request.getParameter("abtJenis");
        if (jenis_pajak.equals("2")) {
            Vector getAbtJenis = PstABTJenis.list(0, 0, "", "");
            if (getAbtJenis.size()>0) {
                for (int i = 0; i <=getAbtJenis.size()-1; i++) {
                    JSONArray ja = new JSONArray();
                    ABTJenis entABTJenis = (ABTJenis) getAbtJenis.get(i);

                    ja.put("<option id='ketepanname' value='"+entABTJenis.getOID()+"'>"+entABTJenis.getAbtJenisNama()+"</option>");
                    array.put(ja);
                }
            }
        }
        try {
            result.put("aaData", array);
        } catch (Exception e) {

        }
        return result;
    }
    
    //tampil Jenis Ketetapan
    public JSONObject listJenisKetetapan (HttpServletRequest request, HttpServletResponse response,String level){
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        
        String jenis_pajak = request.getParameter("pajak");
        
        Vector getKetetapan = PstViewJenisKetetapan.listJoinKetetapan(0, 0, "", "", jenis_pajak);
        if (getKetetapan.size()>0) {
            for (int i = 0; i <=getKetetapan.size()-1; i++) {
                JSONArray ja = new JSONArray();
                Vector tmp = (Vector) getKetetapan.get(i);
                ViewJenisKetetapan entJenisKetetapan = (ViewJenisKetetapan) tmp.get(0);
                Mapping_pajak entMapping_pajak = (Mapping_pajak) tmp.get(1);
                
                ja.put("<option id='ketepanname' value='"+entJenisKetetapan.getId_ketetapan()+"'>"+entJenisKetetapan.getKetetapan()+"</option>");
                array.put(ja);
            }
            try {
                result.put("aaData", array);
            } catch (Exception e) {

            }
        }
        return result;
    }
    public JSONObject getDataViewJenisKetetapan(int total, HttpServletRequest request,HttpServletResponse respon,String level) throws JSONException{
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        ViewJenisKetetapan viewJenisKetetapan = new ViewJenisKetetapan();
        String order ="";

        String whereClause = "";  
        
        if (this.colOrder>=0){
            order += ""+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listViewJenisKetetapan = PstViewJenisKetetapan.listJoin(start, amount,whereClause,order,level);
        
        for (int i =0 ; i<=listViewJenisKetetapan.size()-1;i++){
            viewJenisKetetapan= (ViewJenisKetetapan) listViewJenisKetetapan.get(i);
            JSONArray ja = new JSONArray();
            ja.put("<option id='ketepanname' value='"+viewJenisKetetapan.getId_ketetapan()+"'>"+viewJenisKetetapan.getKetetapan()+"</option>");
            array.put(ja);
        }
        
        try {
            result.put("aaData", array);
        } catch (Exception e) {

        }
        return result;
    }
    
    /**
     * mencari data wp anak yaitu data perusahaan
     * @param request
     * @param response
     * @param npwpd -> data pencarian 
     * @return 
     */
    public JSONObject listViewNpwpd (HttpServletRequest request, HttpServletResponse response, String npwpd){
        JSONObject result = new JSONObject();
        String namaBadan = request.getParameter("npwpddata");
        long userJnsPjk = FRMQueryString.requestLong(request, "userJnsPjk");
        String[] cols = {""+PstViewNpwpd.fieldNames[PstViewPembayaran.FLD_NPWPD]+""};
      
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
        if(userJnsPjk != 0){
            whereClause += " AND `"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+"` = "+userJnsPjk+" ";
        }
        whereClause += " AND `"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_PARENT_ID]+"`!=0 AND ("
                + "`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` LIKE '%"+npwpd+"%' OR "
                + "rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"` LIKE '%"+namaBadan+"%' OR "
                + "`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` LIKE '%"+namaBadan+"%') LIMIT 10";
       
        int total = -1;
        Vector listViewNpwpd = PstViewNpwpd.listJoin(0,0, whereClause, "");
        total =listViewNpwpd.size();
        
        try {
            result = getDataViewNpwpd(total, request,response,npwpd,namaBadan,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    /**
     * mencari data wp anak yaitu data perusahaan
     * @param total -> total data
     * @param request
     * @param respon
     * @param npwpd -> data pencaharian
     * @param namaBadan
     * @param whereClause
     * @return
     * @throws JSONException 
     */
    public JSONObject getDataViewNpwpd(int total, HttpServletRequest request,HttpServletResponse respon,String npwpd,String namaBadan,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewNpwpd viewNpwpd = new ViewNpwpd();
        String order ="";
        String datanpwpd = "";
        
        Vector listViewNpwpd = PstViewNpwpd.listJoin(start, amount,whereClause,order);
        
        for (int i =0 ; i<=listViewNpwpd.size()-1;i++){
            viewNpwpd = (ViewNpwpd) listViewNpwpd.get(i);
            JSONArray ja = new JSONArray();
            ja.put("<li><button class='no-npwpd' data-id='"+viewNpwpd.getNpwpd()+"'>"+viewNpwpd.getNpwpd()+"    |   <font style=\"font-size: 15px\">"+viewNpwpd.getNamaBadan()+"</font></button></li>");
            array.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("aaData", array);
        } catch (Exception e) {

        }
        return result;
    }
    
    
    //hitung jumlah denda
    public double denda(int tempo_bl,int tempo_th,double jmhlpajak,double services){
        DecimalFormat df = new DecimalFormat("#.##");
        double persen_den = denda_perbln(tempo_bl, tempo_th)/100;
        double jml_denda = persen_den * (jmhlpajak+services) ;
        double tot_den = Double.valueOf(df.format(jml_denda));
        return tot_den;
    }
    //hitung yang harus di bayar
    public double keselu_denda(int tempo_bl,int tempo_th,double jmhlpajak,double services){
        double persen_den = denda_perbln(tempo_bl, tempo_th)/100;
        double jml_denda = ( persen_den * (jmhlpajak+services) )+ (jmhlpajak+services);
        return jml_denda;
    }
    //hitung jmlh denda setiap bulan 2%
    public String keselu_denda_per(int jmhangsuran,double harus_byr,double services){
        double persen_den = 0.02;
        
        String data ="";
        for(int i = 1;i<=jmhangsuran;i++){
            double jmlh_bayartmp = ( persen_den * (harus_byr+services) )+ (harus_byr+services);
            persen_den = persen_den + 0.02;
            data += jmlh_bayartmp;
        }
        return data;
    }
    //hitung jmlh angsuran
    public int jmlh_angsuran(int tempo_bulan,int bts_tahun){
        int bts_bulan = tempo_bulan;
        int tahun = 12;
        int persenDenda = 2;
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
        return totBulan;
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
    public void fecx_denda(){
    
    }
    //update denda
    public String updatedenda(String kodeIdup,double denda,double hrs_bayar,String user,String userid){
        String msgstatus = "";
        try {
            Vector listESPTPD = PstESPTPD.list(0, 0, "KODE_ID_ESPTPD='"+kodeIdup+"'", "");
            if(listESPTPD.size()>0){
                try{
                    ESPTPD updateDenda = (ESPTPD)listESPTPD.get(0);
                    updateDenda.setOID(Long.valueOf(kodeIdup));
                    updateDenda.setEDenda(denda);
                    updateDenda.setEHarusBayar(hrs_bayar);
                    updateDenda.setStatusDoc(1);
                    long oid = PstESPTPD.updatedenda(updateDenda,user,userid);
                    if(oid==0){
                        msgstatus = "SUCCES";
                    }
                }catch(Exception ec){
                }
            }
        } catch (Exception exc) {
            System.out.println(exc);
        }
        return msgstatus;
    }
    
    public String updatelapor(ESPTPD entEsptpd,String user,String userid){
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
                        msgstatus ="SUCCES";
                        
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
    
    public String drawList(Vector objectClass, String approot) {
        //2
        ControlList ctrlist = new ControlList();
        
        ctrlist.addHeader("NPWPD","10%");
        ctrlist.addHeader("Masa Pajak", "10%");
        ctrlist.addHeader("Tahun Pajak", "10%");
        ctrlist.addHeader("Jumlah Omset", "10%");
        ctrlist.addHeader("Tarif", "10%");
	ctrlist.addHeader("Jumlah Pajak","10%");
	ctrlist.addHeader("Service Tax","10%");
        ctrlist.addHeader("Denda","10%");
	ctrlist.addHeader("Pengurangan","10%");
	ctrlist.addHeader("Harus Diabayar","10%");
	ctrlist.addHeader("Keterangan","10%");
	
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        Vector lstLinkData = ctrlist.getLinkData();
	String[] indoMonth = {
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
	Calendar cal = Calendar.getInstance();
	cal.setTime(new Date());
	int month = cal.get(Calendar.MONTH);
        //membuat link menuju ke edit
        //ctrlist.setLinkPrefix("javascript:cmdEdit('");
        //ctrlist.setLinkSufix("')");
        ctrlist.reset();
        
        int index = -1;
        DecimalFormat numberFormat = (DecimalFormat) DecimalFormat.getCurrencyInstance();
	DecimalFormatSymbols numberFormatSymbol = new DecimalFormatSymbols();
	
	numberFormatSymbol.setCurrencySymbol("Rp. ");
	numberFormatSymbol.setMonetaryDecimalSeparator('.');
	numberFormatSymbol.setGroupingSeparator(',');
	
	numberFormat.setDecimalFormatSymbols(numberFormatSymbol);
        Vector rowx = new Vector(1,1);
        for(int i = 0; i < objectClass.size(); i++) {
            ESPTPD esptpd = (ESPTPD) objectClass.get(i);
            
            rowx = new Vector(1,1);
	    rowx.add(""+esptpd.getENPWPD());
            
	    rowx.add(""+indoMonth[Integer.parseInt(esptpd.getEMasaPajak())-1]);
            rowx.add(""+esptpd.getETahunPajak());
	    rowx.add(""+numberFormat.format(Double.parseDouble(esptpd.getEJumlahOmzet())));
	    rowx.add(""+esptpd.getETarif());
	    rowx.add(""+numberFormat.format(esptpd.getEJumlahPajak()));
	    rowx.add(""+numberFormat.format(esptpd.getEServiceTax()));
	    rowx.add(""+numberFormat.format(esptpd.getEDenda()));
	    rowx.add(""+numberFormat.format(esptpd.getEPengurangan()));
	    rowx.add(""+numberFormat.format(esptpd.getEHarusBayar()));
	    rowx.add(""+esptpd.getEKeterangan());
            
	    lstData.add(rowx);
        }
        
        
        return ctrlist.drawBootstrapStrip();
    }
    
    public String drawListOnline(Vector objectClass, String approot) {
        //2
        ControlList ctrlist = new ControlList();
        
        ctrlist.addHeader("NPWPD","10%");
        ctrlist.addHeader("Tanggal", "10%");
        ctrlist.addHeader("Masa Pajak", "10%");
        ctrlist.addHeader("Tahun Pajak", "10%");
        ctrlist.addHeader("Pokok", "10%");
	ctrlist.addHeader("Denda","10%");
	ctrlist.addHeader("Jumlah","10%");
	
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        Vector lstLinkData = ctrlist.getLinkData();
	String[] indoMonth = {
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
	Calendar cal = Calendar.getInstance();
	cal.setTime(new Date());
	int month = cal.get(Calendar.MONTH);
        //membuat link menuju ke edit
        //ctrlist.setLinkPrefix("javascript:cmdEdit('");
        //ctrlist.setLinkSufix("')");
        ctrlist.reset();
        
        int index = -1;
        DecimalFormat numberFormat = (DecimalFormat) DecimalFormat.getCurrencyInstance();
	DecimalFormatSymbols numberFormatSymbol = new DecimalFormatSymbols();
	
	numberFormatSymbol.setCurrencySymbol("Rp. ");
	numberFormatSymbol.setMonetaryDecimalSeparator('.');
	numberFormatSymbol.setGroupingSeparator(',');
	
	numberFormat.setDecimalFormatSymbols(numberFormatSymbol);
        Vector rowx = new Vector(1,1);
        for(int i = 0; i < objectClass.size(); i++) {
            PaymentPhr paymentPhr = (PaymentPhr) objectClass.get(i);
            
            rowx = new Vector(1,1);
	    rowx.add(""+paymentPhr.getNpwpd());
            rowx.add(""+paymentPhr.getTanggal());
	    rowx.add(""+indoMonth[Integer.parseInt(paymentPhr.getMasaPajak())-1]);
            rowx.add(""+paymentPhr.getTahunPajak());
	    rowx.add(""+numberFormat.format(paymentPhr.getPokok()));
	    rowx.add(""+numberFormat.format(paymentPhr.getDenda()));
	    rowx.add(""+numberFormat.format(paymentPhr.getJumlahBayar()));
            
	    lstData.add(rowx);
        }
        
        
        return ctrlist.drawBootstrapStrip();
    }
    
    public String drawListCompare(Vector objectClass, String approot) {
        //2
        ControlList ctrlist = new ControlList();
        
        ctrlist.addHeader("NPWPD","10%");
        ctrlist.addHeader("Masa Pajak", "10%");
        ctrlist.addHeader("Tahun Pajak", "10%");
        ctrlist.addHeader("Jumlah Omset", "10%");
        ctrlist.addHeader("Tarif", "10%");
	ctrlist.addHeader("Jumlah Pajak","10%");
	ctrlist.addHeader("Service Tax","10%");
        ctrlist.addHeader("Denda","10%");
	ctrlist.addHeader("Pengurangan","10%");
	ctrlist.addHeader("Harus Diabayar","10%");
	ctrlist.addHeader("Keterangan","10%");
	ctrlist.addHeader("Aksi","10%");
	
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        Vector lstLinkData = ctrlist.getLinkData();
	String[] indoMonth = {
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
	Calendar cal = Calendar.getInstance();
	cal.setTime(new Date());
	int month = cal.get(Calendar.MONTH);
        //membuat link menuju ke edit
        //ctrlist.setLinkPrefix("javascript:cmdEdit('");
        //ctrlist.setLinkSufix("')");
        ctrlist.reset();
        
        int index = -1;
        DecimalFormat numberFormat = (DecimalFormat) DecimalFormat.getCurrencyInstance();
	DecimalFormatSymbols numberFormatSymbol = new DecimalFormatSymbols();
	
	numberFormatSymbol.setCurrencySymbol("Rp. ");
	numberFormatSymbol.setMonetaryDecimalSeparator('.');
	numberFormatSymbol.setGroupingSeparator(',');
	
	numberFormat.setDecimalFormatSymbols(numberFormatSymbol);
        Vector rowx = new Vector(1,1);
        for(int i = 0; i < objectClass.size(); i++) {
            CompareEsptpd compareEsptpd = (CompareEsptpd) objectClass.get(i);
            
            rowx = new Vector(1,1);
	    rowx.add(""+compareEsptpd.getCompareENpwpd());
            
	    rowx.add(""+indoMonth[Integer.parseInt(compareEsptpd.getCompareEMasaPajak())-1]);
            rowx.add(""+compareEsptpd.getCompareETahunPajak());
	    rowx.add(""+numberFormat.format(Double.parseDouble(compareEsptpd.getCompareEJumlahOmzet())));
	    rowx.add(""+compareEsptpd.getCompareETarif());
	    rowx.add(""+numberFormat.format(compareEsptpd.getCompareEJumlahPajak()));
	    rowx.add(""+numberFormat.format(compareEsptpd.getCompareEServiceTax()));
	    rowx.add(""+numberFormat.format(compareEsptpd.getCompareEDenda()));
	    rowx.add(""+numberFormat.format(compareEsptpd.getCompareEPengurangan()));
	    rowx.add(""+numberFormat.format(compareEsptpd.getCompareEHarusBayar()));
            rowx.add("Status");
	    rowx.add(""+compareEsptpd.getCompareEKeterangan());
	    String datalampiran= "<div class=\"dropdown\">\n" 
                    + "<button class=\"btn btn-success dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\">Action\n" 
                    + "</button>\n" 
                    + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n"
                    + "<li class='editLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-pencil\"></i> Edit</a></li>\n" 
                    + "<li class=\"divider\"></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='1'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 1</a></li>\n" ;
                            
                    if(AppSetting.LAMPIRAN_PRINT==AppSetting.DISPENDA_GIANYAR){
                        datalampiran=datalampiran
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='2'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 2</a></li>\n" 

                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='3'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 3</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='4'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 4</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='5'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 5</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='6'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 6</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='7'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" href=\"#\">"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 7</a></li>\n" 

                    + "</ul>\n" 
                                    + "</div>";
                    } 
            rowx.add(""+datalampiran);
	    lstData.add(rowx);
        }
        
        
        return ctrlist.drawBootstrapStrip();
    }
    
    public JSONObject listCompareESPTPD (HttpServletRequest request, HttpServletResponse response,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_NPWPD]+"", 
                         ""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_NAMA_USAHA]+"", 
                         ""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_MASA_PAJAK]+"", 
                         ""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_TAHUN_PAJAK]+"",
                         ""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_JUMLAH_PAJAK]+"",
                         ""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_DENDA]+"",
                         ""+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_HARUS_DIBAYAR]+""};
    
        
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
        String whereClause = "view_simpatda_belum_bayar."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_NPWPD]+"='"+user+"'";
        
        //Vector listCompareESPTPD = PstCompareEsptpd.listJoin(0, 0, whereClause, "",kategori,tglawal,tglakhir);
        
        Vector listCompareESPTPD = PstCompareEsptpd.listJoinDenda(0, 0,whereClause, "",kategori,tglawal,tglakhir,massap,tahunp,typecari);
        
        int total = -1;
        total =listCompareESPTPD.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataCompareESPTPD(total, request,user,kategori,tglawal,tglakhir,massap,tahunp,typecari);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    
    public JSONObject getDataCompareESPTPD(int total, HttpServletRequest request,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        CompareEsptpd compareEsptpd = new CompareEsptpd();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        
        
        String whereClause = "view_simpatda_belum_bayar."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_NPWPD]+"='"+user+"'";
        
        if (this.searchTerm == null){
            whereClause += "";                  
        }else{
            whereClause +=" and(";
            whereClause +=" view_e_sptpd."+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or view_simpatda_belum_bayar."+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstCompareEsptpd.fieldNames[PstCompareEsptpd.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        if (this.colOrder>=0){
            order += "view_simpatda_belum_bayar."+colName+" "+dir+"";
        }
        
        //Vector listCompareESPTPD = PstCompareEsptpd.listJoin(start, amount,whereClause,order,kategori,tglawal,tglakhir);
        Vector listCompareESPTPD = PstCompareEsptpd.listJoinDenda(start, amount,whereClause,order,kategori,tglawal,tglakhir,massap,tahunp,typecari);
        String button= new String();
        int count=0;
        for (int i =0 ; i<=listCompareESPTPD.size()-1;i++){
            compareEsptpd = (CompareEsptpd) listCompareESPTPD.get(i);
            JSONArray ja = new JSONArray();
            count = count+1;
            double besar_denda = denda_perbln(Integer.valueOf(compareEsptpd.getCompareEMasaPajak()),  Integer.valueOf(compareEsptpd.getCompareETahunPajak()));
            button ="";
//            if(AppSetting.TYPE_APP_BACKOFFICE==AppSetting.APP_PHRH){
//                 ja.put(""+compareEsptpd.getKodeId());
//            }else{
//                 ja.put(""+count);
//            }
            ja.put(compareEsptpd.getCompareENpwpd());
            ja.put(compareEsptpd.getCompareENamaUsaha());
            ja.put(indoMonth[Integer.parseInt(compareEsptpd.getCompareEMasaPajak())-1]);
            ja.put(compareEsptpd.getCompareETahunPajak());
//            ja.put("Rp. "+decimalFormat.format(Double.parseDouble(compareEsptpd.getCompareEJumlahOmzet())));
//            ja.put(compareEsptpd.getCompareETarif());
            ja.put("Rp. "+decimalFormat.format(compareEsptpd.getCompareEJumlahPajak()+compareEsptpd.getCompareEServiceTax()));
//            ja.put("Rp. "+decimalFormat.format(compareEsptpd.getCompareEServiceTax()));
            ja.put("Rp. "+decimalFormat.format(compareEsptpd.getCompareEDenda())+" ("+Math.round(besar_denda)+"%)");
//            ja.put("Rp. "+decimalFormat.format(compareEsptpd.getCompareEPengurangan()));
            ja.put("Rp. "+decimalFormat.format(compareEsptpd.getCompareEHarusBayar()));
            
            //ja.put("<a target=\"_blank\" href='"+approot+"/wpupload/document/"+compareEsptpd.getCompareENpwpd()+"/"+compareEsptpd.getNamaDocumentUpload()+"'>"+compareEsptpd.getNamaDocumentUpload()+"</a>");
            
//            String id = "";
//            if(AppSetting.TYPE_APP_BACKOFFICE == AppSetting.APP_PHRH){
//                id = Long.toString(compareEsptpd.getKodeId());
//            }else{
//                id = compareEsptpd.getCompareENpwpd().replace(".", "");
//            }
//            
//            boolean transferDataBank = PstESPTPD.getCountHistory(id, compareEsptpd.getCompareETahunPajak(),compareEsptpd.getCompareEMasaPajak());
//            if(transferDataBank){
//                ja.put("Data Sudah di Bank");
//            }else{
//                ja.put("Dalam Proses");
//            }
            
            //if(compareEsptpd.getCompareEDenda()==0){
            button += "<div class=\"dropdown\">\n" 
                    + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
                    + "data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-idbadan='"+compareEsptpd.getKodeId()+"' "
                    + "data-kategori='"+kategori+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='1'"
                    + "role=\"presentation\""
                    + ">Print\n" 
                    + "</button>\n" ;
//                    + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n"
//                    + "<li class='editLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-pencil\"></i> Edit</a></li>\n" 
//                        
//                    + "<li class='uploadDocument' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-upload\"></i> Upload Document</a></li>\n" 
//                    + "<li class=\"divider\"></li>\n" 
                    
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-idbadan='"+compareEsptpd.getKodeId()+"' "
//                    + "data-kategori='"+kategori+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='1'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 1</a></li>\n" ;
            //}
            
            
            if(AppSetting.LAMPIRAN_PRINT==AppSetting.DISPENDA_GIANYAR){
                button=button
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='2'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 2</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='3'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 3</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='4'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 4</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='5'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 5</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='6'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 6</a></li>\n" 
                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='7'"
                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 7</a></li>\n" 
                    + "</ul>\n" 
                    + "</div>";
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
            System.out.print(e);
        }
        
        return result;
    }
    
    public JSONObject listViewAllSimpatda (HttpServletRequest request, HttpServletResponse response,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KODE_ID_ESPTPD]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NPWPD]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NAMA_BADAN]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_MASA_PAJAK]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TAHUN_PAJAK]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_JUMLAH_PAJAK]+"",
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_DENDA]+"",
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_HARUS_DIBAYAR]+"",
                         "ACTION"};
      
        int amount = 10;
        int start = 0;
        int col = 0;
        String dir = "desc";
        String sStart = request.getParameter("iDisplayStart");
        String sAmount = request.getParameter("iDisplayLength");
        String sCol = request.getParameter("iSortCol_1");
        String sdir = request.getParameter("sSortDir_1");
        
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
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            //whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewAllSimpatda = PstViewAllSimpatda.listJoin(0,0, whereClause,"",user,kategori,tglawal,tglakhir,massap,tahunp,typecari);
        total =listViewAllSimpatda.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewAllSimpatda(total, request,user,kategori,tglawal,tglakhir,massap,tahunp,typecari);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    
    public JSONObject getDataViewAllSimpatda(int total, HttpServletRequest request,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewAllSimpatda viewAllSimpatda = new ViewAllSimpatda();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            //whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or view_nama_badan."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or view_e_sptpd."+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        
        
        if (this.colOrder>=0){
            //order += ""+PstViewAllSimpatda.TBL_VIEW_ALL_SIMPATDA+"."+colName+" "+dir+"";
            //order += "tgl_input DESC";
        } else {
            
        }
        
        Vector listViewAllSimpatda = PstViewAllSimpatda.listJoin(start, amount,whereClause,order,user,kategori,tglawal,tglakhir,massap,tahunp,typecari);
        
        for (int i =0 ; i<=listViewAllSimpatda.size()-1;i++){
            viewAllSimpatda = (ViewAllSimpatda) listViewAllSimpatda.get(i);
            JSONArray ja = new JSONArray();
            
            try{
                
            ja.put(viewAllSimpatda.getId());
            ja.put(viewAllSimpatda.getNpwpd());
                if(Integer.parseInt(viewAllSimpatda.getMasaPajak())==0){
                    viewAllSimpatda.setMasaPajak("0");
                }
            ja.put(viewAllSimpatda.getNama());
            ja.put(indoMonth[Integer.parseInt(viewAllSimpatda.getMasaPajak())-1]);
            ja.put(viewAllSimpatda.getTahunPajak());
            ja.put("Rp. "+decimalFormat.format(viewAllSimpatda.getJumlah()+viewAllSimpatda.getService()));
            ja.put("Rp. "+decimalFormat.format(viewAllSimpatda.getDenda()));
            ja.put("Rp. "+decimalFormat.format(viewAllSimpatda.getJumlahbayar()));
            
          //  boolean isEsptpd = PstESPTPD.checkESPTDEXIST("NPWPD='"+viewAllSimpatda.getNpwpd()+" and MASA_PAJAK='"+indoMonth[Integer.parseInt(viewAllSimpatda.getMasaPajak())-1]+"' and TAHUN_PAJAK='"+viewAllSimpatda.getTahunPajak()+"'");
//            if(viewAllSimpatda.getStatusDoc() == 0){
//                ja.put("Menunggu Persetujuan Penetapan");
//            }else{
//                ja.put("Ditetapkan");
//            }
            String button = "<div class=\"dropdown\">\n" 
                    + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
                    + "data-masa-pajak='"+viewAllSimpatda.getMasaPajak()+"'"
                    + "data-tahun-pajak='"+viewAllSimpatda.getTahunPajak()+"' "
                    + "data-npwpd='"+viewAllSimpatda.getNpwpd()+"' "
                    + "data-idbadan='"+viewAllSimpatda.getId()+"' "
                    + "data-kategori='"+kategori+"' "
                    + "data-approot='"+approot+"'"
                    + "data-lampiran='1'"
                    + "role=\"presentation\""
                    + ">Print\n" 
                    + "</button>\n" ;
//                    + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n"
//                    + "<li class='printLaporan' data-masa-pajak='"+viewAllSimpatda.getMasaPajak()+"'"
//                    + "data-tahun-pajak='"+viewAllSimpatda.getTahunPajak()+"' "
//                    + "data-npwpd='"+viewAllSimpatda.getNpwpd()+"' "
//                    + "data-idbadan='"+viewAllSimpatda.getId()+"' "
//                    + "data-kategori='"+kategori+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='1'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 1</a></li>\n" ;
            
            String check = "";
            if(viewAllSimpatda.getStatusDoc()!=1){
                check = "<button class=\"btn btn-success btnapprove\" type=\"button\"  value=\"'"+viewAllSimpatda.getKodeId()+"'\">Tetapkan</button>\n";
            }
            
            if(user.equals("0")){
                ja.put(""+check);
            }else{
                ja.put(""+button);
            }
            array.put(ja);
            }catch(Exception ex){
                System.out.print(ex);   
            }
        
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
    
    public JSONObject listViewPembayaranSimpatda (HttpServletRequest request, HttpServletResponse response,String user,String kategori,String tglawal,String tglakhir){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_NPWPD]+"", 
                         ""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_NAMA_USAHA]+"", 
                         ""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_MASA_PAJAK]+"", 
                         ""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_TAHUN_PAJAK]+"", 
                         ""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_JUMLAH_PAJAK]+"",
                         ""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_DENDA]+"",
                         ""+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_HARUS_BAYAR]+""};
      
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
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            //whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewPembayaranSimpatda = PstViewPembayaranSimpatda.listJoin(0,0, whereClause, "",user,kategori,tglawal,tglakhir);
        total =listViewPembayaranSimpatda.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewPembayaranSimpatda(total, request,user,kategori,tglawal,tglakhir);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    
    public JSONObject getDataViewPembayaranSimpatda(int total, HttpServletRequest request,String user,String kategori,String tglawal,String tglakhir) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewPembayaranSimpatda viewPembayaranSimpatda = new ViewPembayaranSimpatda();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_NAMA_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_HARUS_BAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            //whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +="(view_e_sptpd."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or view_nama_badan."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_NAMA_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or view_e_sptpd."+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaranSimpatda.fieldNames[PstViewPembayaranSimpatda.FLD_HARUS_BAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            //order += ""+PstViewPembayaranSimpatda.TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+colName+" "+dir+"";
        }
        
        Vector listViewPembayaranSimpatda = PstViewPembayaranSimpatda.listJoin(start, amount,whereClause,order,user,kategori,tglawal,tglakhir);
        
        for (int i =0 ; i<=listViewPembayaranSimpatda.size()-1;i++){
            viewPembayaranSimpatda = (ViewPembayaranSimpatda) listViewPembayaranSimpatda.get(i);
            JSONArray ja = new JSONArray();
            
            double besar_denda = denda_perbln(Integer.valueOf(viewPembayaranSimpatda.getMasaPajak()),  Integer.valueOf(viewPembayaranSimpatda.getTahunPajak()));
            
            ja.put(viewPembayaranSimpatda.getNpwpd());
            ja.put(viewPembayaranSimpatda.getNamaUsaha());
            ja.put(indoMonth[Integer.parseInt(viewPembayaranSimpatda.getMasaPajak())-1]);
            ja.put(viewPembayaranSimpatda.getTahunPajak());
            ja.put("Rp. "+decimalFormat.format(viewPembayaranSimpatda.getTotalPajak()+viewPembayaranSimpatda.getServiceTax()));
            ja.put("Rp. "+decimalFormat.format(viewPembayaranSimpatda.getDenda())+"("+Math.round(besar_denda)+"%)");
            ja.put("Rp. "+decimalFormat.format(viewPembayaranSimpatda.getHarusBayar()));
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
    //list table pembayaran
    public JSONObject listViewPembayaran (HttpServletRequest request, HttpServletResponse response,String user,String kategori,String tglawal,String tglakhir){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+"", 
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+"", 
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_MASA_PAJAK]+"", 
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_TAHUN_PAJAK]+"", 
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JUMLAH_PAJAK]+"",
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_DENDA]+"",
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_HARUS_DIBAYAR]+""};
      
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
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewPembayaran = PstViewPembayaran.listJoin(0,0, whereClause, "",kategori,tglawal,tglakhir);
        total =listViewPembayaran.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewPembayaran(total, request,user,kategori,tglawal,tglakhir);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewPembayaran(int total, HttpServletRequest request,String user,String kategori,String tglawal,String tglakhir) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewPembayaran viewPembayaran = new ViewPembayaran();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and(";
                whereClause +=" "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listViewPembayaran = PstViewPembayaran.listJoin(start, amount,whereClause,order,kategori,tglawal,tglakhir);
        
        for (int i =0 ; i<=listViewPembayaran.size()-1;i++){
            viewPembayaran = (ViewPembayaran) listViewPembayaran.get(i);
            JSONArray ja = new JSONArray();
            double bayar_denda = denda(Integer.parseInt(viewPembayaran.getMASA_PAJAK()),Integer.parseInt(viewPembayaran.getTAHUN_PAJAK()),viewPembayaran.getJUMLAH_PAJAK(),viewPembayaran.getSERVICES());
            double besar_denda = denda_perbln(Integer.valueOf(viewPembayaran.getMASA_PAJAK()),  Integer.valueOf(viewPembayaran.getTAHUN_PAJAK()));
            
            ja.put(viewPembayaran.getNPWPD());
            ja.put(viewPembayaran.getNama());
            ja.put(indoMonth[Integer.parseInt(viewPembayaran.getMASA_PAJAK())-1]);
            ja.put(viewPembayaran.getTAHUN_PAJAK());
            ja.put("Rp. "+decimalFormat.format(Integer.valueOf((int)viewPembayaran.getJUMLAH_PAJAK())));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+decimalFormat.format(viewPembayaran.getDENDA())+" ("+Math.round(besar_denda)+"%)");
            ja.put("Rp. "+decimalFormat.format(viewPembayaran.getHARUS_DIBAYAR()));//keselu_denda(Integer.valueOf(viewDenda.getBulan()), Integer.valueOf(viewDenda.getTahun()), Integer.valueOf(viewDenda.getTagihan_pajak()))));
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
    public JSONObject listViewSudahBayar (HttpServletRequest request, HttpServletResponse response,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari,String jnsusaha,String jnspajak){
        JSONObject result = new JSONObject();
        String abt_jenis = FRMQueryString.requestString(request,"abt_jenis");
        String[] cols = {"NO",
                        "Tanggal Pembayaran", 
                        "Nama Badan", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NPWPD]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_MASA_PAJAK]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TAHUN_PAJAK]+"",
                        "Pokok",
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_DENDA]+"",
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_HARUS_DIBAYAR]+"",
                        "Keterangan",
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
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
        
                if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"` like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and ("+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"` like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        String findjsnusaha = "";
        if(jnsusaha.equals("00")){
        }else{
            findjsnusaha = " AND `view_e_sptpd`.`KODE_PAJAK` = "+jnsusaha+"";
        }
        
        if(!jnspajak.equals("0")){
            findjsnusaha += " AND `view_e_sptpd`.`TYPE_PAJAK` = "+jnspajak+"";
        }
        
        String searchwhere = "";
        if(typecari.equals("1324")){
            searchwhere += " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "+findjsnusaha+"";
        }if(typecari.equals("1325")){
            searchwhere += " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' "+findjsnusaha+"";
        }if (typecari.equals("1326")) {
            searchwhere += " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "+findjsnusaha+"";    
        }if (Integer.valueOf(abt_jenis) != 404) {
           searchwhere += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abt_jenis;
        }
        
        int total = -1;
        Vector listViewSudahBayar = PstViewSudahBayar.listJoinNb(0,0, whereClause, "",kategori,searchwhere+" "+findjsnusaha);
        total =listViewSudahBayar.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewSudahBayar(total, request,user,kategori,tglawal,tglakhir,massap,tahunp,typecari,jnsusaha,jnspajak,abt_jenis);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewSudahBayar(int total, HttpServletRequest request,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari,String jnsusaha,String jnspajak,String abt_jenis) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        //ViewSudahBayar viewSudahBayar = new ViewSudahBayar();
//        ESPTPD entEsptpd = new ESPTPD(); 
//        NamaBadan entNamaBadan = new NamaBadan();
//        Subjenisusaha entSubjenisusaha = new Subjenisusaha();
//        PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = new PaymentPhrforOpenPhr();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"` like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and ("+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"` like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewSudahBayar.TBL_VIEW_E_SPTPD+"."+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KODE_ID_ESPTPD]+" "+dir+"";
        }
        
        String findjsnusaha = "";
        if(jnsusaha.equals("00")){
        }else{
            findjsnusaha += " AND `view_e_sptpd`.`KODE_PAJAK` = "+jnsusaha+"";
        }
        
         if(!jnspajak.equals("0")){
            findjsnusaha += " AND `view_e_sptpd`.`TYPE_PAJAK` = "+jnspajak+"";
        }
        
        
        String searchwhere = "";
        if(typecari.equals("1324")){
            searchwhere += " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "+findjsnusaha+"";
        }if(typecari.equals("1325")){
            searchwhere += " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' "+findjsnusaha+"";
        }if (typecari.equals("1326")) {
            searchwhere += " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "+findjsnusaha+"";    
        }if (Integer.valueOf(abt_jenis) != 404) {
           searchwhere += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abt_jenis;
        }
        
        Vector listViewSudahBayar = PstViewSudahBayar.listJoinNb(start, amount,whereClause,order,kategori,searchwhere+" "+findjsnusaha);
        String button= new String();
        int jumlah = 0;
        for (int i =0 ; i<=listViewSudahBayar.size()-1;i++){
            
            Vector temp = (Vector) listViewSudahBayar.get(i);
            
            ESPTPD entEsptpd = (ESPTPD) temp.get(0);
            NamaBadan entNamaBadan = (NamaBadan) temp.get(1);//1
            Subjenisusaha entSubjenisusaha = (Subjenisusaha) temp.get(2);//2
            PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr) temp.get(3); //3
            
            jumlah = jumlah + 1;
            button ="";
            //viewSudahBayar = (ViewSudahBayar) listViewSudahBayar.get(i);
            JSONArray ja = new JSONArray();
            //double bayar_denda = denda(Integer.valueOf(viewSudahBayar.getMASA_PAJAK()),Integer.valueOf(viewSudahBayar.getTAHUN_PAJAK()),viewSudahBayar.getJUMLAH_PAJAK());
            double besar_denda = Math.round(denda_perbln(Integer.valueOf(entEsptpd.getEMasaPajak()),  Integer.valueOf(entEsptpd.getETahunPajak())));
            
            ja.put(jumlah);
            ja.put(entPaymentPhrforOpenPhr.getTglTransaksi());
            ja.put(entPaymentPhrforOpenPhr.getNoId());
            //get nama badan
//            Vector listNamaBadan = PstNamaBadan.list(0,0, "`NPWPD` = '"+entEsptpd.getENPWPD()+"' AND "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+" = "+viewSudahBayar.getID_NAMA_BADAN()+"", "");
//            NamaBadan namabadan = (NamaBadan)listNamaBadan.get(0);
            ja.put(entNamaBadan.getNbNamaBadan());
            
            //get jenis usaha
//            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+viewSudahBayar.getKODE_PAJAK()+"", "");
//            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
            ja.put(entSubjenisusaha.getNama());
            
            ja.put(entEsptpd.getENPWPD());
            ja.put(indoMonth[Integer.parseInt(entEsptpd.getEMasaPajak())-1]);
            ja.put(entEsptpd.getETahunPajak());
            ja.put("Rp. "+decimalFormat.format(entPaymentPhrforOpenPhr.getPokok()+entEsptpd.getEServiceTax()));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+decimalFormat.format(entPaymentPhrforOpenPhr.getDenda())+" ");//("+Math.round(besar_denda)+"%)");
            ja.put("Rp. "+decimalFormat.format(entPaymentPhrforOpenPhr.getTagihan()));//keselu_denda(Integer.valueOf(viewDenda.getBulan()), Integer.valueOf(viewDenda.getTahun()), Integer.valueOf(viewDenda.getTagihan_pajak()))));
            ja.put(entEsptpd.getEKeterangan());
            button = "<div class=\"dropdown\">\n" 
                    + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
                    + "data-masa-pajak='"+entEsptpd.getEMasaPajak()+"'"
                    + "data-tahun-pajak='"+entEsptpd.getETahunPajak()+"' "
                    + "data-npwpd='"+entEsptpd.getENPWPD()+"' "
                    + "data-idbadan='"+entEsptpd.getOID()+"' "
                    + "data-kategori='6' "
                    + "data-approot='/dTaxintegration'"
                    + "data-lampiran='1'"
                    + "role=\"presentation\">Print\n" 
                    + "</button>\n" ;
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
    
    //======list generate sspd======
    public JSONObject listGenerateSspd (HttpServletRequest request, HttpServletResponse response,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari,String jnsusaha,String jnspajak){
        JSONObject result = new JSONObject();
        String abt_jenis = FRMQueryString.requestString(request,"abt_jenis");
        String[] cols = {"NO",
                        "Tanggal Pembayaran", 
                        "Nama Badan", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_NPWPD]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_MASA_PAJAK]+"", 
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_TAHUN_PAJAK]+"",
                        "Pokok",
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_DENDA]+"",
                        ""+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_HARUS_DIBAYAR]+"",
                        "Keterangan",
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
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
        
                if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"` like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and ("+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"` like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        String findjsnusaha = "";
        if(jnsusaha.equals("00")){
        }else{
            findjsnusaha = " AND `view_e_sptpd`.`KODE_PAJAK` = "+jnsusaha+"";
        }
        
        if(!jnspajak.equals("0")){
            findjsnusaha += " AND `view_e_sptpd`.`TYPE_PAJAK` = "+jnspajak+"";
        }
        
        String searchwhere = "";
        if(typecari.equals("1324")){
            searchwhere += " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "+findjsnusaha+"";
        }if(typecari.equals("1325")){
            searchwhere += " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' "+findjsnusaha+"";
        }if (typecari.equals("1326")) {
            searchwhere += " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "+findjsnusaha+"";    
        }if (Integer.valueOf(abt_jenis) != 404) {
           searchwhere += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abt_jenis;
        }
        
        int total = -1;
        Vector listViewSudahBayar = PstViewSudahBayar.listJoinNb(0,0, whereClause, "",kategori,searchwhere+" "+findjsnusaha);
        total =listViewSudahBayar.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getGenerateSspd(total, request,user,kategori,tglawal,tglakhir,massap,tahunp,typecari,jnsusaha,jnspajak,abt_jenis);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getGenerateSspd(int total, HttpServletRequest request,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari,String jnsusaha,String jnspajak,String abt_jenis) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        //ViewSudahBayar viewSudahBayar = new ViewSudahBayar();
//        ESPTPD entEsptpd = new ESPTPD(); 
//        NamaBadan entNamaBadan = new NamaBadan();
//        Subjenisusaha entSubjenisusaha = new Subjenisusaha();
//        PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = new PaymentPhrforOpenPhr();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"` like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and ("+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"`.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_POKOK]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_DENDA]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"` like '%"+this.searchTerm+"%'";
                whereClause +=" or `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"` like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewSudahBayar.TBL_VIEW_E_SPTPD+"."+PstViewSudahBayar.fieldNames[PstViewSudahBayar.FLD_KODE_ID_ESPTPD]+" "+dir+"";
        }
        
        String findjsnusaha = "";
        if(jnsusaha.equals("00")){
        }else{
            findjsnusaha += " AND `view_e_sptpd`.`KODE_PAJAK` = "+jnsusaha+"";
        }
        
         if(!jnspajak.equals("0")){
            findjsnusaha += " AND `view_e_sptpd`.`TYPE_PAJAK` = "+jnspajak+"";
        }
        
        
        String searchwhere = "";
        if(typecari.equals("1324")){
            searchwhere += " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "+findjsnusaha+"";
        }if(typecari.equals("1325")){
            searchwhere += " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' "+findjsnusaha+"";
        }if (typecari.equals("1326")) {
            searchwhere += " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "+findjsnusaha+"";    
        }if (Integer.valueOf(abt_jenis) != 404) {
           searchwhere += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abt_jenis;
        }
        
        Vector listViewSudahBayar = PstViewSudahBayar.listJoinNb(start, amount,whereClause,order,kategori,searchwhere+" "+findjsnusaha);
        String button= new String();
        int jumlah = 0;
        for (int i =0 ; i<=listViewSudahBayar.size()-1;i++){
            
            Vector temp = (Vector) listViewSudahBayar.get(i);
            
            ESPTPD entEsptpd = (ESPTPD) temp.get(0);
            NamaBadan entNamaBadan = (NamaBadan) temp.get(1);//1
            Subjenisusaha entSubjenisusaha = (Subjenisusaha) temp.get(2);//2
            PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr) temp.get(3); //3
            
            jumlah = jumlah + 1;
            button ="";
            //viewSudahBayar = (ViewSudahBayar) listViewSudahBayar.get(i);
            JSONArray ja = new JSONArray();
            //double bayar_denda = denda(Integer.valueOf(viewSudahBayar.getMASA_PAJAK()),Integer.valueOf(viewSudahBayar.getTAHUN_PAJAK()),viewSudahBayar.getJUMLAH_PAJAK());
            double besar_denda = Math.round(denda_perbln(Integer.valueOf(entEsptpd.getEMasaPajak()),  Integer.valueOf(entEsptpd.getETahunPajak())));
            
            ja.put(jumlah);
            ja.put(entPaymentPhrforOpenPhr.getTglTransaksi());
            //get nama badan
//            Vector listNamaBadan = PstNamaBadan.list(0,0, "`NPWPD` = '"+entEsptpd.getENPWPD()+"' AND "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+" = "+viewSudahBayar.getID_NAMA_BADAN()+"", "");
//            NamaBadan namabadan = (NamaBadan)listNamaBadan.get(0);
            ja.put(entNamaBadan.getNbNamaBadan());
            
            //get jenis usaha
//            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+viewSudahBayar.getKODE_PAJAK()+"", "");
//            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
            ja.put(entSubjenisusaha.getNama());
            
            ja.put(entEsptpd.getENPWPD());
            ja.put(indoMonth[Integer.parseInt(entEsptpd.getEMasaPajak())-1]);
            ja.put(entEsptpd.getETahunPajak());
            ja.put("Rp. "+decimalFormat.format(entPaymentPhrforOpenPhr.getPokok()+entEsptpd.getEServiceTax()));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+decimalFormat.format(entPaymentPhrforOpenPhr.getDenda())+" ");//("+Math.round(besar_denda)+"%)");
            ja.put("Rp. "+decimalFormat.format(entPaymentPhrforOpenPhr.getTagihan()));//keselu_denda(Integer.valueOf(viewDenda.getBulan()), Integer.valueOf(viewDenda.getTahun()), Integer.valueOf(viewDenda.getTagihan_pajak()))));
            if (!entEsptpd.getENoSSPD().equals("")) {
                ja.put("Sudah Terbuat No SSPD");
            }else{
                ja.put("<i style='color:red;'>Belum Terbuat No SSPD</i>");
            }
            
            if(entEsptpd.getENoSSPD().equals("")){
                 button += "-";
            }else{
                 button += "<div class=\"dropdown\">\n" 
                + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
                + "data-masa-pajak='"+entEsptpd.getEMasaPajak()+"' "
                + "data-tahun-pajak='"+entEsptpd.getETahunPajak()+"' "
                + "data-npwpd='"+entEsptpd.getENPWPD()+"' "
                + "data-idbadan='"+entEsptpd.getOID()+"' "
                + "data-kategori='"+AppSetting.PRINT_SSPD+"' "
                + "data-approot='/dTaxintegration'"
                + "data-lampiran='1'"
                + "role=\"presentation\">Print\n" 
                + "</button>\n" ;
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
            System.out.print(e);
        }
        
        return result;
    }
    //=====end generate sspd========
    
    //list table belum bayar
    public JSONObject listViewBlmBayar (HttpServletRequest request, HttpServletResponse response,String user,String kategori,String tglawal,String tglAkhir,String massap,String tahunp,String typecari,String jnsusaha,String jnspajak){
        String abt_jenis = FRMQueryString.requestString(request,"abt_jenis");
        
        JSONObject result = new JSONObject();
        String[] cols = {""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+"", 
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_ID_ESPTPD]+"",
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_nama]+"",
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_PAJAK]+"",
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+"", 
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+"", 
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+"",
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_DENDA]+"",
                        ""+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_HARUS_DIBAYAR]+"",
                        "Aksi"};
      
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
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_nama]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and(";
                whereClause +=" "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" "+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_nama]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        String findjsnusaha = "";
        if(Integer.valueOf(jnsusaha) != 0){
            findjsnusaha += " AND `view_e_sptpd`.`KODE_PAJAK` = "+jnsusaha+"";
        }
        if(!jnspajak.equals("0")){
            findjsnusaha += " AND `view_e_sptpd`.`TYPE_PAJAK` = "+jnspajak+"";
        }
        
        String searchwhere ="";
        if(typecari.equals("1324")){
            searchwhere += " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglAkhir+"' "+findjsnusaha;
        }if(typecari.equals("1325")){
            searchwhere += " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' "+findjsnusaha;
        }if (typecari.equals("1326")) {
            searchwhere += " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglAkhir+"' "+findjsnusaha;    
        }if (Integer.valueOf(abt_jenis) != 404) {
           searchwhere += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abt_jenis;
        }
      
        int total = -1;
        Vector listViewBelumBayar = PstViewBelumBayar.listJoinNb(0,0, whereClause+" "+searchwhere+" "+findjsnusaha , "",kategori,"");
        total =listViewBelumBayar.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewBelumBayar(total, request,user,kategori,tglawal,tglAkhir,massap,tahunp,typecari,jnsusaha,jnspajak,abt_jenis);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewBelumBayar(int total, HttpServletRequest request,String user,String kategori,String tglawal,String tglAkhir,String massap,String tahunp,String typecari,String jnsusaha,String jnspajak,String abt_jenis) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_nama]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and(";
                whereClause +=" "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" "+PstViewBelumBayar.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_nama]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+PstViewBelumBayar.fieldNames[PstViewBelumBayar.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewBelumBayar.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        String findjsnusaha = "";
        if(Integer.valueOf(jnsusaha) != 0){
            findjsnusaha += " AND `view_e_sptpd`.`KODE_PAJAK` = "+jnsusaha+"";
        }
        if(jnspajak.equals("0")){
            findjsnusaha += " AND `view_e_sptpd`.`TYPE_PAJAK` = "+jnspajak+"";
        }
        
        String searchwhere ="";
        if(typecari.equals("1324")){
            searchwhere += " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglAkhir+"' "+findjsnusaha;
        }if(typecari.equals("1325")){
            searchwhere += " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' "+findjsnusaha;
        }if (typecari.equals("1326")) {
            searchwhere += " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglAkhir+"' "+findjsnusaha;    
        }if (Integer.valueOf(abt_jenis) != 404) {
           searchwhere += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abt_jenis;
        }
      
        
        Vector listViewBelumBayar = PstViewBelumBayar.listJoinNb(start, amount,whereClause+" "+searchwhere+" "+findjsnusaha,order,kategori,"");
        String button= new String();
        
        for (int i =0 ; i<=listViewBelumBayar.size()-1;i++){
            Vector tmp = (Vector) listViewBelumBayar.get(i);
            ESPTPD entEsptpd = (ESPTPD) tmp.get(0);
            Subjenisusaha entSubjenisusaha = (Subjenisusaha) tmp.get(1);
            NamaBadan entBadan =  (NamaBadan) tmp.get(2);
            
            button ="";
            JSONArray ja = new JSONArray();
            //int bayar_denda = Math.round(denda(Integer.valueOf(viewBelumBayar.getMASA_PAJAK()),Integer.valueOf(viewBelumBayar.getTAHUN_PAJAK()),(int)viewBelumBayar.getJUMLAH_PAJAK()));
            double besar_denda = 0;
//            if(!jnspajak.equals(""+AppSetting.TYPE_REPORT_ABT)){
//             besar_denda = denda_perbln(Integer.valueOf(entEsptpd.getEMasaPajak()),  Integer.valueOf(entEsptpd.getETahunPajak()));
//            }
            
            ja.put(entEsptpd.getENPWPD());
            ja.put(entEsptpd.geteOid());
            ja.put(entBadan.getNbNamaBadan());
            
            ja.put(entBadan.getNbJenisUsaha());
                    
            ja.put(indoMonth[Integer.parseInt(entEsptpd.getEMasaPajak())-1]);
            ja.put(entEsptpd.getETahunPajak());
            ja.put("Rp. "+decimalFormat.format(entEsptpd.getEJumlahPajak()+entEsptpd.getEServiceTax()));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+decimalFormat.format(entEsptpd.getEDenda())+" ("+Math.round(besar_denda)+"%)");
            ja.put("Rp. "+decimalFormat.format(entEsptpd.getEHarusBayar()));//keselu_denda(Integer.valueOf(viewDenda.getBulan()), Integer.valueOf(viewDenda.getTahun()), Integer.valueOf(viewDenda.getTagihan_pajak()))));
            kategori = (kategori == "" || kategori == null ? kategori : "0");
            button += "<div class=\"dropdown\">\n" 
                    + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
                    + "data-masa-pajak='"+entEsptpd.getEMasaPajak()+"' "
                    + "data-tahun-pajak='"+entEsptpd.getETahunPajak()+"' "
                    + "data-npwpd='"+entEsptpd.getENPWPD()+"' "
                    + "data-idbadan='"+entEsptpd.geteOid()+"' "
                    + "data-kategori='"+kategori+"' "
                    + "data-approot='/dTaxintegration'"
                    + "data-lampiran='1'"
                    + "role=\"presentation\">Print\n" 
                    + "</button>\n" ;
            button += "<button type='button' class='btn btn-warning btneditpelaporan' value='" + entEsptpd.geteOid()+ "' style=\"right:10px\" ><i class='fa fa-pencil'></i> Edit</button>";
//                    + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n"
//                    + "<li class='editLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-pencil\"></i> Edit</a></li>\n" 
//                        
//                    + "<li class='uploadDocument' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-upload\"></i> Upload Document</a></li>\n" 
//                    + "<li class=\"divider\"></li>\n" 
                    
//                    + "<li class='printLaporan' data-masa-pajak='"+viewBelumBayar.getMASA_PAJAK()+"'"
//                    + "data-tahun-pajak='"+viewBelumBayar.getTAHUN_PAJAK()+"' "
//                    + "data-npwpd='"+viewBelumBayar.getNPWPD()+"' "
//                    + "data-idbadan='"+viewBelumBayar.getKODE_ID_ESPTPD()+"' "
//                    + "data-kategori='"+kategori+"' "
//                    + "data-approot='/dTaxintegration'"
//                    + "data-lampiran='1'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 1</a></li>\n" ;
            //}
            
            
//            if(AppSetting.LAMPIRAN_PRINT==AppSetting.DISPENDA_GIANYAR){
//                button=button
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='2'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 2</a></li>\n" 
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='3'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 3</a></li>\n" 
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='4'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 4</a></li>\n" 
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='5'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 5</a></li>\n" 
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='6'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 6</a></li>\n" 
//                    + "<li class='printLaporan' data-masa-pajak='"+compareEsptpd.getCompareEMasaPajak()+"'"
//                    + "data-tahun-pajak='"+compareEsptpd.getCompareETahunPajak()+"' "
//                    + "data-npwpd='"+compareEsptpd.getCompareENpwpd()+"' "
//                    + "data-approot='"+approot+"'"
//                    + "data-lampiran='7'"
//                    + "role=\"presentation\"><a role=\"menuitem\" tabindex=\"-1\" style='cursor:pointer'>"
//                    + "<i class=\"icon icon-print\"></i> Cetak Lampiran 7</a></li>\n" 
//                    + "</ul>\n" 
//                    + "</div>";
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
      
    //list table denda
    public JSONObject listViewDenda (HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewDenda.fieldNames[PstViewDenda.FLD_NPWPD]+"", 
                        ""+PstViewDenda.fieldNames[PstViewDenda.FLD_bulan]+"", 
                        ""+PstViewDenda.fieldNames[PstViewDenda.FLD_tahun]+"", 
                        ""+PstViewDenda.fieldNames[PstViewDenda.FLD_TAGIHAN_PAJAK]+"",
                        ""+PstViewDenda.fieldNames[PstViewDenda.FLD_DENDA]+"",
                        ""+PstViewDenda.fieldNames[PstViewDenda.FLD_HARUS_DIBAYAR]+""};
      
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
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewDenda = PstViewDenda.listJoin(0,0, whereClause, "");
        total =listViewDenda.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewDenda(total, request,user);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewDenda(int total, HttpServletRequest request,String user) throws JSONException{
        
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ViewDenda viewDenda = new ViewDenda();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat decimalFormat = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_bulan]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_tahun]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_TAGIHAN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" and(";
                whereClause +=" "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_bulan]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_tahun]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+PstViewDenda.fieldNames[PstViewDenda.FLD_TAGIHAN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewDenda.TBL_VIEW_SIMPATDA_BELUM_BAYAR+"."+colName+" "+dir+"";
        }
        
        Vector listViewDenda = PstViewDenda.listJoin(start, amount,whereClause,order);
        
        for (int i =0 ; i<=listViewDenda.size()-1;i++){
            viewDenda = (ViewDenda) listViewDenda.get(i);
            JSONArray ja = new JSONArray();
            //double bayar_denda = denda(Integer.valueOf(viewDenda.getBulan()), Integer.valueOf(viewDenda.getTahun()),viewDenda.getTagihan_pajak());
            double besar_denda = Math.round(denda_perbln(Integer.valueOf(viewDenda.getBulan()),  Integer.valueOf(viewDenda.getTahun())));
            
            ja.put(viewDenda.getNpwpd());
            ja.put(indoMonth[viewDenda.getBulan()-1]);
            ja.put(viewDenda.getTahun());
            ja.put("Rp. "+decimalFormat.format(viewDenda.getTagihan_pajak()));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+decimalFormat.format(viewDenda.getTagihan_denda())+" ("+Math.round(besar_denda)+"%)");
            ja.put("Rp. "+decimalFormat.format(viewDenda.getJumlah()));//keselu_denda(Integer.valueOf(viewDenda.getBulan()), Integer.valueOf(viewDenda.getTahun()), Integer.valueOf(viewDenda.getTagihan_pajak()))));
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
    public JSONObject listViewPiutang (HttpServletRequest request, HttpServletResponse response,String user,String date_fd){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+"", 
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+"", 
                        "Jenis Usaha", 
                        "Potensi", 
                        "Realisai",
                        "Piutang"};
      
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
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewPembayaran = PstViewPembayaran.listJoinPiutang(0,0, whereClause, "");
        total =listViewPembayaran.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewPiutang(total, request,user,date_fd);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewPiutang(int total, HttpServletRequest request,String user,String date_fd) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Piutang piutang = new Piutang();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JENISA_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                 whereClause +="and (`view_e_sptpd`."+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JENISA_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listViewPiutang = PstViewPembayaran.listJoinPiutang(start, amount,whereClause,order);
        
        for (int i =0 ; i<=listViewPiutang.size()-1;i++){
            piutang = (Piutang) listViewPiutang.get(i);
            JSONArray ja = new JSONArray();
           
            ja.put(piutang.getNpwpd());
            ja.put(piutang.getNamausaha());
            
            //get jenis usaha
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+piutang.getJenisusaha()+"", "");
            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
            
            //get denda
            double blm_bayar = 0;
            Vector listViewDenda = PstViewDenda.listJoin(0, 0,"id_badan ="+piutang.getId_nama_badan()+" AND waktu <= '"+date_fd+"'","");
            for (int d =0 ; d<=listViewDenda.size()-1;d++){
                ViewDenda entViewDenda = (ViewDenda)listViewDenda.get(d);
                blm_bayar = blm_bayar + entViewDenda.getJumlah();
            }
            
            //get sudah bayar
            double sdh_bayar = 0;
            Vector listViewSudahBayar = PstViewSudahBayar.getsudahbayar(0, 0, "`view_e_sptpd`.`ID_NAMA_BADAN` = "+piutang.getId_nama_badan()+" AND `TGL_TX` <='"+date_fd+"' ", order);
            for (int s =0 ; s<=listViewSudahBayar.size()-1;s++){
                ViewSudahBayar entViewSudahBayar = (ViewSudahBayar)listViewSudahBayar.get(s);
                sdh_bayar = sdh_bayar + entViewSudahBayar.getHARUS_DIBAYAR();
            }
            
            double potensi = blm_bayar + sdh_bayar;
            double realisasi = potensi - sdh_bayar;
            ja.put(subenisUsaha.getNama());
            ja.put("Rp."+rupiah.format(potensi));
            ja.put("Rp. "+rupiah.format(sdh_bayar));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+rupiah.format(realisasi));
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
    
    //table laporan piutang jsn usaha
    public JSONObject listViewPiutangJns (HttpServletRequest request, HttpServletResponse response,String user,String date_fd){
        JSONObject result = new JSONObject();
       
        String[] cols = {"Jenis Usaha", 
                        "Potensi", 
                        "Realisai",
                        "Piutang"};
      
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
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            //whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewPembayaran = PstSubjenisusaha.listPiutangjsnbadan(0,0, whereClause, "");
        total =listViewPembayaran.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewPiutangJns(total, request,user,date_fd);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewPiutangJns(int total, HttpServletRequest request,String user,String date_fd) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Subjenisusaha entSubjenisusaha = new Subjenisusaha();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD2]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_REKENING]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                 whereClause +=" AND ("+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD2]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_REKENING]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"";
        }
        
        Vector listViewPiutang = PstSubjenisusaha.listPiutangjsnbadan(start, amount,whereClause,order);
        
        for (int i =0 ; i<=listViewPiutang.size()-1;i++){
            entSubjenisusaha = (Subjenisusaha) listViewPiutang.get(i);
            JSONArray ja = new JSONArray();
            
            //get jenis usaha
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+entSubjenisusaha.getNomor()+"", "");
            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
            
            //get denda
            double blm_bayar = 0;
            Vector listViewDenda = PstViewDenda.listJoin(0, 0,"kode_jenis_usaha = "+entSubjenisusaha.getNomor()+" AND waktu <= '"+date_fd+"'","");
            for (int d =0 ; d<=listViewDenda.size()-1;d++){
                ViewDenda entViewDenda = (ViewDenda)listViewDenda.get(d);
                blm_bayar = blm_bayar + entViewDenda.getJumlah();
            }
            
            
            
            //get sudah bayar
            double sdh_bayar = 0;
            Vector listViewSudahBayar = PstViewSudahBayar.getsudahbayar(0, 0, "`view_e_sptpd`.`KODE_PAJAK`="+entSubjenisusaha.getNomor()+" AND `TGL_TX` <='"+date_fd+"' ", "");
            for (int s =0 ; s<=listViewSudahBayar.size()-1;s++){
                ViewSudahBayar entViewSudahBayar = (ViewSudahBayar)listViewSudahBayar.get(s);
                sdh_bayar = sdh_bayar + entViewSudahBayar.getHARUS_DIBAYAR();
            }
            
            double potensi = blm_bayar + sdh_bayar;
            double realisasi = potensi - sdh_bayar;
            ja.put(subenisUsaha.getNama());
            ja.put("Rp."+rupiah.format(potensi));
            ja.put("Rp. "+rupiah.format(sdh_bayar));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+rupiah.format(realisasi));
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
       
        String[] cols = {""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+"", 
                        ""+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+"", 
                        "Jenis Usaha", 
                        "Potensi", 
                        "Realisai",
                        "Piutang"};
      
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
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewPembayaran = PstViewPembayaran.listJoinPiutang(0,0, whereClause, "");
        total =listViewPembayaran.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewLaporanDenda(total, request,user,date_fd);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewLaporanDenda(int total, HttpServletRequest request,String user,String date_fd) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Piutang piutang = new Piutang();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JENISA_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                 whereClause +="and (`view_e_sptpd`."+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_SIMPAN_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+PstViewPembayaran.fieldNames[PstViewPembayaran.FLD_JENISA_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listViewPiutang = PstViewPembayaran.listJoinPiutang(start, amount,whereClause,order);
        
        for (int i =0 ; i<=listViewPiutang.size()-1;i++){
            piutang = (Piutang) listViewPiutang.get(i);
            JSONArray ja = new JSONArray();
           
            ja.put(piutang.getNpwpd());
            ja.put(piutang.getNamausaha());
            
            //get nama usaha
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+piutang.getJenisusaha()+"", "");
            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
            
            //get denda
            double blm_bayar = 0;
            Vector listViewDenda = PstViewDenda.listJoin(0, 0,"id_badan ="+piutang.getId_nama_badan()+" AND waktu <= '"+date_fd+"'","");
            for (int d =0 ; d<=listViewDenda.size()-1;d++){
                ViewDenda entViewDenda = (ViewDenda)listViewDenda.get(d);
                blm_bayar = blm_bayar + entViewDenda.getTagihan_denda();
            }
            
            //get sudah bayar
            double sdh_bayar = 0;
            Vector listViewSudahBayar = PstViewSudahBayar.getsudahbayar(0, 0, "`view_e_sptpd`.`ID_NAMA_BADAN` = "+piutang.getId_nama_badan()+" AND `TGL_TX` <='"+date_fd+"' ", "");
            for (int s =0 ; s<=listViewSudahBayar.size()-1;s++){
                ViewSudahBayar entViewSudahBayar = (ViewSudahBayar)listViewSudahBayar.get(s);
                sdh_bayar = sdh_bayar + entViewSudahBayar.getDENDA();
            }
            
            double potensi = blm_bayar + sdh_bayar;
            double realisasi = potensi - sdh_bayar;
            ja.put(subenisUsaha.getNama());
            ja.put("Rp. "+rupiah.format(potensi));
            ja.put("Rp. "+rupiah.format(sdh_bayar));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+rupiah.format(realisasi));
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
    public JSONObject listViewDendaJns (HttpServletRequest request, HttpServletResponse response,String user,String date_fd){
        JSONObject result = new JSONObject();
       
        String[] cols = {"Jenis Usaha", 
                        "Potensi", 
                        "Realisai",
                        "Piutang"};
      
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
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            //whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewPembayaran = PstSubjenisusaha.listPiutangjsnbadan(0,0, whereClause, "");
        total =listViewPembayaran.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewDendaJns(total, request,user,date_fd);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewDendaJns(int total, HttpServletRequest request,String user,String date_fd) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        Subjenisusaha entSubjenisusaha = new Subjenisusaha();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD2]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_REKENING]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                 whereClause +=" AND ("+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD2]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_REKENING]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"";
        }
        
        Vector listViewPiutang = PstSubjenisusaha.listPiutangjsnbadan(start, amount,whereClause,order);
        
        for (int i =0 ; i<=listViewPiutang.size()-1;i++){
            entSubjenisusaha = (Subjenisusaha) listViewPiutang.get(i);
            JSONArray ja = new JSONArray();
            
            //get jenis usaha
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+entSubjenisusaha.getNomor()+"", "");
            Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
            
            //get denda
            double blm_bayar = 0;
            Vector listViewDenda = PstViewDenda.listJoin(0, 0,"kode_jenis_usaha = "+entSubjenisusaha.getNomor()+" AND waktu <= '"+date_fd+"'","");
            for (int d =0 ; d<=listViewDenda.size()-1;d++){
                ViewDenda entViewDenda = (ViewDenda)listViewDenda.get(d);
                blm_bayar = blm_bayar + entViewDenda.getTagihan_denda();
            }
            
            //get sudah bayar
            double sdh_bayar = 0;
            Vector listViewSudahBayar = PstViewSudahBayar.getsudahbayar(0, 0, "`view_e_sptpd`.`KODE_PAJAK`="+entSubjenisusaha.getNomor()+" AND `TGL_TX` <='"+date_fd+"' ", "");
            for (int s =0 ; s<=listViewSudahBayar.size()-1;s++){
                ViewSudahBayar entViewSudahBayar = (ViewSudahBayar)listViewSudahBayar.get(s);
                sdh_bayar = sdh_bayar + entViewSudahBayar.getDENDA();
            }
            
            double potensi = blm_bayar + sdh_bayar;
            double realisasi = potensi - sdh_bayar;
            ja.put(subenisUsaha.getNama());
            ja.put("Rp."+rupiah.format(potensi));
            ja.put("Rp. "+rupiah.format(sdh_bayar));//decimalFormat.format(Integer.valueOf(viewDenda.getTagihan_pajak())));
            ja.put("Rp. "+rupiah.format(realisasi));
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
    
    //table history
    public JSONObject listViewHistory (HttpServletRequest request, HttpServletResponse response,String user,String userid){
        JSONObject result = new JSONObject();
       
        String[] cols = {""+PstHistory.fieldNames[PstHistory.FLD_LOG_LOGIN_NAME]+"", 
                        ""+PstHistory.fieldNames[PstHistory.FLD_LOG_USER_ACTION]+"", 
                        ""+PstHistory.fieldNames[PstHistory.FLD_LOG_DOCUMENT_ID]+"", 
                        ""+PstHistory.fieldNames[PstHistory.FLD_LOG_OPEN_URL]+"", 
                        ""+PstHistory.fieldNames[PstHistory.FLD_LOG_UPDATE_DATE]+"",
                        ""+PstHistory.fieldNames[PstHistory.FLD_LOG_DETAIL]+""};
      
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
        
        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
        }
      
        int total = -1;
        Vector listViewHistory = PstHistory.list(0, 0, whereClause, "");
        total =listViewHistory.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewHistory(total, request,user,userid);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewHistory(int total, HttpServletRequest request,String user,String userid) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        History history = new History();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" ("+PstHistory.fieldNames[PstHistory.FLD_LOG_LOGIN_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_USER_ACTION]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_DOCUMENT_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_UPDATE_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_UPDATE_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_DETAIL]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstHistory.fieldNames[PstHistory.FLD_LOG_LOGIN_NAME]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_USER_ACTION]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_DOCUMENT_ID]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_UPDATE_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_UPDATE_DATE]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstHistory.fieldNames[PstHistory.FLD_LOG_DETAIL]+" like '%"+this.searchTerm+"%'";
                 whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstViewPembayaran.TBL_VIEW_E_SPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listViewHistory = PstHistory.list(start, amount, whereClause, "");
        
        for (int i =0 ; i<=listViewHistory.size()-1;i++){
            history = (History) listViewHistory.get(i);
            JSONArray ja = new JSONArray();
            
            AppUser appUser = new AppUser();
            Vector namaadmin = PstAppUser.listPartObj(0, 0, "`USER_ID`="+userid+"", "");
            appUser = (AppUser) namaadmin.get(0);
                
            ja.put(appUser.getFullName());
            ja.put(history.getLOG_USER_ACTION());
            ja.put(history.getLOG_DOCUMENT_ID());
            ja.put(history.getLOG_OPEN_URL());
            ja.put(history.getLOG_UPDATE_DATE());
            ja.put(history.getLOG_DETAIL());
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
    //table allpembayaran
    public JSONObject listAllpembayaran(HttpServletRequest request, HttpServletResponse response,String user){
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
       
        String[] cols = {"No", 
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_IDBANK]+"", 
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+"", 
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NAMA]+"", 
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"",
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_BULAN]+"",
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAHUN]+"",
                        ""+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+"",
                        "Status"};
      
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
        if (this.searchTerm == null){
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " IPPB."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI] +" BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "; 
            }  
        }else{
            whereClause +=" ( IPPB."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_IDBANK]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or IPPB."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or IPPB."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or IPPB."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or IPPB."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_BULAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or IPPB."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAHUN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or IPPB."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TAGIHAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or IPPB."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSBAYAR]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
            
            if(!tglawal.equals("0") && !tglakhir.equals("0") && typeSearch.equals("1")){
                whereClause += " And IPPB."+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI] +" BETWEEN '"+tglawal+"' AND '"+tglakhir+"' "; 
            } 
        }
        
        String WeCategory = " "+whereClause;
        if(jenisPajak != ""){
           WeCategory +=" And VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+jenisPajak;
        }if(jenisDokumen != ""){
            WeCategory +=" And VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+jenisDokumen;
        }if(abtJenis != "") {
           WeCategory += " And VNB."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }if(statusRek != "" && statusRek.equals("3") && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)) {
           WeCategory += " AND RSM."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"="+statusRek+"";
        }else if(statusRek != "" && jenisPajak.equals(""+AppSetting.TYPE_REPORT_REKLAME)){
            WeCategory += " And RSM."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"="+statusRek+"";
             WeCategory += " AND RSM."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=3";
        }if(jenisUsaha != ""){
            WeCategory += " And VNB."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+jenisUsaha;
        }if(blnBulan != "" && blnTahun != "" && typeSearch.equals("2")){
            WeCategory += " And (VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"='"+blnBulan+"'";
            WeCategory += " And VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"='"+blnTahun+"')";
        }if(tahun != "" && typeSearch.equals("3")){
            WeCategory += " And VESD."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"="+tahun;
        }
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
      
        int total = -1;
        total = PstPaymentPhrforOpenPhr.countJoinNamaBadan(0, 0, WeCategory, "",wrJthTempo);
        
        try {
            result = getAllpembayaran(total, request,user,WeCategory);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getAllpembayaran(int total, HttpServletRequest request,String user,String whereClause) throws JSONException{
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
        
        if (this.colOrder>=0){
            order += "IPPB."+colName+" "+dir+"";
        }
        String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
        Vector listPembayaranall = PstPaymentPhrforOpenPhr.listJoinNamaBadan(start, amount, whereClause, "",wrJthTempo);
        
        int no = start;
        for (int i =0 ; i<=listPembayaranall.size()-1;i++){
            no ++;
            HashMap<String,String> data = (HashMap) listPembayaranall.get(i);
            
            JSONArray ja = new JSONArray();
            
            String statusRek = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRek = " ( Turun ) ";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRek = " ( "+data.get("JNSPERMOHONANREK")+" ) ";
            }
            
            ja.put(no);
            ja.put(data.get("KODEESPTPD")+" "+statusRek);
            ja.put(data.get("NPWPD"));
            ja.put(data.get("NAMABADAN"));
            
            ja.put(data.get("TGLTRANSAKSI"));
            ja.put(indoMonth[Integer.parseInt(String.valueOf(data.get("MASAPAJAK")))]);
            ja.put(data.get("TAHUNPAJAK"));
            ja.put("Rp."+rupiah.format(Double.valueOf(data.get("JMLHBAYAR"))));
            if(Integer.valueOf(data.get("STSREVERSAL")) == 1){
                ja.put("Sudah Bayar");
            }else{
                ja.put("Riversal");
            }
            String button = "";
            String npwpds = (String.valueOf(data.get("NPWPD")) == null ? "" : data.get("NPWPD"));
            if(data.get("IDBANK").equals("")){
                 button += "-";
            }else{
                 button += "<div class=\"dropdown\">\n" 
                + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
                + "data-masa-pajak='"+data.get("MASAPAJAK")+"' "
                + "data-tahun-pajak='"+data.get("TAHUNPAJAK")+"' "
                + "data-npwpd='"+npwpds+"' "
                + "data-idbadan='"+data.get("KODEESPTPD")+"' "
                + "data-kategori='"+AppSetting.PRINT_SSPD+"' "
                + "data-approot='/dTaxintegration'"
                + "data-lampiran='1'"
                + "role=\"presentation\">Print\n" 
                + "</button>\n" ;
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
    
    //table all tagihan tglawal 
    public JSONObject listAlltagihan(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String tglawal = FRMQueryString.requestString(request,"tglawal");
        String tglakhir = FRMQueryString.requestString(request,"tglakhir");
        String type_pajak = FRMQueryString.requestString(request,"type_pajak");
        String kategori = FRMQueryString.requestString(request,"kategori");
        String abtJenis = FRMQueryString.requestString(request,"abtJenis");
        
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
        
       String whereClause ="";
       String WeCategory = "";
       if(Integer.valueOf(type_pajak) != 0){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+type_pajak;
       }
       if(Integer.valueOf(kategori) != 404){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+kategori;
       }
        if (Integer.valueOf(abtJenis) != 404) {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
       if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                if(tglawal.equals("0") || tglakhir.equals("0")){
                     whereClause +="";
                }else{
                    whereClause += " view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
                }             
            }else{
                whereClause +=" ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                 whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
                if(tglawal.equals("0") || tglakhir.equals("0")){
                     whereClause +="";
                }else{
                    whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
                } 
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                 whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
//        if(user.equals("0")){
//            whereClause = "";
//        }else{
//            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
//        }
      
        int total = -1;
        Vector listAlltagihan = PstESPTPD.listJoinNamaBadan(0, 0, whereClause+" "+WeCategory, "","");
        total =listAlltagihan.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getAlltagihan(total, request,user,tglawal,tglakhir,type_pajak,kategori,abtJenis);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getAlltagihan(int total, HttpServletRequest request,String user,String tglawal,String tglakhir,String type_pajak,String kategori,String abtJenis) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ESPTPD entEsptpd = new ESPTPD();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        String WeCategory = "";
        if(Integer.valueOf(type_pajak) != 0){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+type_pajak;
        }
        if(Integer.valueOf(kategori) != 404){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+kategori;
        }
        if (Integer.valueOf(abtJenis) != 404) {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
             if (this.searchTerm == null){
                 if(tglawal.equals("0") || tglakhir.equals("0")){
                     whereClause +="";
                }else{
                    whereClause += " view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
                }                
            }else{
                whereClause +=" ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                 whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
                //jika belum di on change
                if(tglawal.equals("0") || tglakhir.equals("0")){
                     whereClause +="";
                }else{
                    whereClause += " and view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
                }   
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                 whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstESPTPD.TBL_ESPTPD+"."+colName+" "+dir+"";
        }
       
        double jumlahPajak = 0;
        double jumlahDenda = 0;
        double JumlahBayar = 0;
        double JumlahSdhBayar = 0;
        Vector listAlltagihan = PstESPTPD.listJoinNamaBadan(start, amount, whereClause+" "+WeCategory, order,"");
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            entEsptpd = (ESPTPD) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
                
            ja.put(entEsptpd.getENPWPD());
            ja.put(entEsptpd.geteOid());
            Vector getTanggalBayar = PstPaymentPhrforOpenPhr.list(0, 0, PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+entEsptpd.geteOid()+"", "");
            if (getTanggalBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)getTanggalBayar.get(0);
                ja.put(entPaymentPhrforOpenPhr.getTglTransaksi());
            }else{
                ja.put("-");
            }
            
            //get nama badan
            Vector listNamaBadan = PstNamaBadan.list(0,0, "`NPWPD` = '"+entEsptpd.getENPWPD()+"' AND "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+" = "+entEsptpd.getIdNamaBadan()+"", "");
            if(listNamaBadan.size() > 0 ){
                NamaBadan namabadan = (NamaBadan)listNamaBadan.get(0);
                ja.put(namabadan.getNbNamaBadan());
            }else{
                ja.put("Data Tidak Relevan");
            }
            //get jenis usaha
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+entEsptpd.getEKodePajak()+"", "");
            if(listsubjeniss.size() > 0 ){
                Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
                ja.put(subenisUsaha.getNama());
            }else{
                ja.put("Data Tidak Relevan");
            }
            
            ja.put(indoMonth[Integer.parseInt(entEsptpd.getEMasaPajak())-1]);
            ja.put(entEsptpd.getETahunPajak());
            ja.put("Rp."+rupiah.format(entEsptpd.getEJumlahPajak()+entEsptpd.getEServiceTax()));
            jumlahPajak = jumlahPajak + (entEsptpd.getEJumlahPajak()+entEsptpd.getEServiceTax());
            ja.put("Rp."+rupiah.format(entEsptpd.getEDenda()));
            jumlahDenda = jumlahDenda + entEsptpd.getEDenda();
            ja.put("Rp."+rupiah.format(entEsptpd.getEHarusBayar()));
            JumlahBayar = JumlahBayar + entEsptpd.getEHarusBayar();
            
            //get total bayar and Status
            //button print reklame & penerangan jalan
            //String button = "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\">Print</button>";
            //get buttion print
            String button = "";
            Vector GetButton = PstMapping_pajak.list(0, 0, PstMapping_pajak.fieldNames[PstMapping_pajak.FLD_PAJAK_ID]+"="+entEsptpd.getTypePajak(), "");
            kategori = (kategori == "" || kategori == null ? kategori : "0");
            
            Vector listDataSdhBayar = PstPaymentPhrforOpenPhr.list(0, 0, PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+entEsptpd.geteOid()+"", "");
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
                        + "data-masa-pajak='"+entEsptpd.getEMasaPajak()+"' "
                        + "data-tahun-pajak='"+entEsptpd.getETahunPajak()+"' "
                        + "data-npwpd='"+entEsptpd.getENPWPD()+"' "
                        + "data-idbadan='"+entEsptpd.geteOid()+"' "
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
                button += "<div class=\"dropdown\">\n" 
                    + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
                    + "data-masa-pajak='"+entEsptpd.getEMasaPajak()+"' "
                    + "data-tahun-pajak='"+entEsptpd.getETahunPajak()+"' "
                    + "data-npwpd='"+entEsptpd.getENPWPD()+"' "
                    + "data-idbadan='"+entEsptpd.geteOid()+"' "
                    + "data-kategori='"+kategori+"' "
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
    
    
    //table all ketetapan 
    public JSONObject listAllKetetapan(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String tglawal = FRMQueryString.requestString(request,"tglawal");
        String tglakhir = FRMQueryString.requestString(request,"tglakhir");
        String type_pajak = FRMQueryString.requestString(request,"type_pajak");
        String kategori = FRMQueryString.requestString(request,"kategori");
        String abtJenis = FRMQueryString.requestString(request,"abtJenis");
        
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
        
       String whereClause ="";
       String WeCategory = "";
       if(Integer.valueOf(type_pajak) != 0){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+type_pajak;
       }
       if(Integer.valueOf(kategori) != 404){
           WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+kategori;
       }
        if (Integer.valueOf(abtJenis) != 404) {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
       if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                if(tglawal.equals("0") || tglakhir.equals("0")){
                     whereClause +="";
                }else{
                    whereClause += " view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
                }             
            }else{
                whereClause +=" ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                 whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
                if(tglawal.equals("0") || tglakhir.equals("0")){
                     whereClause +="";
                }else{
                    whereClause += " And view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
                } 
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                 whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
//        if(user.equals("0")){
//            whereClause = "";
//        }else{
//            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
//        }
      
        int total = -1;
         Vector listAlltagihan = PstESPTPD.listJoinNamaBadan(0, 0, whereClause+""+WeCategory, "","");
        total =listAlltagihan.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
             result = getListKetetapan(total, request,user,tglawal,tglakhir,type_pajak,kategori,abtJenis);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getListKetetapan(int total, HttpServletRequest request,String user,String tglawal,String tglakhir,String type_pajak,String kategori,String abtJenis) throws JSONException{
        int totalAfterFilter = total;
                    JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        ESPTPD entEsptpd = new ESPTPD();
        String order ="";
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

        String whereClause = "";
        String WeCategory = "";
        if(Integer.valueOf(type_pajak) != 0){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"="+type_pajak;
        }
        if(Integer.valueOf(kategori) != 404){
            WeCategory +=" And "+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+kategori;
        }
        if (Integer.valueOf(abtJenis) != 404) {
           WeCategory += " And "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ABT_JENIS_ID]+"="+abtJenis;
        }
        if(user.equals("0")){
            whereClause = "";
        }else{
            
        }
        
        if(user.equals("0")){
            whereClause = "";
             if (this.searchTerm == null){
                 if(tglawal.equals("0") || tglakhir.equals("0")){
                     whereClause +="";
                }else{
                    whereClause += " view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
                }                
            }else{
                whereClause +=" ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                 whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
                //jika belum di on change
                if(tglawal.equals("0") || tglakhir.equals("0")){
                     whereClause +="";
                }else{
                    whereClause += " and view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+" 23:59:59' "; 
                }   
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += "";                  
            }else{
                whereClause +=" AND ("+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                 whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_JUMLAH_PAJAK]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstESPTPD.TBL_ESPTPD+"."+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
            }
        }
        
        if (this.colOrder>=0){
            order += ""+PstESPTPD.TBL_ESPTPD+"."+colName+" "+dir+"";
        }
        
        Vector listAlltagihan = PstESPTPD.listJoinNamaBadan(start, amount, whereClause+" "+WeCategory, "","");
        
        for (int i =0 ; i<=listAlltagihan.size()-1;i++){
            entEsptpd = (ESPTPD) listAlltagihan.get(i);
            JSONArray ja = new JSONArray();
                
            ja.put(entEsptpd.getENPWPD());
            ja.put(entEsptpd.geteOid());
            Vector listDataSdhBayar = PstPaymentPhrforOpenPhr.list(0, 0, PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+entEsptpd.geteOid()+" AND "+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_STATUSREVERSAL]+" != 1", "");
            if (listDataSdhBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)listDataSdhBayar.get(0);
                ja.put(entPaymentPhrforOpenPhr.getTglTransaksi());
            }else{
                ja.put("-");
            }
            
            
            //get nama badan
            Vector listNamaBadan = PstNamaBadan.list(0,0, "`NPWPD` = '"+entEsptpd.getENPWPD()+"' AND "+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+" = "+entEsptpd.getIdNamaBadan()+"", "");
            if(listNamaBadan.size() > 0 ){
                NamaBadan namabadan = (NamaBadan)listNamaBadan.get(0);
                ja.put(namabadan.getNbNamaBadan());
            }else{
                ja.put("Data Tidak Relevan");
            }
            //get jenis usaha
            Vector listsubjeniss = PstSubjenisusaha.list(0, 0,PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+entEsptpd.getEKodePajak()+"", "");
            if(listsubjeniss.size() > 0 ){
                Subjenisusaha subenisUsaha = (Subjenisusaha)listsubjeniss.get(0);
                ja.put(subenisUsaha.getNama());
            }else{
                ja.put("Data Tidak Relevan");
            }
            
            ja.put(indoMonth[Integer.parseInt(entEsptpd.getEMasaPajak())-1]);
            ja.put(entEsptpd.getETahunPajak());
            ja.put("Rp."+rupiah.format(entEsptpd.getEJumlahPajak()));
            ja.put("Rp."+rupiah.format(entEsptpd.getEDenda()));
            ja.put("Rp."+rupiah.format(entEsptpd.getEHarusBayar()));
            
            //get total bayar 
            String btnSSPD = "";
            
            if (listDataSdhBayar.size() > 0) {
                PaymentPhrforOpenPhr entPaymentPhrforOpenPhr = (PaymentPhrforOpenPhr)listDataSdhBayar.get(0);
                ja.put("Rp."+rupiah.format(entPaymentPhrforOpenPhr.getTagihan()));
                if(entPaymentPhrforOpenPhr.getStatusReversal()==0){
                    if(entEsptpd.getENoSSPD().equals("")){
                        btnSSPD +=  "" +
                         "        <li class=\"\" "
                                + ">\n" +
                        "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                        "                <i class=\"icon icon-prin\"></i>SSPD Belum Terbuat</a>" +
                        "        </li>\n" ;
                    }else{
                        btnSSPD +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masapajak='"+entEsptpd.getEMasaPajak()+"'"
                                + "data-tahun-pajak='"+entEsptpd.getETahunPajak()+"'"
                                + "data-npwpd='"+entEsptpd.getENPWPD()+"'"
                                + "data-idbadan='"+entEsptpd.geteOid()+"' "
                                + "data-kategori='"+AppSetting.PRINT_SSPD+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+entEsptpd.getENoSPTPD()+"'></i> Cetak SSPD</a>\n" +
                        "        </li>\n" ;
                    }
                }else if (entPaymentPhrforOpenPhr.getStatusReversal()==1){
                    //ja.put("Riversal");
                }
            }else{
                ja.put("0");
                //ja.put("Belum Bayar");
            }
            
            //button print reklame & penerangan jalan
            //String button = "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\">Print</button>";
            //get buttion print
            kategori = (kategori == "" || kategori == null ? kategori : "0");
//            button += "<div class=\"dropdown\">\n" 
//                    + "<button class=\"btn btn-success dropdown-toggle printLaporan\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\""
//                    + "data-masa-pajak='"+entEsptpd.getEMasaPajak()+"' "
//                    + "data-tahun-pajak='"+entEsptpd.getETahunPajak()+"' "
//                    + "data-npwpd='"+entEsptpd.getENPWPD()+"' "
//                    + "data-idbadan='"+entEsptpd.geteOid()+"' "
//                    + "data-kategori='"+kategori+"' "
//                    + "data-approot='/dTaxintegration'"
//                    + "data-lampiran='1'"
//                    + "role=\"presentation\">Print\n" 
//                    + "</button>\n" ;
           // button += "<button type='button' class='btn btn-warning btneditpelaporan' value='" + entEsptpd.geteOid()+ "' style=\"right:10px\" ><i class='fa fa-pencil'></i> Edit</button>";
           String button = "";
            if(entEsptpd.getTypePajak() == 1 && entEsptpd.getTypeLaporan() ==  1 && entEsptpd.getTanggal_terima() == null){
                button += "<button style=\"margin-left: 0px;margin-top:5px\" type=\"button\" value='"+entEsptpd.geteOid()+"' class=\"btn btn-success pull-left btnAddtglTerima\" id=\"btnAddtglTerima\">Atur</button>";
            }
            button += "<div class=\"dropdown\" style=\"float: left\">\n" +
            "<button class=\"btn btn-success dropdown-toggle\" type=\"button\" id=\"menu1\" data-toggle=\"dropdown\" data-masa-pajak=\"\" data-tahun-pajak=\"\" data-npwpd=\"\" data-idbadan=\"\" data-kategori=\"404\" data-approot=\"/dTaxintegration\" data-lampiran=\"1\" role=\"presentation\">Print\n" +
            "</button>\n"
            + "<ul class=\"dropdown-menu \" role=\"menu\" aria-labelledby=\"menu1\" style=\"position: absolute;top:-10%;margin-left:-200%\">\n";  
                Vector getKetetapan = PstViewJenisKetetapan.listKetetapan(0, 0, PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"="+entEsptpd.getTypeLaporan(), "");
                if (getKetetapan.size()>0) {
                    for (int k = 0; k <=getKetetapan.size()-1; k++) {
                        ViewJenisKetetapan enJenisKetetapan = (ViewJenisKetetapan) getKetetapan.get(k);
                        button +=  "" +
                         "        <li class=\"printLaporan\" "
                                + "data-masapajak='"+entEsptpd.getEMasaPajak()+"'"
                                + "data-tahun-pajak='"+entEsptpd.getETahunPajak()+"'"
                                + "data-npwpd='"+entEsptpd.getENPWPD()+"'"
                                + "data-idbadan='"+entEsptpd.geteOid()+"' "
                                + "data-kategori='"+kategori+"' "
                                + "data-approot='/dTaxintegration'"
                                + "data-lampiran='1'"
                                + ">\n" +
                        "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                        "                <i class=\"icon icon-print printLaporan\"data-oid='"+entEsptpd.getENoSPTPD()+"'></i> Cetak "+enJenisKetetapan.getKetetapan()+"</a>\n" +
                        "        </li>\n" +btnSSPD;
                    }
                }else{
                    button +=  "" +
                    "        <li>"+
                    "            <a role=\"menuitem\" tabindex=\"-1\" style=\"cursor:pointer\">\n" +
                    "                <i class=\"icon icon-print\"></i>Id Ketetapan Tidak Sesuai</a>\n" +
                    "        </li>\n" ;
                }
            button += "</ul></div>" ;
            

            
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
    
    //table piutang Bunga 
    public JSONObject listPiutangBunga(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String SearchData = FRMQueryString.requestString(request,"SearchData");
        String userStatus = FRMQueryString.requestString(request,"userStatus");
        
        String[] cols = {""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"", 
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+"",
                        "PsptpdHot",
                        "PsptpdRes",
                        "RampungHot",
                        "RampungRes",
                        "OffiHot",
                        "OffiRes",
                        "DendaHot",
                        "DendaRes",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+""};
      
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
                amount = 0;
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
        
       String whereClause ="";
       if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += " `view_nama_badan`.`PARENT_ID` <> 0";                  
            }else{
                whereClause +=" ("+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
                whereClause += "  AND `view_nama_badan`.`PARENT_ID` <> 0";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += " `view_nama_badan`.`PARENT_ID` <> 0";                  
            }else{
                 whereClause +=" AND ("+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
                whereClause += "  AND `view_nama_badan`.`PARENT_ID` <> 0";
            }
        }
       whereClause += " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+" = "+AppSetting.TYPE_REPORT_PHR+" ";

        String WrPotensi = "";
        String WrRealisai = "";
          if(!SearchData.equals("0")){
            WrPotensi = " AND YEAR(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`) <= "+SearchData+" ";
            WrRealisai = " AND YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) <= "+SearchData+" ";
        }
        if(!userStatus.equals("2")){
          whereClause = " `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_STATUS_USAHA]+"` = "+userStatus+" ";
        }
       //whereClause += " `view_nama_badan`.`PARENT_ID` <> 0";
        whereClause += " GROUP BY `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`";
      
        int total = -1;
       // Vector listPiutangBunga = 0PstNamaBadan.list(0, 0, whereClause, "");
        Vector listss = PstNamaBadan.piutangBunga(0, 0, whereClause, "",WrPotensi,WrRealisai);
        total = listss.size();//listPiutangBunga.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getPiutangBunga(total, request,user);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getPiutangBunga(int total, HttpServletRequest request,String user) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        NamaBadan entNamaBadan = new NamaBadan();
        CountBunga entCountBunga = new CountBunga();
        String order ="";
        
        String SearchData = FRMQueryString.requestString(request,"SearchData");
        String userStatus = FRMQueryString.requestString(request,"userStatus");
        String WrPotensi = "";
        String WrRealisai = "";
          if(!SearchData.equals("0")){
            WrPotensi = " AND YEAR(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`) <= "+SearchData+" ";
            WrRealisai = " AND YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) <= "+SearchData+" ";
        }
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

         String whereClause ="";
       if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += " `view_nama_badan`.`PARENT_ID` <> 0";                  
            }else{
                whereClause +=" ("+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
                whereClause += "  AND `view_nama_badan`.`PARENT_ID` <> 0";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += " `view_nama_badan`.`PARENT_ID` <> 0";                  
            }else{
                 whereClause +=" AND ("+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
                whereClause += "  AND `view_nama_badan`.`PARENT_ID` <> 0";
            }
        }
       whereClause += " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+" = "+AppSetting.TYPE_REPORT_PHR+" ";
       //whereClause += " `view_nama_badan`.`PARENT_ID` <> 0";
       if(!userStatus.equals("2")){
          whereClause = " `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_STATUS_USAHA]+"` = "+userStatus+" ";
        }
        whereClause += " GROUP BY `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`";
        if (this.colOrder<=5){
            order += ""+PstNamaBadan.TBL_NAMABADAN+"."+colName+" "+dir+"";
        }else{
            order += ""+colName+" "+dir+"";
        }
        
        //Vector lisBungaPiutang = PstNamaBadan.list(0, 0, whereClause, order);
        Vector listss = PstNamaBadan.piutangBunga(0, 0, whereClause, order,WrPotensi,WrRealisai);
        //getjumlah
        double sptpdHot = 0;
        double sptpdres = 0;
        
        double rampungHot = 0;
        double rampungres = 0;
        
        double offiHot = 0;
        double offies = 0;
        
        double dendaHot = 0;
        double dendares = 0;
        
        double totalHot = 0;
        double totalres = 0;
        
        double totalHotWp = 0;
        double totalResWp = 0;
        int numeric = 0;
        for (int i =0 ; i<=listss.size()-1;i++){
            Vector tmp = (Vector) listss.get(i);
            entNamaBadan = (NamaBadan) tmp.get(0);
            entCountBunga = (CountBunga) tmp.get(1);
            JSONArray ja = new JSONArray();
            
            numeric++;
            ja.put(numeric);
            ja.put("<span style='font-size:10px;'>"+entNamaBadan.getNbNamaBadan()+"</span>");
            ja.put(entNamaBadan.getNbNPWPD());
            ja.put("<span style='font-size:10px;'>"+entNamaBadan.getNbAlamatUsaha()+"</span>");
            //jenis usaha
            ja.put("<span style='font-size:10px;'>"+getJenisUSaha(4, entNamaBadan)+"</span>");
            ja.put("<span style='font-size:10px;'>"+getJenisUSaha(5, entNamaBadan)+"</span>");
            //end jenis usaha
            //jumlah bunga sptpd
            double DsptpdHotel = entCountBunga.getPiutangPsptpdHot();//getJumlahBunga(10, 4, entNamaBadan,wrDate);
            sptpdHot = sptpdHot + DsptpdHotel;
            ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DsptpdHotel)+"</span>");
            double DsptpdRes = entCountBunga.getPiutangPsptpdRes();//getJumlahBunga(10, 5, entNamaBadan,wrDate);
            sptpdres = sptpdres + DsptpdRes;
            ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DsptpdRes)+"</span>");
            //end jumlah bunga sptpd
            
            //jumlah bunga rampung
            double DrampungHot = entCountBunga.getPiutangRampungHot();//getJumlahBunga(12, 4, entNamaBadan,wrDate);
            rampungHot = rampungHot + DrampungHot;
            ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DrampungHot)+"</span>");
            double DrampungRes = entCountBunga.getPiutangRampungRes();//getJumlahBunga(12, 5, entNamaBadan,wrDate);
            rampungres = rampungres + DrampungRes;
            ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DrampungRes)+"</span>");
            //End jumlah bunga rampung
            
            //get jumlah official
            double DoffiHot = entCountBunga.getPiutangOffiHot();//getJumlahBunga(11, 4, entNamaBadan,wrDate);
            offiHot = offiHot + DoffiHot;
            ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DoffiHot)+"</span>");
            double DoffiRes = entCountBunga.getPiutangOffiRes();//getJumlahBunga(11, 5, entNamaBadan,wrDate);
            offies = offies + DoffiRes;
            ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DoffiRes)+"</span>");
            //end get jumlah official
            
            //get denda bunga
            double DdendaHot = entCountBunga.getPiutangDendaHot();//getJumlahBunga(13, 4, entNamaBadan,wrDate);
            dendaHot = dendaHot + DdendaHot;
            ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DdendaHot)+"</span>");
            double DdendaRes = entCountBunga.getPiutangDendaRes();//getJumlahBunga(13, 5, entNamaBadan,wrDate);
            dendares = dendares + DdendaRes;
            ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DdendaRes)+"</span>");
            //end get denda bunga
            
            //get total per wp
            totalHotWp = DsptpdHotel + DrampungHot + DoffiHot + DdendaHot;
            totalHot = totalHot + totalHotWp;
            ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(totalHotWp)+"</span>");
            totalResWp = DsptpdRes + DrampungRes + DoffiRes + DdendaRes;
            totalres = totalres + totalResWp;
            ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(totalResWp)+"</span>");
            //ens get total per wp
            array.put(ja);
        }
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("sptpdHot", "<span style='font-size:10px;'>Rp."+rupiah.format(sptpdHot)+"</span>");
            result.put("sptpdRes", "<span style='font-size:10px;'>Rp."+rupiah.format(sptpdres)+"</span>");
            result.put("rampungHot", "<span style='font-size:10px;'>Rp."+rupiah.format(rampungHot)+"</span>");
            result.put("rampungRes", "<span style='font-size:10px;'>Rp."+rupiah.format(rampungres)+"</span>");
            result.put("officeHot", "<span style='font-size:10px;'>Rp."+rupiah.format(offiHot)+"</span>");
            result.put("officeRes", "<span style='font-size:10px;'>Rp."+rupiah.format(offies)+"</span>");
            result.put("DendaHot", "<span style='font-size:10px;'>Rp."+rupiah.format(dendaHot)+"</span>");
            result.put("DendaRes", "<span style='font-size:10px;'>Rp."+rupiah.format(dendares)+"</span>");
            result.put("totalHotWp", "<span style='font-size:10px;'>Rp."+rupiah.format(totalHot)+"</span>");
            result.put("totoalreswp", "<span style='font-size:10px;'>Rp."+rupiah.format(totalres)+"</span>");
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //10-12-2019 2017132
    //table piutang Bunga 
    public JSONObject listPiutangPokok(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String tglawal = FRMQueryString.requestString(request,"tglawal");
        String tglakhir = FRMQueryString.requestString(request,"tglakhir");
        String type_pajak = FRMQueryString.requestString(request,"type_pajak");
        String kategori = FRMQueryString.requestString(request,"kategori");
        String abtJenis = FRMQueryString.requestString(request,"abtJenis");
        String userStatus = FRMQueryString.requestString(request,"userStatus");
        String SearchData = FRMQueryString.requestString(request,"SearchData");
        
        String[] cols = {""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"", 
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+"",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+"",
                        "PsptpdHot",
                        "PsptpdRes",
                        "RampungHot",
                        "RampungRes",
                        "OffiHot",
                        "OffiRes",
                        ""+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+""};
      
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
                amount = 0;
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
        
       String whereClause ="";
       if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += " `view_nama_badan`.`PARENT_ID` <> 0";                  
            }else{
                whereClause +=" ("+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
                whereClause += "  AND `view_nama_badan`.`PARENT_ID` <> 0";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += " `view_nama_badan`.`PARENT_ID` <> 0";                  
            }else{
                 whereClause +=" AND ("+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
                whereClause += "  AND `view_nama_badan`.`PARENT_ID` <> 0";
            }
        }
       //whereClause += " `view_nama_badan`.`PARENT_ID` <> 0";
       
       whereClause += " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+" = "+AppSetting.TYPE_REPORT_PHR+" ";
       String WrPotensi = "";
        String WrRealisai = "";
        if(!SearchData.equals("0")){
            WrPotensi = " AND YEAR(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`) <= "+SearchData+" ";
            WrRealisai = " AND YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) <= "+SearchData+" ";
        }
        if(!userStatus.equals("2")){
          whereClause = " `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_STATUS_USAHA]+"` = "+userStatus+" ";
        }
        whereClause += " GROUP BY `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`";
        int total = -1;
       // Vector listPiutangBunga = 0PstNamaBadan.list(0, 0, whereClause, "");
        Vector listss = PstNamaBadan.piutangPokok(0, 0, whereClause, "",WrPotensi,WrRealisai);
        total = listss.size();//listPiutangBunga.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getPiutangPokok(total, request,user);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getPiutangPokok(int total, HttpServletRequest request,String user) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        String approot = request.getParameter("approot");
        NamaBadan entNamaBadan = new NamaBadan();
        CountBunga entCountBunga = new CountBunga();
        String order ="";
        
        String wrDate = "";
        String SearchData = FRMQueryString.requestString(request,"SearchData");
        String userStatus = FRMQueryString.requestString(request,"userStatus");
        String WrPotensi = "";
        String WrRealisai = "";
         if(!SearchData.equals("0")){
            WrPotensi = " AND YEAR(`"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_INPUT]+"`) <= "+SearchData+" ";
            WrRealisai = " AND YEAR(`"+PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR+"`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) <= "+SearchData+" ";
        }
        
        //format decimal
      
        String pattern = "###,###.###";
        DecimalFormat rupiah = new DecimalFormat(pattern);

         String whereClause ="";
       if(user.equals("0")){
            whereClause = "";
            if (this.searchTerm == null){
                whereClause += " `view_nama_badan`.`PARENT_ID` <> 0";                  
            }else{
                whereClause +=" ("+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
                whereClause += "  AND `view_nama_badan`.`PARENT_ID` <> 0";
            }
        }else{
            whereClause = ""+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_USER_ID]+"='"+user+"'";
            
            if (this.searchTerm == null){
                whereClause += " `view_nama_badan`.`PARENT_ID` <> 0";                  
            }else{
                 whereClause +=" AND ("+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause +=" or "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_JENIS_USAHA]+" like '%"+this.searchTerm+"%'";
                whereClause += ")";
                whereClause += "  AND `view_nama_badan`.`PARENT_ID` <> 0";
            }
        }
       whereClause += " AND "+PstNamaBadan.TBL_NAMABADAN+"."+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_WP]+" = "+AppSetting.TYPE_REPORT_PHR+" ";
      
        if(!userStatus.equals("2")){
          whereClause = " `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_STATUS_USAHA]+"` = "+userStatus+" ";
        }
       //whereClause += " `view_nama_badan`.`PARENT_ID` <> 0";
        whereClause += " GROUP BY `"+PstNamaBadan.TBL_NAMABADAN+"`.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`";
        if (this.colOrder<=5){
            order += ""+PstNamaBadan.TBL_NAMABADAN+"."+colName+" "+dir+"";
        }else{
            order += ""+colName+" "+dir+"";
        }
        
        //Vector lisBungaPiutang = PstNamaBadan.list(0, 0, whereClause, order);
        Vector listss = PstNamaBadan.piutangPokok(0, 0, whereClause, order,WrPotensi,WrRealisai);
        //getjumlah
        double sptpdHot = 0;
        double sptpdres = 0;
        
        double rampungHot = 0;
        double rampungres = 0;
        
        double offiHot = 0;
        double offies = 0;
        
        double dendaHot = 0;
        double dendares = 0;
        
        double totalHot = 0;
        double totalres = 0;
        
        double AllTotal = 0;
        double summaryTotal = 0;
        
        double totalHotWp = 0;
        double totalResWp = 0;
        int numeric = 0;
        for (int i =0 ; i<=listss.size()-1;i++){
            Vector tmp = (Vector) listss.get(i);
            entNamaBadan = (NamaBadan) tmp.get(0);
            entCountBunga = (CountBunga) tmp.get(1);
            JSONArray ja = new JSONArray();
                
                numeric++;
                ja.put("<center><span style='font-size:10px;'>"+numeric+"</span></center>");
                ja.put("<span style='font-size:10px;'>"+entNamaBadan.getNbNamaBadan()+"</span>");
                ja.put("<span style='font-size:10px;'>"+entNamaBadan.getNbNPWPD()+"</span>");
                ja.put("<span style='font-size:10px;'>"+entNamaBadan.getNbAlamatUsaha()+"</span>");
                //jenis usaha
                ja.put("<span style='font-size:10px;'>"+getJenisUSaha(4, entNamaBadan)+"</span>");
                ja.put("<span style='font-size:10px;'>"+getJenisUSaha(5, entNamaBadan)+"</span>");
                //end jenis usaha
                //jumlah bunga sptpd
                double DsptpdHotel = entCountBunga.getPiutangPsptpdHot();//getJumlahBunga(10, 4, entNamaBadan,wrDate);
                sptpdHot = sptpdHot + DsptpdHotel;
                ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DsptpdHotel)+"</span>");
                double DsptpdRes = entCountBunga.getPiutangPsptpdRes();//getJumlahBunga(10, 5, entNamaBadan,wrDate);
                sptpdres = sptpdres + DsptpdRes;
                ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DsptpdRes)+"</span>");
                //end jumlah bunga sptpd

                //jumlah bunga rampung
                double DrampungHot = entCountBunga.getPiutangRampungHot();//getJumlahBunga(12, 4, entNamaBadan,wrDate);
                rampungHot = rampungHot + DrampungHot;
                ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DrampungHot)+"</span>");
                double DrampungRes = entCountBunga.getPiutangRampungRes();//getJumlahBunga(12, 5, entNamaBadan,wrDate);
                rampungres = rampungres + DrampungRes;
                ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DrampungRes)+"</span>");
                //End jumlah bunga rampung

                //get jumlah official
                double DoffiHot = entCountBunga.getPiutangOffiHot();//getJumlahBunga(11, 4, entNamaBadan,wrDate);
                offiHot = offiHot + DoffiHot;
                ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DoffiHot)+"</span>");
                double DoffiRes = entCountBunga.getPiutangOffiRes();//getJumlahBunga(11, 5, entNamaBadan,wrDate);
                offies = offies + DoffiRes;
                ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(DoffiRes)+"</span>");
                //end get jumlah official

                //get total per wp
                totalHotWp = DsptpdHotel + DrampungHot + DoffiHot;
                totalHot = totalHot + totalHotWp;
                ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(totalHotWp)+"</span>");
                totalResWp = DsptpdRes + DrampungRes + DoffiRes;
                totalres = totalres + totalResWp;
                ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(totalResWp)+"</span>");
                //ens get total per wp

                //get total per wp
                AllTotal = totalHotWp + totalResWp;
                summaryTotal = summaryTotal + AllTotal;
                ja.put("<span style='font-size:10px;'>Rp."+rupiah.format(AllTotal)+"</span>");
                //ens get total per wp
                array.put(ja);
        }
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("sptpdHot", "<span style='font-size:10px;'>Rp."+rupiah.format(sptpdHot)+"</span>");
            result.put("sptpdRes", "<span style='font-size:10px;'>Rp."+rupiah.format(sptpdres)+"</span>");
            result.put("rampungHot", "<span style='font-size:10px;'>Rp."+rupiah.format(rampungHot)+"</span>");
            result.put("rampungRes", "<span style='font-size:10px;'>Rp."+rupiah.format(rampungres)+"</span>");
            result.put("officeHot", "<span style='font-size:10px;'>Rp."+rupiah.format(offiHot)+"</span>");
            result.put("officeRes", "<span style='font-size:10px;'>Rp."+rupiah.format(offies)+"</span>");
            result.put("totalHotWp", "<span style='font-size:10px;'>Rp."+rupiah.format(totalHot)+"</span>");
            result.put("totoalreswp", "<span style='font-size:10px;'>Rp."+rupiah.format(totalres)+"</span>");
            result.put("total", "<span style='font-size:10px;'>Rp."+rupiah.format(summaryTotal)+"</span>");
            result.put("aaData", array);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //get jenis usaha
    public static String getJenisUSaha(int jenisUsaha,NamaBadan entNamaBadan){
        Subjenisusaha entSubjenisusaha = new Subjenisusaha();
        String WrHotel = " "+PstSubjenisusaha.TBL_SUBJENISUSAHA+"."+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"="+entNamaBadan.getNbKDJenisUsaha() +""
                    + " AND "+PstJenisUsaha.TBL_JENIS_USAHA+"."+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"="+jenisUsaha;
        Vector getJenisHotel = PstSubjenisusaha.getJenisUsaha(0, 0, WrHotel, "");
        if(getJenisHotel.size()>0){
            entSubjenisusaha = (Subjenisusaha) getJenisHotel.get(0);
        }
        return entSubjenisusaha.getNama();
    }
    //end get jenis usaha
    //get julan bunga
    public static synchronized Double getJumlahBunga(int typeLaporan,int jenisPajak,NamaBadan entNamaBadan,String SearchDate){
        ESPTPD entEsptpd = new ESPTPD();
        String WrSPTPDhotel = " view_e_sptpd.`NPWPD` LIKE '%"+entNamaBadan.getNbNPWPD()+"%'\n" +
                                "AND view_e_sptpd.`TYPE_LAPORAN` = '"+typeLaporan+"'\n" +
                                "AND `tb_jenis`.`nomor` = "+jenisPajak+" "+SearchDate;
        Vector getSptpdHotel = PstESPTPD.listBungaPiutang(0, 0, WrSPTPDhotel, "");
        if(getSptpdHotel.size()>0){
            entEsptpd = (ESPTPD) getSptpdHotel.get(0);
        }
        return entEsptpd.getEHarusBayar();
    }
    //end get jumlah bunga
    
    /**
     * mengirimkan email kepadan wajip pajak
     * @param requestemail
     * @param Eemail
     * @param npwpd
     * @param id_badan
     * @param kategori
     * @param msgpriv
     * @param subjects
     * @throws JSONException 
     */
    public void SendeMail(String requestemail,String Eemail,String npwpd,String id_badan,String kategori,String msgpriv,String subjects) throws JSONException{
        emailconf viewemail = new emailconf();
        Email email = new Email();
        Vector listEmail = PstEmail.listJoin(start, amount,"","");
        if (Eemail.equals("true")) {
            for (int i =0 ; i<=listEmail.size()-1;i++){
                viewemail = (emailconf) listEmail.get(i);
                email.SendEmail(viewemail.getEmail(), viewemail.getEmailPss(), requestemail,npwpd,id_badan,kategori,msgpriv,"PEMBERITAHUAN");
            }
        }else if(Eemail.equals("update")){
            viewemail = (emailconf) listEmail.get(0);
            email.SendEmail(viewemail.getEmail(), viewemail.getEmailPss(), requestemail,npwpd,id_badan,kategori,msgpriv,"PEMBERITAHUAN UPDATE DENDA");
        }else if(Eemail.equals("msgphr")){
            viewemail = (emailconf) listEmail.get(0);
            email.SendEmail(viewemail.getEmail(), viewemail.getEmailPss(), requestemail,npwpd,id_badan,kategori,msgpriv,subjects);
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
        int iCommand = Integer.parseInt(request.getParameter("command"));
        if (iCommand==Command.LOAD){
            int table = Integer.parseInt(request.getParameter("table"));
            if (table==1){
                //loadEcompareSptPd
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String kategory = request.getParameter("kategory");
                String tglawal = request.getParameter("tglawal");
                String tglakhir = request.getParameter("tglakhir");
                String massap = request.getParameter("massap");
                String tahunp = request.getParameter("tahunp");
                String typecari = request.getParameter("typesearch");
                
                result = listCompareESPTPD(request, response,user,kategory,tglawal,tglakhir,massap,tahunp,typecari);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==2){
                //load View All Simpatda
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String kategory = request.getParameter("kategory");
                String tglawal = request.getParameter("tglawal");
                String tglakhir = request.getParameter("tglakhir");
                String massap = request.getParameter("massap");
                String tahunp = request.getParameter("tahunp");
                String typecari = request.getParameter("typesearch");
                
                result = listViewAllSimpatda(request, response,user,kategory,tglawal,tglakhir,massap,tahunp,typecari);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
               
            }else if (table==3){
                //load View Pembayaran Simpatda
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String kategory = request.getParameter("kategory");
                String tglawal = request.getParameter("tglawal");
                String tglakhir = request.getParameter("tglakhir");
                
                result = listViewPembayaranSimpatda(request, response,user,kategory,tglawal,tglakhir);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==4){
                //load View hitung denda
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                result = listViewDenda(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==5){
                //load View belum bayar jnspajak
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String kategory = FRMQueryString.requestString(request,"kategory");
                String tglawal = request.getParameter("tglawal");
                String tglakhir = request.getParameter("tglakhir");
                String massap = request.getParameter("massap");
                String tahunp = request.getParameter("tahunp");
                String typecari = request.getParameter("typesearch");
                String jnsusaha = request.getParameter("jnsusaha");
                String jnspajak = request.getParameter("jnspajak");
                
                result = listViewBlmBayar(request, response, user, kategory, tglawal, tglakhir,massap,tahunp,typecari,jnsusaha,jnspajak);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==6){
                //load View sudah bayar
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String kategory = FRMQueryString.requestString(request,"kategory");
                String tglawal = request.getParameter("tglawal");
                String tglakhir = request.getParameter("tglakhir");
                String massap = request.getParameter("massap");
                String tahunp = request.getParameter("tahunp");
                String typecari = request.getParameter("typesearch");
                String jnsusaha = request.getParameter("jnsusaha");
                String jnspajak = request.getParameter("jnspajak");
                
                result = listViewSudahBayar(request, response,user,kategory,tglawal,tglakhir,massap,tahunp,typecari,jnsusaha,jnspajak);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==7){
                //load View pembayaran
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String kategory = request.getParameter("kategory");
                String tglawal = request.getParameter("tglawal");
                String tglakhir = request.getParameter("tglakhir");
                
                result = listViewPembayaran(request, response,user,kategory,tglawal,tglakhir);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==8){//die
                //load View piutang
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String date_fd = request.getParameter("date");
                
                result = listViewPiutang(request, response,user,date_fd);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==9){//die
                //load denda total
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String date_fd = request.getParameter("date");
                
                result = listViewLaporanDenda(request, response,user,date_fd);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==10){
                //load history
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String userid = FRMQueryString.requestString(request,"userid");
                
                result = listViewHistory(request, response,user,userid);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==11){//die
                //load history
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String date_fd = request.getParameter("date");
                
                result = listViewPiutangJns(request, response,user,date_fd);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==12){//die
                //load history
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String date_fd = request.getParameter("date");
                
                result = listViewDendaJns(request, response,user,date_fd);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==13){
                //load all tagihan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listAlltagihan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==14){
                //load all pembayaran
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listAllpembayaran(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==15){
                //load View sudah bayar
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                String kategory = FRMQueryString.requestString(request,"kategory");
                String tglawal = request.getParameter("tglawal");
                String tglakhir = request.getParameter("tglakhir");
                String massap = request.getParameter("massap");
                String tahunp = request.getParameter("tahunp");
                String typecari = request.getParameter("typesearch");
                String jnsusaha = request.getParameter("jnsusaha");
                String jnspajak = request.getParameter("jnspajak");
                
                result = listGenerateSspd(request, response,user,kategory,tglawal,tglakhir,massap,tahunp,typecari,jnsusaha,jnspajak);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==16){
                //load all tagihan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listAllKetetapan(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==17){
                //load piutang bunga
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listPiutangBunga(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==18){
                //load piutang pokok
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listPiutangPokok(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }
        }else{
            processRequest(request, response);
        }
	
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	processRequest(request, response);
    }

   
    @Override
    public String getServletInfo() {
	return "Short description";
    }// </editor-fold>
}
