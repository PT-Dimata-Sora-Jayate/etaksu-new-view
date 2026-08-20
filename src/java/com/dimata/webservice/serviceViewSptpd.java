/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.webservice;

import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Formater;
import com.dimata.wpupload.entity.webServices.PstESPTPD;
import com.dimata.wpupload.entity.wpnamabadan.JenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha;
import java.io.IOException;
import java.io.PrintWriter;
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
 * @author MadE-Wira
 */
public class serviceViewSptpd extends HttpServlet {
    //get parameter
    private String typePajak = "";
    private String jenisUsaha = "";
    private String Periode = "";
    private String Bulan = "";
    private String WhClause = "";
    //type data 
    private String dataType = "";
    private final String auth = "vARIvmKf8dmTnB0TH7DVHNol0OGkOzOzxDHiNZ0FNwb5e8TfwLaiFN0p7G9GfIeVzPQ0efEyFm3QW8vYADc0rWmBNIwHfdIbj585DWtgPBpdfRnsTguM3QuIWwsbxLPIWPqpeHuZIdqy4ny5oKiZ7kohoq4PBBGGrjlw7d6mXS4khlDvfq5z5eOKQLWnK3gnLDXlV7gQ";
    
    private JSONObject jSONObject = new JSONObject();
    private JSONArray jSONArray = new JSONArray();
    private JSONObject dataCostum = null;
    private boolean error = true;
    private String message = "belum ada data";
    
    private final String TYPE_REALISAI = "1001";
    private final String TYPE_SUDAH_BAYAR = "1002";
    private final String TYPE_PIUTANG = "1003";
    
    JenisUsaha entJenisUsaha = new JenisUsaha();
   
    PstESPTPD pstESPTPD = new PstESPTPD();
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
        this.jSONObject = new JSONObject();
        this.jSONArray = new JSONArray();
        this.dataCostum = null;
        
        //set parameter
        this.typePajak = FRMQueryString.requestString(request, "typePajak");
        this.jenisUsaha = FRMQueryString.requestString(request, "jenisUsaha");
        this.Periode = FRMQueryString.requestString(request, "Periode");
        this.Bulan = FRMQueryString.requestString(request, "Bulan");
        this.WhClause = FRMQueryString.requestString(request, "WhClause");
        this.dataType = FRMQueryString.requestString(request, "dataType");
        
        String authValue = request.getHeader("cti-auth-token");
        if (authValue.equals(auth)){
            if (dataType.equals(TYPE_REALISAI)) {
                try {
                    error = false;
                    message = "data berhasil";
                    dataCostum = null;
                    this.dataCostum = new JSONObject();
                    Double getJmhPotensi = pstESPTPD.getJumlah(Long.valueOf(typePajak), Long.valueOf(jenisUsaha), Periode, Bulan, WhClause);
                    dataCostum.put("jmlhPotensi", Formater.formatNumber(getJmhPotensi, "#.##"));
                    Vector getJenisPajak = PstJenisPajak.list(0, 0, "", "");//get jenis pajak
                    if (getJenisPajak.size()>0) {//jika ada jenis pajak
                        for (int i = 0; i <=getJenisPajak.size()-1; i++) {
                            JenisPajak enJenisPajak =  (JenisPajak) getJenisPajak.get(i);
                            Vector getChildjns = PstJenisUsaha.list(0, 0, PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_JENIS_PAJAK_ID]+"="+enJenisPajak.getOID(), "");
                            if (getChildjns.size()>0) {//jika ada sub jenis usaha
                                for (int j = 0; j <=getChildjns.size()-1; j++) {
                                    entJenisUsaha = (JenisUsaha) getChildjns.get(j);
                                    Double jumlahPotensiJenis = pstESPTPD.getJumlah(enJenisPajak.getOID(), entJenisUsaha.getNomer(), Periode, Bulan, WhClause);
                                    dataCostum.put(entJenisUsaha.getNama(), Formater.formatNumber(jumlahPotensiJenis, "#.##"));
                                }
                            }else{
                                Double jumlahPotensiJenis = pstESPTPD.getJumlah(enJenisPajak.getOID(),0, Periode, Bulan, WhClause);
                                dataCostum.put(enJenisPajak.getKode(), Formater.formatNumber(jumlahPotensiJenis, "#.##"));
                            }
                        }
                    }
                    jSONArray.put(dataCostum);
                } catch (JSONException ex) {
                    Logger.getLogger(serviceViewSptpd.class.getName()).log(Level.SEVERE, null, ex);
                }
            }else if (dataType.equals(TYPE_SUDAH_BAYAR)) {
                try {
                    error = false;
                    message = "data berhasil";
                    dataCostum = null;
                    this.dataCostum = new JSONObject();
                    Double getSdhBayar = pstESPTPD.getSdhBayar(Long.valueOf(typePajak), Long.valueOf(jenisUsaha), Periode, Bulan, WhClause);
                    dataCostum.put("jmlhRealisai", Formater.formatNumber(getSdhBayar, "#.##"));
                    Vector getJenisPajak = PstJenisPajak.list(0, 0, "", "");//get jenis pajak
                    if (getJenisPajak.size()>0) {//jika ada jenis pajak
                        for (int i = 0; i <=getJenisPajak.size()-1; i++) {
                            JenisPajak enJenisPajak =  (JenisPajak) getJenisPajak.get(i);
                            Vector getChildjns = PstJenisUsaha.list(0, 0, PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_JENIS_PAJAK_ID]+"="+enJenisPajak.getOID(), "");
                            if (getChildjns.size()>0) {//jika ada sub jenis usaha
                                for (int j = 0; j <=getChildjns.size()-1; j++) {
                                    entJenisUsaha = (JenisUsaha) getChildjns.get(j);
                                    Double jumlahRealisaiJenis = pstESPTPD.getSdhBayar(enJenisPajak.getOID(), entJenisUsaha.getNomer(), Periode, Bulan, WhClause);
                                    dataCostum.put(entJenisUsaha.getNama(), Formater.formatNumber(jumlahRealisaiJenis, "#.##"));
                                }
                            }else{
                                Double jumlahRealisaiJenis = pstESPTPD.getSdhBayar(enJenisPajak.getOID(),0, Periode, Bulan, WhClause);
                                dataCostum.put(enJenisPajak.getKode(), Formater.formatNumber(jumlahRealisaiJenis, "#.##"));
                            }
                        }
                    }
                    jSONArray.put(dataCostum);
                } catch (JSONException ex) {
                    Logger.getLogger(serviceViewSptpd.class.getName()).log(Level.SEVERE, null, ex);
                }
            }else if (dataType.equals(TYPE_PIUTANG)) {
                try {
                    error = false;
                    message = "data berhasil";
                    dataCostum = null;
                    this.dataCostum = new JSONObject();
                    Double getJmhPotensi = pstESPTPD.getJumlah(Long.valueOf(typePajak), Long.valueOf(jenisUsaha), Periode, Bulan, WhClause);
                    Double getSdhBayar = pstESPTPD.getSdhBayar(Long.valueOf(typePajak), Long.valueOf(jenisUsaha), Periode, Bulan, WhClause);
                    Double JmlhPiutang = getJmhPotensi - getSdhBayar;
                    dataCostum.put("jmlhpiutang", Formater.formatNumber(JmlhPiutang, "#.##"));
                    Vector getJenisPajak = PstJenisPajak.list(0, 0, "", "");//get jenis pajak
                    if (getJenisPajak.size()>0) {//jika ada jenis pajak
                        for (int i = 0; i <=getJenisPajak.size()-1; i++) {
                            JenisPajak enJenisPajak =  (JenisPajak) getJenisPajak.get(i);
                            Vector getChildjns = PstJenisUsaha.list(0, 0, PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_JENIS_PAJAK_ID]+"="+enJenisPajak.getOID(), "");
                            if (getChildjns.size()>0) {//jika ada sub jenis usaha
                                for (int j = 0; j <=getChildjns.size()-1; j++) {
                                    entJenisUsaha = (JenisUsaha) getChildjns.get(j);
                                    Double getJmhPotensijenis = pstESPTPD.getJumlah(enJenisPajak.getOID(), entJenisUsaha.getNomer(), Periode, Bulan, WhClause);
                                    Double getSdhBayarjenis = pstESPTPD.getSdhBayar(enJenisPajak.getOID(), entJenisUsaha.getNomer(), Periode, Bulan, WhClause);
                                    Double JmlhPiutangjenis = getJmhPotensijenis - getSdhBayarjenis;
                                    dataCostum.put(entJenisUsaha.getNama(), Formater.formatNumber(JmlhPiutangjenis, "#.##"));
                                }
                            }else{
                                Double getJmhPotensijenis = pstESPTPD.getJumlah(enJenisPajak.getOID(), 0, Periode, Bulan, WhClause);
                                Double getSdhBayarjenis = pstESPTPD.getSdhBayar(enJenisPajak.getOID(),0, Periode, Bulan, WhClause);
                                Double JmlhPiutangjenis = getJmhPotensijenis - getSdhBayarjenis;
                                dataCostum.put(enJenisPajak.getKode(), Formater.formatNumber(JmlhPiutangjenis, "#.##"));
                            }
                        }
                    }
                    jSONArray.put(dataCostum);
                } catch (JSONException ex) {
                    Logger.getLogger(serviceViewSptpd.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        
        try{
            jSONObject.put("error", error);
            jSONObject.put("message", message);
            if (dataCostum != null) {
                jSONObject.put("data", jSONArray);
            }
        }catch (JSONException ex) {
            ex.printStackTrace();
        }
        //respon
        response.getWriter().print(this.jSONObject);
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
