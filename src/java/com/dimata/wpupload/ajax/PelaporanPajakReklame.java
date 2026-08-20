package com.dimata.wpupload.ajax;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.  
 */    

import com.dimata.abt_pdam.ajax.AbtAjax;
import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.cmd_response;
import com.dimata.common.entity.system.PstSystemProperty;
import com.dimata.common.entity.system.SystemProperty;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.harisma.entity.masterdata.Kelurahan;
import com.dimata.harisma.entity.masterdata.PstKelurahan;
import com.dimata.iklan.entity.iklan_master_detail.IklanMasterDetail;
import com.dimata.iklan.entity.iklan_master_detail.PstIklanMasterDetail;
import com.dimata.iklan.entity.iklan_master_main.IklanMasterMain;
import com.dimata.iklan.entity.iklan_master_main.PstIklanMasterMain;
import com.dimata.iklan.entity.jenis_rek.PstRekJenis;
import com.dimata.iklan.entity.jenis_rek.RekJenis;
import com.dimata.iklan.entity.periode_rek.PstRekPeriode;
import com.dimata.iklan.entity.periode_rek.RekPeriode;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.FRMMessage;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.ESPTPD;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.PstReklame_jbb;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdDetail;
import com.dimata.wpupload.entity.esptpd.ReklameSkpdMain;
import com.dimata.wpupload.entity.esptpd.Reklame_jbb;
import com.dimata.wpupload.entity.reklame.PstReklame_master_main_periode;
import com.dimata.wpupload.entity.reklame.PstReklamedenda;
import com.dimata.wpupload.entity.reklame.PstReklamepermohonan;
import com.dimata.wpupload.entity.reklame.Reklame_master_main_periode;
import com.dimata.wpupload.entity.reklame.Reklamedenda;
import com.dimata.wpupload.entity.reklame.Reklamepermohonan;
import com.dimata.wpupload.form.esptpd.CtrlESPTPD;
import com.dimata.wpupload.form.esptpd.CtrlReklameSkpdDetail;
import com.dimata.wpupload.form.esptpd.CtrlReklameSkpdMain;
import com.dimata.wpupload.form.esptpd.CtrlReklame_jbb;
import com.dimata.wpupload.form.esptpd.FrmESPTPD;
import com.dimata.wpupload.form.esptpd.FrmReklameSkpdMain;
import com.dimata.wpupload.form.esptpd.FrmReklame_jbb;
import com.dimata.wpupload.form.reklame.CtrlReklamedenda;
import com.dimata.wpupload.form.reklame.FrmReklamedenda;
import com.dimata.wpupload.logoffice.log_office;
import java.io.IOException;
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
public class PelaporanPajakReklame extends HttpServlet {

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
        Long userId = FRMQueryString.requestLong(request, "userid");
        String url = request.getContextPath();
        
        //========================save master main iklan skpd==========================
        if(iCommand == 1046){
            int chNoReg = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_REGISTER]);
            int noWp = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_PAJAK]);
            
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray JoidMMain = new JSONArray();
            JSONArray JKodeSkpd = new JSONArray();
            JSONArray Jmassage = new JSONArray();
            String respon = "";
            String oidMMain  = "";
            long KodeSkpd = 0;
            String massage = "";
            
            if(chkTagihanreklame(request)){
                if(chkWp(noWp,request)){
                    if(chkNoreg(chNoReg)){
                        DateFormat format = new SimpleDateFormat("yyyy-MM-dd");

                        try {
                            String oidMasterMain = FRMQueryString.requestString(request,"oidMasterMain");
                            String ActUSer = FRMQueryString.requestString(request,"Dthistory");

                            String tanggalPasang = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TGL_PASANG_REK]);
                            Date parseTglPasang = format.parse(tanggalPasang);
                            String awalIjin = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN]);
                            Date startDate = format.parse(awalIjin);
                            //String useTglPasang = FRMQueryString.requestString(request,"useTglPasang");
                            boolean status = true;
                            // menghitung massa pajak lebih besar dari tanggal proses
            //                if(useTglPasang.equals("on")){
            //                    if(parseTglPasang.compareTo(startDate) >= 0){
            //                        status = false;
            //                    }
            //                }
                            if(status){
                                CtrlReklameSkpdMain ctrlReklameSkpdMain = new CtrlReklameSkpdMain(request);
                                ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();

                                KodeSkpd = generateOidSkpd(entReklameSkpdMain, ctrlReklameSkpdMain, request, oidMasterMain,ActUSer);
                                //set nomer register setiap tahun di riset 
                                int year = Calendar.getInstance().get(Calendar.YEAR);
                                long noReg = 0;
                                if(chNoReg==0){
                                    String orderGetNoReg = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+" DESC LIMIT 1";
                                    String wrGetNoReg = "YEAR(`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = "+year+"";
                                    Vector getNoReg = PstReklameSkpdMain.list(0, 0, wrGetNoReg, orderGetNoReg);
                                    if(getNoReg.size()>0){
                                        ReklameSkpdMain entGetNoRek = (ReklameSkpdMain) getNoReg.get(0);
                                        noReg = entGetNoRek.getNomer_register() + 1;
                                    }else{
                                        noReg = 1;
                                    }
                                }else{
                                    noReg = chNoReg;
                                }
                                long uuNoReg;
                                    uuNoReg = PstReklameSkpdMain.updateNoReg(""+ctrlReklameSkpdMain.getOidDetail(), ""+noReg);

                                if (ctrlReklameSkpdMain.getOidDetail() != 0 && uuNoReg != 0) {
                                    oidMMain = ""+ctrlReklameSkpdMain.getOidDetail();
                                    massage = ""+cmd_response.SUCCES;
                                }else{
                                    oidMMain = ""+ctrlReklameSkpdMain.getOidDetail();
                                    massage = ""+cmd_response.FAILED;
                                    respon = "Gagal Proses";
                                }
                            }else{
                                respon = "Tanggal pasang harus lebih kecil dari tanggal awal ijin";
                                massage = ""+cmd_response.FAILED;
                            }
                        }catch (JSONException ex) {
                            System.out.println(ex.getMessage());
                        }catch (DBException ex) {
                            System.out.println(ex.getMessage());
                        } catch (ParseException ex) {
                            System.out.println(ex.getMessage());
                        }

                        JoidMMain.put(oidMMain);
                        JKodeSkpd.put(KodeSkpd);
                        Jmassage.put(massage);
                    }else{
                        massage = ""+cmd_response.FAILED;
                        respon = "Nomer Register Sudah Ada";
                    }
                }else{
                    massage = ""+cmd_response.FAILED;
                    respon = "Nomer Wajip Pajak Sudah Ada";
                }
            }else{
                massage = ""+cmd_response.FAILED;
                respon = "Tagihan Sudah Ada";
            }
            
            
            try {
                Jrespon.put("oidMMain", JoidMMain);
                Jrespon.put("KodeSkpd",JKodeSkpd);
                Jrespon.put("status",Jmassage);
                Jrespon.put("respon",respon);
            } catch (JSONException ex) {
                System.out.println(ex.getMessage());
            }
            response.getWriter().print(Jrespon);
        }
        //====================end save master main iklan skpd==========================
        //===================hitung tanggal iji lapor reklame==================
        else if(iCommand == 1621){
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray JstartDate = new JSONArray();
            JSONArray JendDate = new JSONArray();
            
            String startDate = "";
            String endDate = "";
            int jumlahHari = 0;
            Date dateNow = null;
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    
            String jmlDurasi = FRMQueryString.requestString(request,"jmlDurasi");
            String oidPeriode = FRMQueryString.requestString(request,"oidPeriode");
            long oidMain = FRMQueryString.requestLong(request,"oidMain");
            Calendar calTambah = Calendar.getInstance();
            
            //get date akhir
            ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();
            String wrGetDateBefore = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
            Vector getDateBefore = PstReklameSkpdMain.list(0, 0, wrGetDateBefore, "");
            if(getDateBefore.size()>0){
                entReklameSkpdMain = (ReklameSkpdMain) getDateBefore.get(0);
            }
            
            //get qty periode
            Vector getQtyPeriode = PstRekPeriode.list(0, 0, PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID]+"="+oidPeriode, "");
            if (getQtyPeriode.size() >0) {
                RekPeriode entRekPeriode = (RekPeriode) getQtyPeriode.get(0);
                    jumlahHari = Integer.valueOf(jmlDurasi) * entRekPeriode.getQty_periode();
                // Menambah hari
                
                int tambah = jumlahHari;
                dateNow = new Date();
                
                if(oidMain != 0){
                    calTambah.setTime(entReklameSkpdMain.getTanggal_selesai_ijin());
                }else{
                    calTambah.setTime(dateNow);
                }
                calTambah.add(Calendar.DAY_OF_MONTH, tambah);

//                lblHasil.setText(sdf.format(calTambah.getTime()));
//                System.out.println("tambah tanggal adalah : "+sdf.format(calTambah.getTime()));

            }
            if(oidMain != 0){
                JstartDate.put(sdf.format(entReklameSkpdMain.getTanggal_selesai_ijin()));
            }else{
                JstartDate.put(sdf.format(dateNow));
            }
            JendDate.put(sdf.format(calTambah.getTime()));
            
            try {
                Jrespon.put("dateStart", JstartDate);
                Jrespon.put("dateEnd",JendDate);
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //===============end hitung tanggal iji lapor reklame==================
        /**
         * save master detail iklan skpd, yg berisi jumlah pemasangan ikllane
         */
        else if(iCommand == 1047){
            CtrlReklameSkpdDetail ctrlReklameSkpdDetail = new CtrlReklameSkpdDetail(request);
            ReklameSkpdDetail entReklameSkpdDetail = new ReklameSkpdDetail();
            String ActUSer = FRMQueryString.requestString(request,"ActUSer");
            
             //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray JoidMMain = new JSONArray();
            JSONArray JKodeSkpd = new JSONArray();
            JSONArray Jmassage = new JSONArray();
            
            long oidMDetail  = 0;
            long KodeSkpd = 0;
            String massage = "";
            
            oidMDetail = ctrlReklameSkpdDetail.action(Command.SAVE, 0, ActUSer);

            if (ctrlReklameSkpdDetail.getOidDetail() != 0) {
                massage = ""+cmd_response.SUCCES;
            }else{
                massage = ""+cmd_response.FAILED;
            }
            
            JoidMMain.put(oidMDetail);
            JKodeSkpd.put(KodeSkpd);
            Jmassage.put(massage);
            
            try {
                Jrespon.put("oidMMain", JoidMMain);
                Jrespon.put("KodeSkpd",JKodeSkpd);
                Jrespon.put("status",Jmassage);
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //====================end save master detail iklan skpd==========================
        //========================Del master main iklan skpd==========================
        else if(iCommand == 1503){
            String oidMasterMain = FRMQueryString.requestString(request,"oidMasterMain");
            String ActUSer = FRMQueryString.requestString(request,"ActUSer");
            
            CtrlReklameSkpdMain ctrlReklameSkpdMain = new CtrlReklameSkpdMain(request);
            ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();
             //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray JoidMMain = new JSONArray();
            JSONArray JKodeSkpd = new JSONArray();
            JSONArray Jmassage = new JSONArray();
            
            String oidMMain  = "";
            long KodeSkpd = 0;
            long ChilAct = 0;
            String massage = "";
            
            KodeSkpd = ctrlReklameSkpdMain.action(Command.DELETE, Long.valueOf(oidMasterMain), KodeSkpd, request, ActUSer);
            if(ctrlReklameSkpdMain.getOidDetail() != 0){
                PstReklameSkpdDetail pstReklameSkpdDetail = new PstReklameSkpdDetail();
                ChilAct = pstReklameSkpdDetail.DelAct(ctrlReklameSkpdMain.getOidDetail());
            }

            if (ctrlReklameSkpdMain.getOidDetail() != 0 && ChilAct != 0) {
                oidMMain = ""+ctrlReklameSkpdMain.getOidDetail();
                massage = ""+cmd_response.SUCCES;
            }else{
                oidMMain = ""+ctrlReklameSkpdMain.getOidDetail();
                massage = ""+cmd_response.FAILED;
            }
            
            JoidMMain.put(oidMMain);
            JKodeSkpd.put(KodeSkpd);
            Jmassage.put(massage);
            
            try {
                Jrespon.put("oidMMain", JoidMMain);
                Jrespon.put("KodeSkpd",JKodeSkpd);
                Jrespon.put("status",Jmassage);
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //====================end Del master main iklan skpd==========================
        /**
         * Menambah jbb
         * menmbah tagihan pajak, danda dan jbb
         */
        else if(iCommand == 1050){
            CtrlReklame_jbb ctrlReklame_jbb = new CtrlReklame_jbb(request);
            Reklame_jbb entReklame_jbb = new Reklame_jbb();
            String ActUSer = FRMQueryString.requestString(request,"ActUSer");
            long dataTarget = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_SKPD_MAIN_ID]);
            String DtUser[] = ActUSer.split(",");//get user action
            
             //respons
            int iErrCode = FRMMessage.NONE;
            PelaporanPajakHandler pelaporan = new PelaporanPajakHandler();
            CtrlESPTPD ctrlESPTPD = new CtrlESPTPD(request);
            CtrlESPTPD ctrlESPTPDJbb = new CtrlESPTPD(request);
            CtrlESPTPD ctrlESPTPDDenda = new CtrlESPTPD(request);
            ESPTPD listprint = new ESPTPD();
            String msgString = "";
            
            JSONObject Jrespon = new JSONObject();
            JSONArray JoidMMain = new JSONArray();
            JSONArray JKodeSkpd = new JSONArray();
            JSONArray Jmassage = new JSONArray();
            
            String oidMMain  = "";
            long KodeSkpd = 0;
            String massage = "";
            
            ctrlReklame_jbb.action(Command.SAVE, 0, ActUSer);

            if (ctrlReklame_jbb.getRes() != 0) {
                try {
                    //save to table sptpd
                    iErrCode = pelaporan.generateOid(request, response, Command.SAVE, 0, ctrlESPTPD,DtUser[0],DtUser[1],listprint);//insert pajak to view_e_sptpd
                    PstReklameSkpdMain.updateSkpd(dataTarget, ctrlESPTPD.getStatus());//update set kode_skpd
                    
                    //save jbb
                    iErrCode = pelaporan.generateOidJbbReklame(request, response, Command.SAVE, 0, ctrlESPTPDJbb,DtUser[0],DtUser[1],listprint);//insert jbb to view_e_sptpd
                    PstReklame_jbb.updateSkpd(ctrlReklame_jbb.getRes(),ctrlESPTPDJbb.getStatus(),request);//update set kode_skpd
                    
                    //insert denda
                    CtrlReklamedenda ctrlReklamedenda = new CtrlReklamedenda(request);
                    ctrlReklamedenda.action(Command.SAVE, 0);//inser denda to reklame_denda
                    iErrCode = pelaporan.generateOidDendaReklame(request, response, Command.SAVE, 0, ctrlESPTPDDenda,DtUser[0],DtUser[1],listprint);//insert denda to view_e_sptpd
                    PstReklamedenda.updateSkpd(ctrlReklamedenda.getRespon(), ctrlESPTPDDenda.getStatus());//update set kode_skpd
                    
                    msgString = ctrlESPTPD.getMessage();
                } catch (JSONException ex) {
                    Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                } catch (DBException ex) {
                    Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                }
                oidMMain = ""+ctrlReklame_jbb.getRes();
                massage = ""+cmd_response.SUCCES;
            }else{
                oidMMain = ""+ctrlReklame_jbb.getRes();
                massage = ""+cmd_response.FAILED;
            }
            
            JoidMMain.put(oidMMain);
            JKodeSkpd.put(KodeSkpd);
            Jmassage.put(massage);
            
            try {
                Jrespon.put("status",Jmassage);
                Jrespon.put("kodeSptpd",ctrlESPTPD.getStatus());
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //====================end save jbb iklan skpd==========================
        //=======================get tarif pajak reklame=============================== 222
        else if(iCommand == 1622){
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray JpajakIklan = new JSONArray();
            JSONArray JtarifIklan = new JSONArray();
            
            String pajakIklan = "";
            String tarifIklan = "";
            //format decimal
            String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
            DecimalFormat rupiah = new DecimalFormat(format);

            String oidIklan = FRMQueryString.requestString(request,"oidIklan");
            String oidPeriode = FRMQueryString.requestString(request,"oidPeriode");
            String oidnStrategis = FRMQueryString.requestString(request,"oidnStrategis");
            
            String orderMasterMainPeriode = PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_COUNT]+" DESC LIMIT 1";
            Vector masterMainPeriode = PstReklame_master_main_periode.list(0, 0, "", orderMasterMainPeriode);
            if(masterMainPeriode.size()>0){
                Reklame_master_main_periode Reklame_master_main_periode = (Reklame_master_main_periode) masterMainPeriode.get(0);
                //get data oid master
                String masterWhere = PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_JENIS_ID]+"="+oidIklan+" AND "
                        + ""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_LOKASI_ID]+"="+oidnStrategis+" AND "
                        + ""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_OID_MAIN_PERIODE]+"="+Reklame_master_main_periode.getOID();
                Vector getOidMaster = PstIklanMasterMain.list(0, 0, masterWhere, "");
                if(getOidMaster.size()>0){
                    //get data tarif iklan in detail
                    IklanMasterMain entIklanMasterMain = (IklanMasterMain) getOidMaster.get(0);
                    String detailWhere = PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_MAIN_ID]+"="+entIklanMasterMain.getOID()+" AND "
                            + PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_PERIODE_ID]+"="+oidPeriode;
                    Vector getIklanTarif = PstIklanMasterDetail.list(0, 0, detailWhere, "");
                    if(getIklanTarif.size()>0){
                        IklanMasterDetail entIklanMasterDetail = (IklanMasterDetail) getIklanTarif.get(0);
                        pajakIklan = ""+entIklanMasterDetail.getJumlahPajak();
                        JpajakIklan.put(pajakIklan);
                        tarifIklan = ""+entIklanMasterDetail.getTarif();
                        JtarifIklan.put(tarifIklan);
                    }
                }else{
                    JpajakIklan.put(0);
                    JtarifIklan.put(0);
                }
            }
            try {
                Jrespon.put("pajakIklan", JpajakIklan);
                Jrespon.put("tarifIklan",JtarifIklan);
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //===================end get tarif pajak reklame=============================== 
        //=================================hitung jbb==================================
        else if(iCommand == 1048){
            String oidMasterMain = FRMQueryString.requestString(request,"oidMasterMain");
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray JjumlahJbb = new JSONArray();
            double jumlah_jbb=0;
            double jmlAkhir = 0;
            String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
            DecimalFormat rupiah = new DecimalFormat(format);
            //get total bayar
            String whereClause = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMasterMain;
            Vector getTotalBayar = PstReklameSkpdDetail.list(0, 0, whereClause, "");
            if(getTotalBayar.size() >0){
                for (int i = 0; i <= getTotalBayar.size()-1; i++) {
                    ReklameSkpdDetail entReklameSkpdDetail = (ReklameSkpdDetail) getTotalBayar.get(i);
                    jumlah_jbb = jumlah_jbb + entReklameSkpdDetail.getTotal();
                }
            }
            jmlAkhir = (jumlah_jbb*25)/100; 
            try {
                JjumlahJbb.put(rupiah.format(jmlAkhir));
                Jrespon.put("JmlJbbformat", JjumlahJbb);
                Jrespon.put("JmlJbb", Math.ceil(jmlAkhir));
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //==============================end hitung jbb=================================
        //=======================Show table detail=======================//
         else if(iCommand == 1049){
             //format decimal
            String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
            DecimalFormat rupiah = new DecimalFormat(format);
            
            //do get
            String oidTypeShow = FRMQueryString.requestString(request,"oidTypeShow");
            String oidMasterMain = FRMQueryString.requestString(request,"oidMasterMain");
            String KdSkpd = FRMQueryString.requestString(request,"KdSkpd");
            //String useTglPasang = FRMQueryString.requestString(request,"useTglPasang");
            String idPeriod = FRMQueryString.requestString(request,"oidPeriode");
            String durasiNew = FRMQueryString.requestString(request,"durasi");
           
            //============event thought perpanjang==============
            String oidPeriode = FRMQueryString.requestString(request,"UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID]);
            String durasi = FRMQueryString.requestString(request,"UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI]);
            //========end event thought perpanjang==============
            //tanggal proses untuk perpanjang
            String tglProses = FRMQueryString.requestString(request,"UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REG_DATE]);
            //jenis permohonan
            int jnsPermo = FRMQueryString.requestInt(request,"jenispermo");
            
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray Jtable = new JSONArray();
            //total bayar
            double totalBayar = 0;
            double totalByrPerpan = 0;
            double jumlahDenda = 0.0;

            //get table
            String Table = "";
            
            try {
                //get lokasi
                ReklameSkpdMain entLokasi = new ReklameSkpdMain();
                //if(oidTypeShow.equals("show")){
                    Vector getlokasi = PstReklameSkpdMain.list(0, 0, PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+oidMasterMain, "");
                    if(getlokasi.size()>0){
                        entLokasi = (ReklameSkpdMain) getlokasi.get(0);
                    }
                //}

                //hitung denda
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd-MM-yyyy");
                String dateLimit = "";
                Double denda = 0.0;
                if(jnsPermo != AppSetting.JNS_PERMOHONAN_TURUN){
                    if(oidTypeShow.equals("show")){
                        dateLimit = simpleDateFormat.format(entLokasi.getTanggal_selesai_ijin());
                        String[] dateLimitSplit = dateLimit.split("-");
                        String[] tglProsesSplit = tglProses.split("-");
                        //denda = denda_perbln(Integer.valueOf(dateLimitSplit[0]),Integer.valueOf(dateLimitSplit[1]), Integer.valueOf(dateLimitSplit[2]));
                        denda = dendaPasangDulu(Integer.valueOf(tglProsesSplit[2]),Integer.valueOf(tglProsesSplit[1]), Integer.valueOf(tglProsesSplit[0]),dateLimitSplit);
                    }else{
                        if(oidTypeShow.equals("none")){
                            dateLimit = simpleDateFormat.format(entLokasi.getTanggal_selesai_ijin());
                            String[] dateLimitSplit = dateLimit.split("-");
                            String[] tglProsesSplit = tglProses.split("-");
                            //denda = denda_perbln(Integer.valueOf(dateLimitSplit[0]),Integer.valueOf(dateLimitSplit[1]), Integer.valueOf(dateLimitSplit[2]));
                            denda = dendaNormal(Integer.valueOf(tglProsesSplit[2]),Integer.valueOf(tglProsesSplit[1]), Integer.valueOf(tglProsesSplit[0]),dateLimitSplit);
                        }else{
                            ReklameSkpdMain entMain = PstReklameSkpdMain.fetchExc(Long.valueOf(oidMasterMain));
                            dateLimit = simpleDateFormat.format(entMain.getReg_date());
                            String[] dateLimitSplit = dateLimit.split("-");
                            String tglPasang = simpleDateFormat.format(entMain.getTanggal_mulai_ijin());
                            String[] tglPasangSplit = tglPasang.split("-");
                            denda = dendaPasangDulu(Integer.valueOf(tglPasangSplit[0]),Integer.valueOf(tglPasangSplit[1]), Integer.valueOf(tglPasangSplit[2]),dateLimitSplit);
                        }
                    }
                }
                int dendain = (int) Math.round(denda); 

                //header  
                Table +="</br/><hr><table id='dataDetail' border=\"1\" width=\"100%\">\n" +
    "                                                <tr>\n" +
                                                         "<th style=\"display: none\">NO</th>\n" +
    "                                                    <th><center>Rincian</center></th>\n" +
    "                                                    <th><center>Jumlah(Rp)</center></th>\n";
                if(oidTypeShow.equals("show")){
                Table +="                                <th><center>Action</center></th>\n";
                }else if(oidTypeShow.equals("none")){
                    Table +="";
                }else{
                Table +="                                <th><center>Action</center></th>\n";
                }
                 Table +="                               </tr>\n";
               //get rincian
                String whereClause = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMasterMain;
                Vector getDataTable = PstReklameSkpdDetail.list(0, 0, whereClause, "");
                if(getDataTable.size() >0){
                    for (int i = 0; i <= getDataTable.size()-1; i++) {
                        ReklameSkpdDetail entReklameSkpdDetail = (ReklameSkpdDetail) getDataTable.get(i);

                        //rincian
                        DecimalFormat df = new DecimalFormat("#.##");
                        String dataTable = df.format(entReklameSkpdDetail.getPanjang())+" x "+df.format(entReklameSkpdDetail.getLebar())+" x "+entReklameSkpdDetail.getSisi()+" x "+entReklameSkpdDetail.getJumlah()+" x "+entReklameSkpdDetail.getNilai_pajak();
                        String dataTablePerpanjang = df.format(entReklameSkpdDetail.getPanjang())+" x "+df.format(entReklameSkpdDetail.getLebar())+" x "+entReklameSkpdDetail.getSisi()+" x "+entReklameSkpdDetail.getJumlah()+" x ";
                        //get jenis iklan
                        String jnsIklan = "";
                        Vector getJnsIklan = PstRekJenis.list(0, 0, PstRekJenis.fieldNames[PstRekJenis.FLD_REK_JENIS_ID]+"="+entReklameSkpdDetail.getRek_jenis_id(), "");
                        RekJenis entRekJenis = new RekJenis();
                        if (getJnsIklan.size()>0) {
                            entRekJenis = (RekJenis) getJnsIklan.get(0);
                            jnsIklan = entRekJenis.getNama_rek_jenis();
                        }else{jnsIklan = "Data Tidak Relevan";}
                        //============event thought perpanjang==============
                        //-get tarif-
                        double Pa_iklan = 0;
                        String orderMasterMainPeriode = PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_COUNT]+" DESC LIMIT 1";
                        Vector masterMainPeriode = PstReklame_master_main_periode.list(0, 0, "", orderMasterMainPeriode);
                        if(masterMainPeriode.size()>0){
                            Reklame_master_main_periode Reklame_master_main_periode = (Reklame_master_main_periode) masterMainPeriode.get(0);
                            String masterWhere = PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_JENIS_ID]+"="+entRekJenis.getOID()+" AND "
                                    + ""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_LOKASI_ID]+"="+entLokasi.getNilai_strategis()+" AND "
                                    + ""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_OID_MAIN_PERIODE]+"="+Reklame_master_main_periode.getOID();
                            Vector getOidMaster = PstIklanMasterMain.list(0, 0, masterWhere, "");
                            if(getOidMaster.size()>0){
                                //get data tarif iklan in detail
                                IklanMasterMain entIklanMasterMain = (IklanMasterMain) getOidMaster.get(0);
                                String detailWhere = PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_MAIN_ID]+"="+entIklanMasterMain.getOID()+" AND ";
                                        if(!oidTypeShow.equals("show")){
                                            if(oidTypeShow.equals("none")){
                                                detailWhere += PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_PERIODE_ID]+"="+oidPeriode;
                                            }else{
                                                detailWhere += PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_PERIODE_ID]+"="+idPeriod;
                                            }
                                        }else{
                                           detailWhere += PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_PERIODE_ID]+"="+oidPeriode;
                                        }
                                Vector getIklanTarif = PstIklanMasterDetail.list(0, 0, detailWhere, "");
                                if(getIklanTarif.size()>0){
                                    IklanMasterDetail entIklanMasterDetail = (IklanMasterDetail) getIklanTarif.get(0);
                                    if(!oidTypeShow.equals("show")){
                                        if(oidTypeShow.equals("none")){
                                            Pa_iklan = Double.valueOf(durasi) * entIklanMasterDetail.getJumlahPajak();
                                        }else{
                                            Pa_iklan = Double.valueOf(durasiNew) * entIklanMasterDetail.getJumlahPajak();
                                        }
                                    }else{
                                        Pa_iklan = Double.valueOf(durasi) * entIklanMasterDetail.getJumlahPajak();
                                    }
                                    dataTablePerpanjang +=""+Pa_iklan;
                                }
                            }
                        }
                        //========end event thought perpanjang==============
                        totalBayar = totalBayar + entReklameSkpdDetail.getTotal();//get jumlah
                        double jmlhBayarPerRek = entReklameSkpdDetail.getPanjang() * entReklameSkpdDetail.getLebar() * entReklameSkpdDetail.getSisi() * entReklameSkpdDetail.getJumlah() * Pa_iklan;
                        totalByrPerpan = totalByrPerpan + Math.floor(jmlhBayarPerRek);
                        jumlahDenda = totalByrPerpan*denda/100;
                        
                        Table +="                    <tr>\n"
                                                       + "<td style=\"display: none\">"+entReklameSkpdDetail.getOID()+"</td>" +
    "                                                    <td>"+(!oidTypeShow.equals("show") ? (oidTypeShow.equals("none") ? dataTablePerpanjang : dataTable) : dataTable)+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"+jnsIklan+"</td>\n" +
    "                                                    <td style='text-align:right'>"+(!oidTypeShow.equals("show") ? (oidTypeShow.equals("none") ? rupiah.format(Math.floor(jmlhBayarPerRek)): rupiah.format(entReklameSkpdDetail.getTotal())): rupiah.format(entReklameSkpdDetail.getTotal()))+"</td>\n";//total bayar
                if(oidTypeShow.equals("show")){
                    Table +="                            <td><center><button class=\"btn btn-danger btnDeleteDetail\" onclick = 'deleteRow(this)' value="+entReklameSkpdDetail.getOID()+">Delete</button></center></td>\n";
                }else if(oidTypeShow.equals("none")){
                    Table +="";
                }else{
                    Table +="                            <td>"+
                                                            "<center>"+
                                                                "<button type=\"button\" class=\"btn btn-danger btnDeleteDetailRek btn-sm\" id='btnDeleteDetailRek' style='margin: 5px;' value="+entReklameSkpdDetail.getOID()+">Delete</button>"+
//                                                                "<button class=\"btn btn-danger btnDeleteDetailRek btn-sm\" style='margin: 5px;' onclick = 'deleteRow(this)' value="+entReklameSkpdDetail.getOID()+">Delete</button>"+
                                                            "</center>"+
                                                        "</td>\n";
                }
                 Table +="                               </tr>\n";
                    }
                }

                Table +=                            "<tr>\n"
                                                       + "<th style=\"display: none\"></th>" +
    "                                                    <th><center>Jumlah</center></th>\n" +
    "                                                    <th style='text-align:right'>"+(!oidTypeShow.equals("show") ? (oidTypeShow.equals("none") ? rupiah.format(totalByrPerpan): rupiah.format(totalBayar)): rupiah.format(totalBayar))+"</th>";
                if(oidTypeShow.equals("show")){
                Table +=                                  "<th></th>\n";
                }else if(oidTypeShow.equals("none")){
                    Table +="";
                }else{
                Table +=                                  "<th></th>\n";
                }
                Table +=                            "</tr>"+
    "                                               <tr>"+
    "                                                    <th><center>Denda ("+denda+"%)</center></th>\n" +
    "                                                    <th style='text-align:right'>"+rupiah.format(jumlahDenda)+"</th>\n";
                if(oidTypeShow.equals("show")){
                Table +=                                  "<th></th>\n";
                }else if(oidTypeShow.equals("none")){
                    Table +="";
                }else{
                Table +=                                  "<th></th>\n";
                }                                                                                                 
                Table +=  "                          </tr>\n"
                                                     + "</table>"
                                                    + "<input type=\"hidden\" value='"+(!oidTypeShow.equals("show") ? (oidTypeShow.equals("none") ? Math.ceil(totalByrPerpan): Math.ceil(totalBayar)): Math.ceil(totalBayar))+"' id='Jmlh_Bayar_reklame' name='Jmlh_Bayar_reklame'>"
                                                    + "<input type=\"hidden\" value='"+denda+"' id='besarDendaReklame' name='besarDendaReklame'>"
                                                    + "<input type=\"hidden\" value='"+dendain+"' id='"+FrmReklamedenda.fieldNames[FrmReklamedenda.FRM_FIELD_BESAR_DENDA]+"' name='"+FrmReklamedenda.fieldNames[FrmReklamedenda.FRM_FIELD_BESAR_DENDA]+"'>"
                                                    + "<input type=\"hidden\" value='"+Math.ceil(jumlahDenda)+"' id='"+FrmReklamedenda.fieldNames[FrmReklamedenda.FRM_FIELD_JUMLAH_DENDA]+"' name='"+FrmReklamedenda.fieldNames[FrmReklamedenda.FRM_FIELD_JUMLAH_DENDA]+"'>"
                                                    + "<br>";
            } catch (Exception e) {
                Table = e.getMessage();
            }
            
            try {
                Jtable.put(Table);
                Jrespon.put("TblDetail", Jtable);
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //===================end Show table detail=======================//
        //======================find kode skpd and show table==================
        else if(iCommand == 1133){
            String KdSkpd = FRMQueryString.requestString(request,"KdSkpd");
            String oidBadan = FRMQueryString.requestString(request,"oid_badan");//get oid badan
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray Jstatus = new JSONArray();
            JSONArray JoidMasterMain = new JSONArray();
            JSONArray JNStategis = new JSONArray();
            JSONArray Jmassage = new JSONArray();
            
            String Status = "";
            String oidMasterMain = "";
            String NStrategis = "";
            String aksi = "0";
            
            String wrGetData =  "("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+" = "+KdSkpd+" "+
                                " OR "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" = "+KdSkpd+" ) "+
                                " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]+"="+oidBadan+"";
                                //" AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=1";
            String wrOrderBY = ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+".`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+"` DESC LIMIT 1";
            Vector getOidMMain = PstReklameSkpdMain.list(0, 0, wrGetData, wrOrderBY);
            //mencari tagihan berdasarkan No. Wajip pajak
            if (getOidMMain.size()>0) {
                ReklameSkpdMain entReklameSkpdMain = (ReklameSkpdMain) getOidMMain.get(0);
                //cek apakah reklame berstatus turun, turun kode 3
                if(entReklameSkpdMain.getStatus() != 3){
                    //cek apakah tagihan sudah di bayar
                    String wrCekPembayaran = PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+entReklameSkpdMain.getKode_skpd();
                    Vector cekPembayaran = PstPaymentPhrforOpenPhr.list(0, 0, wrCekPembayaran, "");
                    
                    String wrGetDataMain =  "("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+" = "+KdSkpd+" "+
                            " OR "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" = "+KdSkpd+" ) "+
                            " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]+"="+oidBadan+""+
                            " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=1";
                    String wrOrderBYMain = ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+".`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+"` DESC LIMIT 1";
                    Vector getOidMMainMain = PstReklameSkpdMain.list(0, 0, wrGetDataMain, wrOrderBYMain);

                    if (getOidMMainMain.size()>0) {
                        ReklameSkpdMain entReklameSkpdMainMain = (ReklameSkpdMain) getOidMMainMain.get(0);
                        oidMasterMain = ""+entReklameSkpdMainMain.getOID();
                        NStrategis = ""+entReklameSkpdMainMain.getNilai_strategis();
                        if(cekPembayaran.size() > 0){
                            Status = ""+cmd_response.SUCCES;
                            Jmassage.put("Tagihan Ditemukan,success");
                        }else{
                            Status = ""+cmd_response.FAILED;
                            Jmassage.put("Ada Tagihan Yang Belum Di Bayar,error");
                        }
                    }
                    
                }else{
                    aksi = "1";
                    Status = ""+cmd_response.FAILED;
                    Jmassage.put("Tagihan Tersebut Berstatus Turun,error");
                }
            }else{
                aksi = "1";
                Status = ""+cmd_response.FAILED;
                Jmassage.put("Tagihan Tidak Ada,error");
            }
            
            JNStategis.put(NStrategis);
            Jstatus.put(Status);
            JoidMasterMain.put(oidMasterMain);
            
             try {
                Jrespon.put("status", Jstatus);
                Jrespon.put("message", Jmassage);
                Jrespon.put("NStrategis", JNStategis);
                Jrespon.put("OidMasterMain",JoidMasterMain);
                Jrespon.put("aksi",aksi);
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //==================end find kode skpd and show table==================
        //======================perpanjang detail Reklame==================
        else if(iCommand == 1441){
            String ActUSer = FRMQueryString.requestString(request,"ActUSer");
            int jenispermo = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_JENIS_PERMOHONAN]);
            String DtUser[] = ActUSer.split(",");//get user action
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray Jstatus = new JSONArray();
            JSONArray Jerror = new JSONArray();
            
            String Status = "";
            String Error = "";
            String dataHtml = "";
            int iErrCode = FRMMessage.NONE;
            CtrlESPTPD ctrlESPTPD = new CtrlESPTPD(request);
            CtrlESPTPD ctrlESPTPDJbb = new CtrlESPTPD(request);
            CtrlESPTPD ctrlESPTPDDenda = new CtrlESPTPD(request);
            
            try {
                int chNoReg = FRMQueryString.requestInt(request,"UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_REGISTER]);
                //chek No register sudah ada atau belum
                //chek apakah jenisnya turun
                if(chkNoreg(chNoReg) || jenispermo == AppSetting.JNS_PERMOHONAN_TURUN){
                    String dataSave = FRMQueryString.requestString(request,"dataSave");//odi master detail 
                    ReklameSkpdMain UpReklameSkpdMain = new ReklameSkpdMain();
                    CtrlReklameSkpdMain ctrlReklameSkpdMain = new CtrlReklameSkpdMain(request);
                    PelaporanPajakHandler pelaporan = new PelaporanPajakHandler();
                    ESPTPD listprint = new ESPTPD();

                    double besarDendad = FRMQueryString.requestDouble(request,"besarDendaReklame");
                    String oidMain = FRMQueryString.requestString(request,"oidMMain");//kode Skpd Main
                    String oldKdSkpd = FRMQueryString.requestString(request,"frmKodeSkpd");//kode Skpd
                    String oidBadan = FRMQueryString.requestString(request,"oid_badan");//get oid badan
                    String N_Strategis = FRMQueryString.requestString(request,"NStrategis");//get nilai Strategis
                    String Up_jnsPermo = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_JENIS_PERMOHONAN]);
                    String Up_durasi = FRMQueryString.requestString(request,"UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI]);
                    String Up_jsnPeriode = FRMQueryString.requestString(request,"UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID]);
                    String Up_tglAwal = FRMQueryString.requestString(request,"UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN]);
                    String Up_tglAkhir = FRMQueryString.requestString(request,"UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN]);
                    String Up_tglProses = FRMQueryString.requestString(request,"UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REG_DATE]);
                    String Up_NamaPemo = FRMQueryString.requestString(request,"UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NAMA_PEMOHON]);
                    String Up_AlamatPemo = FRMQueryString.requestString(request,"UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ALAMAT_PEMOHON]);

                    //parse
                    DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
                    Date CstartDate = new Date();
                    Date dtend = new Date();
                    Date TglProses = new Date();
                    try {
                        CstartDate = format.parse(Up_tglAwal);
                        dtend = format.parse(Up_tglAkhir);
                        TglProses = format.parse(Up_tglProses);
                    } catch (ParseException exx) {
                        Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, exx);
                        Status =""+cmd_response.FAILED;
                        Error += ""+exx+",";
                    }

                    //reg date and edit date
                    DateFormat df = new SimpleDateFormat("dd-MM-yy HH:mm:ss");
                    Date dateobj = new java.util.Date();
                    UpReklameSkpdMain.setReg_date(TglProses);
                    UpReklameSkpdMain.setEdit_date(dateobj);
                    //set to getset
                    UpReklameSkpdMain.setJenis_permohonan(Integer.valueOf(Up_jnsPermo));
                    UpReklameSkpdMain.setDurasi(Integer.valueOf(Up_durasi));
                    UpReklameSkpdMain.setRek_periode_id(Long.valueOf(Up_jsnPeriode));
                    UpReklameSkpdMain.setBadan_id(Long.valueOf(oidBadan));
                    UpReklameSkpdMain.setNilai_strategis(Integer.valueOf(N_Strategis));
                    UpReklameSkpdMain.setOID(Long.valueOf(oidMain));
                    UpReklameSkpdMain.setTanggal_mulai_ijin(CstartDate);
                    UpReklameSkpdMain.setTanggal_selesai_ijin(dtend);
                    UpReklameSkpdMain.setNomer_register(chNoReg);
                    UpReklameSkpdMain.setId_skpd_parent(Long.valueOf(oidMain));
                    UpReklameSkpdMain.setNamaPemohon(Up_NamaPemo);
                    UpReklameSkpdMain.setAlamatPemohon(Up_AlamatPemo);
                    try {
                        //create new no 
                        generateOidSkpd(UpReklameSkpdMain, ctrlReklameSkpdMain, request, oldKdSkpd,ActUSer);
                    } catch (JSONException ex) {
                        Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                        Status =""+cmd_response.FAILED;
                        Error = ""+ex+",";
                    }
                    if(UpReklameSkpdMain.getOID() !=0 ){//create new detail
                        String[] oidrekSkpd = dataSave.split(","); 
                        long OidDetail = 0;
                        for (int i = 0; i <=oidrekSkpd.length-1; i++) {
                            try {
                                //get old data
                                ReklameSkpdMain oldReklameSkpdMain = new ReklameSkpdMain();
                                String whereClause = "("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"="+oldKdSkpd+" "
                                        + "OR "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+oldKdSkpd+" )"
                                        + "AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]+"="+oidBadan;
                                Vector getOldData = PstReklameSkpdMain.list(0, 0, whereClause, "");
                                if(getOldData.size()>0){
                                    oldReklameSkpdMain = (ReklameSkpdMain) getOldData.get(0);
                                }
                                OidDetail = newMasterMainDetail(UpReklameSkpdMain, oidrekSkpd[i],Long.valueOf(oidMain));
                            } catch (Exception e) {
                                Status =""+cmd_response.FAILED;
                                Error = ""+e+",";
                            }
                        }
                        if (OidDetail != 0) {
                            try {
                                //save to table sptpd
                                iErrCode = pelaporan.generateOid(request, response, Command.SAVE, 0, ctrlESPTPD,DtUser[0],DtUser[1],listprint);
                                PstReklameSkpdMain.updateSkpd(UpReklameSkpdMain.getOID(), ctrlESPTPD.getStatus());

                                //insert jbb
                                iErrCode = pelaporan.generateOidJbbReklame(request, response, Command.SAVE, 0, ctrlESPTPDJbb,DtUser[0],DtUser[1],listprint);//inser skpdkb
                                Reklame_jbb entReklame_jbb = new Reklame_jbb();
                                entReklame_jbb.setSkpd_main_id(UpReklameSkpdMain.getOID());
                                entReklame_jbb.setJbb_setor(Double.valueOf(0));
                                entReklame_jbb.setKode_skpd(ctrlESPTPDJbb.getStatus());
                                //set date
                                Date dateNow = new Date();
                                entReklame_jbb.setJbb_tgl_setor(dateNow);
                                PstReklame_jbb.insertExc(entReklame_jbb);

                                //inser denda
                                iErrCode = pelaporan.generateOidDendaReklame(request, response, Command.SAVE, 0, ctrlESPTPDDenda,DtUser[0],DtUser[1],listprint);//inser skpdkb
                                Reklamedenda entReklamedenda = new Reklamedenda();
                                String jumlahDenda = FRMQueryString.requestString(request,FrmReklamedenda.fieldNames[FrmReklamedenda.FRM_FIELD_JUMLAH_DENDA]);
                                int besarDenda = (int) besarDendad;
                                entReklamedenda.setSkpd_main_id(UpReklameSkpdMain.getOID());
                                entReklamedenda.setBesar_denda(Integer.valueOf(besarDenda));
                                entReklamedenda.setJumlah_denda(Double.valueOf(jumlahDenda));
                                entReklamedenda.setKode_skpd(ctrlESPTPDDenda.getStatus());
                                PstReklamedenda.insertExc(entReklamedenda);

                            } catch (JSONException ex) {
                                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                            }
                        }else{
                            dataHtml = "Gagal Buat Detail";
                            Status = ""+cmd_response.FAILED;
                        }
                        if(jenispermo == AppSetting.JNS_PERMOHONAN_TURUN){
                            dataHtml = "Berhasil Di Turunkan";
                        }else{
                            dataHtml = "Berhasil Di Perpanjang";
                        }
                    }else{
                        dataHtml = "Gagal Buat Detail";
                        Status = ""+cmd_response.FAILED;
                    }
                }else{
                    dataHtml = "Kode Register Sudah Ada";
                    Status = ""+cmd_response.FAILED;
                }
            } catch (Exception e) {
                Status =""+cmd_response.FAILED;
                dataHtml = ""+e+",";
            }
            
            //respon
            Jstatus.put(Status);
            Jerror.put(Error);
            try {
                Jrespon.put("dataHtml", dataHtml);
                Jrespon.put("Status", Jstatus);
                Jrespon.put("respon", Jstatus);
                Jrespon.put("noSptpd", ctrlESPTPD.getStatus());
            } catch (JSONException ex) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //==================end perpanjang detail==================
        //======================find kode skpd skpd to tutup ==================
        else if(iCommand == 1134){
            String KdSkpd = FRMQueryString.requestString(request,"KdSkpd");
            String oidBadan = FRMQueryString.requestString(request,"oid_badan");//get oid badan
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray Jstatus = new JSONArray();
            JSONArray JoidMasterMain = new JSONArray();
            JSONArray JNStategis = new JSONArray();
            JSONArray Jmassage = new JSONArray();
            
            String Status = "";
            String oidMasterMain = "";
            String NStrategis = "";
            
            String wrGetData =  "("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+" = "+KdSkpd+" "+
                                " OR "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" = "+KdSkpd+" ) "+
                                " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]+"="+oidBadan+""+
                                " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"!=1";
            
            String wrOrderBY = ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+".`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` DESC LIMIT 1";
            Vector getOidMMain = PstReklameSkpdMain.list(0, 0, wrGetData, wrOrderBY);
            
            if (getOidMMain.size()>0) {
                ReklameSkpdMain entReklameSkpdMain = (ReklameSkpdMain) getOidMMain.get(0);
                if(entReklameSkpdMain.getStatus() != 3){
                    //cek sudah bayar
                    String wrCekPembayaran = PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_NOID]+"="+entReklameSkpdMain.getKode_skpd();
                    Vector cekPembayaran = PstPaymentPhrforOpenPhr.list(0, 0, wrCekPembayaran, "");
                    if(cekPembayaran.size() > 0){
                        oidMasterMain = ""+entReklameSkpdMain.getOID();
                        NStrategis = ""+entReklameSkpdMain.getNilai_strategis();
                        Status = ""+cmd_response.SUCCES;
                        Jmassage.put("Tagihan Ditemukan,success");
                    }else{
                        Status = ""+cmd_response.FAILED;
                        Jmassage.put("Pastikan Tagihan Tersebut Sudah Di Bayar,error");
                    }
                }else{
                    Status = ""+cmd_response.FAILED;
                    Jmassage.put("Tagihan Sudah Berstatus Turun,error");
                }
            }else{
                Status = ""+cmd_response.FAILED;
                Jmassage.put("Tagihan Tidak Ada,error");
            }
            
            JNStategis.put(NStrategis);
            Jstatus.put(Status);
            JoidMasterMain.put(oidMasterMain);
            
             try {
                Jrespon.put("status", Jstatus);
                Jrespon.put("message", Jmassage);
                Jrespon.put("NStrategis", JNStategis);
                Jrespon.put("OidMasterMain",JoidMasterMain);
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //==================end find kode skpd to tutup ==================
        //======================find kode skpd make skpdkb ==================
        else if(iCommand == 1135){
            String KdSkpd = FRMQueryString.requestString(request,"KdSkpd");
            String oidBadan = FRMQueryString.requestString(request,"oid_badan");//get oid badan
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray Jstatus = new JSONArray();
            JSONArray JoidMasterMain = new JSONArray();
            JSONArray JNStategis = new JSONArray();
            JSONArray Jmassage = new JSONArray();
            
            String Status = "";
            String oidMasterMain = "";
            String NStrategis = "";
            
            String wrGetData =  "("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+" = "+KdSkpd+" "+
                                " OR "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" = "+KdSkpd+" ) "+
                                " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]+"="+oidBadan;
            String wrOrderBY = ""+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+".`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` DESC LIMIT 1";
            Vector getOidMMain = PstReklameSkpdMain.list(0, 0, wrGetData, wrOrderBY);
            
            if (getOidMMain.size()>0) {
                ReklameSkpdMain entReklameSkpdMain = (ReklameSkpdMain) getOidMMain.get(0);
                if(entReklameSkpdMain.getStatus() != 3){
                    oidMasterMain = ""+entReklameSkpdMain.getOID();
                    NStrategis = ""+entReklameSkpdMain.getNilai_strategis();
                    Status = ""+cmd_response.SUCCES;
                    Jmassage.put("Tagihan Ditemukan,success");
                }else{
                    Status = ""+cmd_response.FAILED;
                    Jmassage.put("Tagihan Tagihan Berstatus Turun,error");
                }
            }else{
                Status = ""+cmd_response.FAILED;
                Jmassage.put("Tagihan Tidak Ada,error");
            }
            
            JNStategis.put(NStrategis);
            Jstatus.put(Status);
            JoidMasterMain.put(oidMasterMain);
            
             try {
                Jrespon.put("status", Jstatus);
                Jrespon.put("message", Jmassage);
                Jrespon.put("NStrategis", JNStategis);
                Jrespon.put("OidMasterMain",JoidMasterMain);
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //==================end find kode make skpdkb ==================
        //================== detail skpt tutup reklame ===================
        else if(iCommand == 1347){
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray Jstatus = new JSONArray();
            JSONArray Jmassage = new JSONArray();
            String dataTableDetail = "";
            double jumlah = 0.0;
            
            String pattern = "###,###.###";
            DecimalFormat rupiah = new DecimalFormat(pattern);
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");  

            String skpdMainTurun = FRMQueryString.requestString(request,"skpdMainTurun");
            
            //get rekalme main
            String wrReklameMain = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+skpdMainTurun+"";
            Vector dataReklameMain = PstReklameSkpdMain.listJoinPeriode(0, 0, wrReklameMain, "");
            HashMap<String,String> getReklameMain = new HashMap<String,String>();
            if(dataReklameMain.size()>0){
                for (int i = 0; i < dataReklameMain.size(); i++) {
                    getReklameMain = (HashMap) dataReklameMain.get(i);
                    try {
                        Date dateMulaiParse = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").parse(getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]));
                        Date dateSelesaiParse = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").parse(getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]));
                        String tglMulai = formatter.format(dateMulaiParse);
                        String tglSelesai = formatter.format(dateSelesaiParse);
                        String statusRek = "-";
                        if(getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]).equals("3")){
                            statusRek = "Turun";
                        }
                        
                        dataTableDetail +="<br><div style=\"margin-left: 60px\">\n" +
"                                         <div>Lamanya :  "+getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI])+" "+getReklameMain.get(PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE])+"</div>\n" +
"                                         <div>TMT     :  "+tglMulai+" Sampai "+tglSelesai+"</div>\n" +
"                                         <div>Lokasi  :  "+getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_LOKASI])+"</div>\n" +
"                                         <div>Bunyi   :  "+getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI])+"</div>\n" +
"                                         <div>Status   :  "+statusRek+"</div>\n" +
"                                      </div><br>";
                    } catch (Exception e) {
                        System.out.println("com.dimata.wpupload.ajax.PelaporanPajakHandler.processRequest "+e.getMessage());
                    }
                   
                }
            }
            
            if(!skpdMainTurun.equals("")){
                //get detail reklame
                String wrReklameDetail = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+skpdMainTurun+"";
                Vector dataReklameDetail =  PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrReklameDetail, "");
                dataTableDetail += "<table width=\"100%\" border=\"1\">\n" +
"                                   <tr>\n" +
"                                       <td><center>No</center></td>\n" +
"                                       <td width=\"70%\"><center>Rincian</center></td>\n" +
"                                       <td><center>Jumlah</center></td>\n"+
                                    " </tr>\n";
                if(dataReklameDetail.size()>0){
                    int no = 1;
                    for (int i = 0; i < dataReklameDetail.size(); i++) {
                        HashMap<String,String> hashReklameDetail = (HashMap) dataReklameDetail.get(i);
                        String RincianReklame = hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG])+" x "+
                                                hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR])+"m x "+
                                                hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI])+" x "+
                                                hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH])+" x "+
                                                rupiah.format(Double.valueOf(hashReklameDetail.get(""+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_NILAI_PAJAK])))+" &nbsp &nbsp"+
                                                hashReklameDetail.get(PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS])+"";
                        dataTableDetail += "<tr>\n" +
        "                                       <td><center>"+no+"</center></td>\n" +
        "                                       <td width=\"70%\">"+RincianReklame+"</td>\n" +
        "                                       <td><center>"+rupiah.format(Double.valueOf(hashReklameDetail.get(""+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_TOTAL])))+"</center></td>\n"+
        "                                 </tr>\n";
                        no++;
                        jumlah += Double.valueOf(hashReklameDetail.get(""+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_TOTAL]));
                    }
                }else{
                }
                dataTableDetail +="<tr>"
                        + "         <td colspan='2'><center>Jumlah</center></td>"
                        + "         <td><center>"+rupiah.format(jumlah)+"</center></td>"
                        + "        </tr>"
                        + "</table>";
                
                if(getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]).equals("3")){
                    dataTableDetail +="<br><button type=\"button\" class=\"btn btn-success pull-right btnToNormal\" id='btnToNormal'>Ubah Ke Normal</button>";
                }else{
                    dataTableDetail +="<br><button type=\"button\" class=\"btn btn-success pull-right btnToTurun\" id='btnToTurun'>Ubah Ke Turun</button>";
                }
                
                Jstatus.put(cmd_response.SUCCES);
                Jmassage.put("Tagihan Ditemukan,success");
            }
            
            try {
                Jrespon.put("status", Jstatus);
                Jrespon.put("message", Jmassage);
                Jrespon.put("dataRespon", dataTableDetail);
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //================== End detail skpt tutup reklame ===================
        //======================from perpanjang================================
        else if(iCommand == 1344){
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray Jfrom = new JSONArray();
            
            String KdSkpd = FRMQueryString.requestString(request,"KdSkpd");
            String oidMMain = FRMQueryString.requestString(request,"oidMMain");
            int jenisPermohonan = FRMQueryString.requestInt(request,"jnspermohonan");
            
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");  
            
            Date nowDate = new Date();
            String nowDates = formatter.format(nowDate);
            
            try {
                ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();
                if(!oidMMain.equals("")){
                    entReklameSkpdMain = PstReklameSkpdMain.fetchExc(Long.valueOf(oidMMain));
                }
                //form update tanggal 
                Vector periode_key = new Vector(1,1);
                Vector periode_value = new Vector(1,1);
                periode_key.add("");
                periode_value.add("--- Tampil Semua ---");
                Vector getPeriod = PstRekPeriode.list(0, 0, "", "");
                for (int i = 0; i <=getPeriod.size()-1; i++) {
                    RekPeriode entRekPeriode = (RekPeriode) getPeriod.get(i);  
                    periode_key.add(""+entRekPeriode.getOID());
                    periode_value.add(""+entRekPeriode.getName_rek_periode());
                }
                
                //get no reg
                long noRegnew = 0;
                int year = Calendar.getInstance().get(Calendar.YEAR);
                ReklameSkpdMain reeEntReklameSkpdMain = new ReklameSkpdMain();
                String wrClause = "YEAR("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_EDIT_DATE]+") = "+year;
                String order2 = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+" DESC LIMIT 1";
                Vector nomerPajak = PstReklameSkpdMain.list(0, 0, wrClause, order2);
                if(nomerPajak.size()>0){
                    reeEntReklameSkpdMain = (ReklameSkpdMain) nomerPajak.get(0);
                    noRegnew = reeEntReklameSkpdMain.getNomer_register()+1;
                }else{
                    noRegnew = 1;
                }
                
                String formUpdate = "";
                String namapemohon = "";
                String alamatpemohon = "";
                
                //get rekalme main
                String wrReklameMain = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"="+entReklameSkpdMain.getKode_skpd()+"";
                Vector dataReklameMain = PstReklameSkpdMain.listJoinPeriode(0, 0, wrReklameMain, "");
                HashMap<String,String> getReklameMain = new HashMap<String,String>();
                if(dataReklameMain.size()>0){
                    for (int i = 0; i < dataReklameMain.size(); i++) {
                        getReklameMain = (HashMap) dataReklameMain.get(i);
                        namapemohon = ""+getReklameMain.get("NAMAPEMOHON");
                        alamatpemohon = ""+getReklameMain.get("ALAMATPEMOHON");
                        try {
                            Date dateMulaiParse = new SimpleDateFormat("yyyy-MM-dd").parse(getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]));
                            Date dateSelesaiParse = new SimpleDateFormat("yyyy-MM-dd").parse(getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]));
                            String tglMulai = formatter.format(dateMulaiParse);
                            String tglSelesai = formatter.format(dateSelesaiParse);
                            String statusRek = "-";
                            if(getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]).equals("3")){
                                statusRek = "Turun";
                            }
                            formUpdate += "<hr>";
                            formUpdate +=   "<div class=\"mb-12 row mt-4\">\n" +
                                                "<div class=\"col-sm-3\">\n" +
                                                    "Lamanya\n" +
                                                "</div>\n" +
                                                "<div class=\"col-sm-8\">\n" +
                                                    getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI])+" "+getReklameMain.get(PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE])+
                                                "</div>\n" +
                                            "</div> ";
                            formUpdate +=   "<div class=\"mb-12 row mt-4\">\n" +
                                                "<div class=\"col-sm-3\">\n" +
                                                    "Masa Pajak Lama\n" +
                                                "</div>\n" +
                                                "<div class=\"col-sm-8\">\n" +
                                                    tglMulai+"  Sampai  "+tglSelesai+
                                                "</div>\n" +
                                            "</div> ";
                            formUpdate +=   "<div class=\"mb-12 row mt-4\">\n" +
                                                "<div class=\"col-sm-3\">\n" +
                                                    "Lokasi\n" +
                                                "</div>\n" +
                                                "<div class=\"col-sm-8\">\n" +
                                                    getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_LOKASI])+
                                                "</div>\n" +
                                            "</div> ";
                            formUpdate +=   "<div class=\"mb-12 row mt-4\">\n" +
                                                "<div class=\"col-sm-3\">\n" +
                                                    "Bunyi\n" +
                                                "</div>\n" +
                                                "<div class=\"col-sm-8\">\n" +
                                                    getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI])+
                                                "</div>\n" +
                                            "</div> ";
                            formUpdate += "<hr>";
                        } catch (Exception e) {
                            System.out.println("com.dimata.wpupload.ajax.PelaporanPajakHandler.processRequest "+e.getMessage());
                        }

                    }
                }
                formUpdate +=   "<div class=\"mb-12 row mt-4\">\n" +
                                    "<div class=\"col-sm-3\">\n" +
                                        "Durasi\n" +
                                    "</div>\n" +
                                    "<div class=\"col-sm-3\">\n" +
                                        "<input onkeyup=\"cout_tlg_ijin_update()\" type=\"text\" id='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI]+"' name='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI]+"' class='form-control form-control-sm' required=\"required\" value='"+getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI])+"' readonly=\"readonly\">\n" +
                                        "<input value='"+oidMMain+"' type=\"hidden\" id='SKPD_MAIN_PARENT' name='SKPD_MAIN_PARENT' class='SKPD_MAIN_PARENT' required=\"required\">\n" +
                                        "<input value='"+entReklameSkpdMain.getRek_periode_id()+"' type=\"hidden\" id='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID]+"' name='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID]+"' class='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID]+"' required=\"required\">\n" +
                                    "</div>\n" +
                                    "<div class=\"col-sm-5\">\n" +
                                        ControlCombo.drawBootsratap("", "",""+entReklameSkpdMain.getRek_periode_id(), periode_key, periode_value, "onchange='cout_tlg_ijin_update()' id='' required='required' disabled", "form-control form-control-sm period")+
                                    "</div>\n" +
                                "</div> ";
                formUpdate +=   "<div class=\"mb-12 row mt-4\">\n" +
                                    "<div class=\"col-sm-3\">\n" +
                                        "Masa Pajak\n" +
                                    "</div>\n" +
                                    "<div class=\"col-sm-4\">\n" +
                                        "<input type=\"date\" id='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN]+"' name='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN]+"' class=\"form-control form-control-sm\" required=\"required\" readonly=\"readonly\">\n" +
                                    "</div>\n" +
                                    "<small>s/d</small>"+
                                    "<div class=\"col-sm-4\">\n" +
                                        "<input type=\"date\" id='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN]+"' name='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN]+"' class=\"form-control form-control-sm\" required=\"required\" readonly=\"readonly\">\n" +
                                    "</div>\n" +
                                "</div>";
                if(jenisPermohonan != AppSetting.JNS_PERMOHONAN_TURUN){
                formUpdate +=   "<div class=\"mb-12 row mt-4\">\n" +
                                    "<div class=\"col-sm-3\">\n" +
                                        "Nama Pemohon\n" +
                                    "</div>\n" +
                                    "<div class=\"col-sm-8\">\n" +
                                        "<input type=\"text\" id='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NAMA_PEMOHON]+"' name='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NAMA_PEMOHON]+"' class=\"form-control form-control-sm\" required=\"required\" value='"+namapemohon+"'>\n" +
                                    "</div>\n" +
                                "</div>";
                formUpdate +=   "<div class=\"mb-12 row mt-4\">\n" +
                                    "<div class=\"col-sm-3\">\n" +
                                        "Alamat Pemohon\n" +
                                    "</div>\n" +
                                    "<div class=\"col-sm-8\">\n" +
                                        "<input type=\"text\" id='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ALAMAT_PEMOHON]+"' name='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ALAMAT_PEMOHON]+"' class=\"form-control form-control-sm\" required=\"required\" value='"+alamatpemohon+"'>\n" +
                                    "</div>\n" +
                                "</div>";
                }
                formUpdate +=   "<div class=\"mb-12 row mt-4\">\n" +
                                    "<div class=\"col-sm-3\">\n" +
                                        "Tanggal Proses\n" +
                                    "</div>\n" +
                                    "<div class=\"col-sm-8\">\n" +
                                        "<input type=\"date\" id='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REG_DATE]+"' name='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REG_DATE]+"' class=\"form-control form-control-sm\" required=\"required\" value='"+nowDates+"'>\n" +
                                    "</div>\n" +
                                "</div>";
                
                
                if(jenisPermohonan != AppSetting.JNS_PERMOHONAN_TURUN){
                formUpdate +=   "<div class=\"mb-12 row mt-4\">\n" +
                                    "<div class=\"col-sm-3\">\n" +
                                        "No Register\n" +
                                    "</div>\n" +
                                    "<div class=\"col-sm-8\">\n" +
                                        "<input type=\"text\" id='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_REGISTER]+"' name='UPDATE_"+FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_REGISTER]+"' class=\"form-control form-control-sm\" required=\"required\" value='"+noRegnew+"'>\n" +
                                    "</div>\n" +
                                "</div>";
                }
                
                try {
                    Jfrom.put(formUpdate);
                    Jrespon.put("TblDetail", Jfrom);
                } catch (JSONException ex) {
                    Jrespon.put("Status", ex.getMessage());
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (Exception e) {
                try {
                    Jrespon.put("Status", e.getMessage());
                } catch (JSONException ex) {
                    Logger.getLogger(PelaporanPajakReklame.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            
            response.getWriter().print(Jrespon);
        }
        //==================end from perpanjang================================
        //================== meruba reklame menjadi turun ===================== 
        else if(iCommand == 1348){
            String skpdMainoid = FRMQueryString.requestString(request,"skpdMainoid");
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray Jstatus = new JSONArray();
            JSONArray Jmassage = new JSONArray();
            
            try {
                long status = updateStatusReklame(skpdMainoid,"3");
                if(status !=0){
                    Jstatus.put(cmd_response.SUCCES);
                    Jmassage.put("Berhasil Merubah Menjadi Turun,success");
                }else{
                    Jstatus.put(cmd_response.FAILED);
                    Jmassage.put("Gagal Merubah Menjadi Turun,error");
                }
                Jrespon.put("status", Jstatus);
                Jrespon.put("message", Jmassage);
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //=============== end meruba reklame menjadi turun ====================
        //================== meruba reklame menjadi Normal ===================== 
        else if(iCommand == 1349){
            String skpdMainoid = FRMQueryString.requestString(request,"skpdMainoid");
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray Jstatus = new JSONArray();
            JSONArray Jmassage = new JSONArray();
            
            try {
                long status = updateStatusReklame(skpdMainoid,"0");
                if(status !=0){
                    Jstatus.put(cmd_response.SUCCES);
                    Jmassage.put("Berhasil Merubah Menjadi Normal,success");
                }else{
                    Jstatus.put(cmd_response.FAILED);
                    Jmassage.put("Gagal Merubah Menjadi Normal,error");
                }
                Jrespon.put("status", Jstatus);
                Jrespon.put("message", Jmassage);
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //=============== end meruba reklame menjadi Normal ====================
        //================== detail skpdkb reklame ===================
        else if(iCommand == 1351){
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray Jstatus = new JSONArray();
            JSONArray Jmassage = new JSONArray();
            String dataTableDetail = "";
            double jumlahTarifLama = 0.0;
            double jumlahTarifBaru = 0.0;
            double jumlahKurangBayar = 0.0;
            
            String pattern = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
            DecimalFormat rupiah = new DecimalFormat(pattern);
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat formatter2 = new SimpleDateFormat("yyyy-MM-dd");

            String skpdMainTurun = FRMQueryString.requestString(request,"skpdMainTurun");
            String KdSkpd = FRMQueryString.requestString(request,"KdSkpd");
            String badanId = FRMQueryString.requestString(request,"badanId");
            
            //get jbb
            Double Jbb = 0.0;
//            String wrGetJbb = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+KdSkpd+" AND"+
//                             " "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]+"="+badanId+"";
//            String orderByJbb = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+" ASC LIMIT 1";
//            Vector dataJbbMain = PstReklameSkpdMain.list(0, 0, wrGetJbb, orderByJbb);
//            if(dataJbbMain.size()>0){
//                ReklameSkpdMain entReklameSkpdMain = (ReklameSkpdMain) dataJbbMain.get(0);
                String getJbb = PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID]+"="+skpdMainTurun+"";//entReklameSkpdMain.getOID()+"";
                Vector getDataJbb = PstReklame_jbb.list(0, 0, getJbb, "");
                if(getDataJbb.size()>0){
                    Reklame_jbb entReklame_jbb = (Reklame_jbb) getDataJbb.get(0);
                    Jbb = entReklame_jbb.getJbb_setor();
                }
            //}
            try {
                Double denda = 0.0;
                Reklamedenda entReklamedenda = new Reklamedenda();
                String wrGetDenda = PstReklamedenda.fieldNames[PstReklamedenda.FLD_SKPD_MAIN_ID]+"="+skpdMainTurun+"";
                Vector getDataDenda = PstReklamedenda.list(0, 0, wrGetDenda, "");
                if(getDataDenda.size()>0){
                    entReklamedenda = (Reklamedenda) getDataDenda.get(0);
                    denda = entReklamedenda.getJumlah_denda();
                }

                //get rekalme main
                String wrReklameMain = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+skpdMainTurun+"";
                Vector dataReklameMain = PstReklameSkpdMain.listJoinPeriode(0, 0, wrReklameMain, "");
                HashMap<String,String> getReklameMain = new HashMap<String,String>();
                String kdStrategis = "";
                String kdPeriode = "";
                String durasiReklame= "";
                if(dataReklameMain.size()>0){
                    getReklameMain = (HashMap) dataReklameMain.get(0);
                    kdStrategis = getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NILAI_STRATEGIS]);
                    kdPeriode = getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REK_PERIODE_ID]);
                    durasiReklame = getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI]);
                    try {
                        Date dateMulaiParse = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").parse(getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]));
                        Date dateSelesaiParse = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss").parse(getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]));
                        String tglMulai = formatter.format(dateMulaiParse);
                        String tglSelesai = formatter.format(dateSelesaiParse);
                        String statusRek = "-";
                        if(getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]).equals("3")){
                            statusRek = "Turun";
                        }else{
                            Reklamepermohonan entReklamepermohonan = PstReklamepermohonan.fetchExc(Long.valueOf(""+getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN])));
                            statusRek = entReklamepermohonan.getJenis_permohonan();
                        }

                        dataTableDetail +="<br><div style=\"margin-left: 60px\">\n" +
    "                                         <div>Lamanya :  "+getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI])+" "+getReklameMain.get(PstRekPeriode.fieldNames[PstRekPeriode.FLD_NAME_REK_PERIODE])+"</div>\n" +
    "                                         <div>TMT     :  "+tglMulai+" Sampai "+tglSelesai+"</div>\n" +
    "                                         <div>Lokasi  :  "+getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_LOKASI])+"</div>\n" +
    "                                         <div>Bunyi   :  "+getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI])+"</div>\n" +
    "                                         <div>Status   :  "+statusRek+"</div>\n" +
    "                                      </div><br>";
                    } catch (Exception e) {
                        System.out.println("com.dimata.wpupload.ajax.PelaporanPajakHandler.processRequest "+e.getMessage());
                    }
                }

                if(!skpdMainTurun.equals("")){
                    //get detail reklame
                    String wrReklameDetail = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+skpdMainTurun+"";
                    Vector dataReklameDetail =  PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrReklameDetail, "");
                    //=============table tagihan tarif sebelumnya=====================
                    dataTableDetail += "<div><h4>Tagihan Dengan Tarif Sebelumnya</h4></div>"+
    "                                   <table width=\"100%\" border=\"1\">\n" +
    "                                   <tr>\n" +
    "                                       <td><center>No</center></td>\n" +
    "                                       <td width=\"70%\"><center>Rincian</center></td>\n" +
    "                                       <td><center>Jumlah</center></td>\n"+
                                        " </tr>\n";
                    if(dataReklameDetail.size()>0){
                        int no = 1;
                        for (int i = 0; i < dataReklameDetail.size(); i++) {
                            HashMap<String,String> hashReklameDetail = (HashMap) dataReklameDetail.get(i);
                            String RincianReklame = hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG])+" x "+
                                                    hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR])+"m x "+
                                                    hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI])+" x "+
                                                    hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH])+" x "+
                                                    rupiah.format(Double.valueOf(hashReklameDetail.get(""+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_NILAI_PAJAK])))+" &nbsp &nbsp"+
                                                    hashReklameDetail.get(PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS])+"";
                            dataTableDetail += "<tr>\n" +
            "                                       <td><center>"+no+"</center></td>\n" +
            "                                       <td width=\"70%\">"+RincianReklame+"</td>\n" +
            "                                       <td><center>"+rupiah.format(Double.valueOf(hashReklameDetail.get(""+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_TOTAL])))+"</center></td>\n"+
            "                                 </tr>\n";
                            no++;
                            jumlahTarifLama += Double.valueOf(hashReklameDetail.get(""+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_TOTAL]));
                        }
                    }else{
                    }
                    dataTableDetail +="<tr>"
                            + "         <td colspan='2'><center>Jumlah</center></td>"
                            + "         <td><center>"+rupiah.format(jumlahTarifLama)+"</center></td>"
                            + "        </tr>"
                            + "        <tr>"
                            + "         <td colspan='2'><center>Jumlah Jbb Setor</center></td>"
                            + "         <td><center>"+rupiah.format(Jbb)+"</center></td>"
                            + "        </tr>"
                            + "        <tr>"
                            + "         <td colspan='2'><center>Jumlah Denda</center></td>"
                            + "         <td><center>"+rupiah.format(denda)+"</center></td>"
                            + "        </tr>"
                            + "</table>";

                    //==============tagihan dengan tarif baru=========================
                    dataTableDetail += "<br><div><h4>Tagihan Dengan Tarif Baru</h4></div>"+
    "                                   <table width=\"100%\" border=\"1\">\n" +
    "                                   <tr>\n" +
    "                                       <td><center>No</center></td>\n" +
    "                                       <td width=\"70%\"><center>Rincian</center></td>\n" +
    "                                       <td><center>Jumlah</center></td>\n"+
                                        " </tr>\n";
                    if(dataReklameDetail.size()>0){
                        int no = 1;
                        for (int i = 0; i < dataReklameDetail.size(); i++) {
                            double NilaiPajak = 0.0;
                            HashMap<String,String> hashReklameDetail = (HashMap) dataReklameDetail.get(i);
                            NilaiPajak = Double.valueOf(durasiReklame) * getTarifNew(hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_REK_JENIS_ID]), kdStrategis, kdPeriode);
                            String RincianReklame = hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG])+" x "+
                                                    hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR])+"m x "+
                                                    hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI])+" x "+
                                                    hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH])+" x "+
                                                    rupiah.format(NilaiPajak)+" &nbsp &nbsp"+
                                                    hashReklameDetail.get(PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS])+"";
                            dataTableDetail += "<tr>\n" +
            "                                       <td><center>"+no+"</center></td>\n" +
            "                                       <td width=\"70%\">"+RincianReklame+"</td>\n" +
            "                                       <td><center>"+rupiah.format(countNewTarifReklame(hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG]), hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR]), hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI]), hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH]), NilaiPajak))+"</center></td>\n"+
            "                                 </tr>\n";
                            no++;
                            jumlahTarifBaru += Double.valueOf(countNewTarifReklame(hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG]), hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR]), hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI]), hashReklameDetail.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH]), NilaiPajak));
                        }
                    }else{
                    }
                    jumlahKurangBayar = jumlahTarifBaru - jumlahTarifLama;
                    double jbbBaru = 0.0;
                    Double jumlahJbbBaru = 0.0;
                    Double jumlahDendaBaru = 0.0;
                    if(!getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]).equals("2")){
                        jbbBaru = jumlahTarifBaru*25/100;
                        jumlahJbbBaru = jbbBaru - Jbb;
                    }
                    //count denda bari
                    String dateLimit = "";
                    Double newBesarDenda = 0.0;
                    Date endDate = formatter2.parse(String.valueOf(getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN])));
                    dateLimit = formatter.format(endDate);
                    String[] dateLimitSplit = dateLimit.split("-");
                    newBesarDenda = Double.valueOf(entReklamedenda.getBesar_denda());//denda_perbln(Integer.valueOf(dateLimitSplit[2]),Integer.valueOf(dateLimitSplit[1]), Integer.valueOf(dateLimitSplit[0]));
                    double newDenda = jumlahTarifBaru*newBesarDenda/100;
                    jumlahDendaBaru = newDenda - denda;
                    dataTableDetail +="<tr>"
                                + "         <td colspan='2'><center>Jumlah</center></td>"
                                + "         <td><center>"+rupiah.format(jumlahTarifBaru)+"</center></td>"
                                + "     </tr>"
                                + "     <tr>"
                                + "         <td colspan='2'><center>Jumlah Jbb Setor</center></td>"
                                + "         <td><center>"+rupiah.format(jbbBaru)+"</center></td>"
                                + "     </tr>"
                                 + "     <tr>"
                                + "         <td colspan='2'><center>Jumlah Denda ("+newBesarDenda+")</center></td>"
                                + "         <td><center>"+rupiah.format(newDenda)+"</center></td>"
                                + "     </tr>"
                                + "     <tr><td colspan='3'><br><br><center><h3>Hasil Akhir</h3></center></td></tr>"
                                + "     <tr>"
                                + "         <td colspan='2'><center>Jumlah Kurang Bayar</center></td>"
                                + "         <td><center>"+rupiah.format(jumlahKurangBayar)+"</center></td>"
                                + "     </tr>"
                                + "     <tr>"
                                + "         <td colspan='2'><center>Jumlah Kurang Bayar Jbb</center></td>"
                                + "         <td><center>"+rupiah.format(jumlahJbbBaru)+"</center></td>"
                                + "     </tr>"
                                + "     <tr>"
                                + "         <td colspan='2'><center>Jumlah Kurang Bayar Denda</center></td>"
                                + "         <td><center>"+rupiah.format(jumlahDendaBaru)+"</center></td>"
                                + "     </tr>"
                                + "</table><br>"
                                + "<input type='hidden' name='"+FrmReklamedenda.fieldNames[FrmReklamedenda.FRM_FIELD_JUMLAH_DENDA]+"_NEW' id='"+FrmReklamedenda.fieldNames[FrmReklamedenda.FRM_FIELD_JUMLAH_DENDA]+"_NEW' value='"+newDenda+"'>"
                                + "<input type='hidden' name='"+FrmReklamedenda.fieldNames[FrmReklamedenda.FRM_FIELD_JUMLAH_DENDA]+"' id='"+FrmReklamedenda.fieldNames[FrmReklamedenda.FRM_FIELD_JUMLAH_DENDA]+"' value='"+jumlahDendaBaru+"'>"
                                + "<input type='hidden' name='Jmlh_Bayar_reklame_skpdkb' id='Jmlh_Bayar_reklame_skpdkb' value='"+jumlahKurangBayar+"'>"
                                + "<input type='hidden' name='"+FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_SETOR]+"_SKPDKB' id='"+FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_SETOR]+"' value='"+jumlahJbbBaru+"'>"
                                + "<input type='hidden' name='JbbBaruSkpdkb' id='JbbBaruSkpdkb' value='"+jbbBaru+"'>"
                                + "<input type='hidden' name='Jmlh_Besar_dendaSkpdkb' id='Jmlh_Besar_dendaSkpdkb' value='"+newBesarDenda+"'>"
                                + "<input type='hidden' name='JATUH_TEMPO_KB' id='JATUH_TEMPO_KB' value='"+getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN])+"'>"
                                + "<input type='hidden' name='REK_MASA_PAJAK_KB' id='REK_MASA_PAJAK_KB' value='"+getReklameMain.get(PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN])+"'>"
                                + "<button type=\"button\" class=\"btn btn-success pull-left btnCreateSkpdkb\" id=\"btnCreateSkpdkb\" style='float: right;'>Buat SKPDKB</button>";


                    Jstatus.put(cmd_response.SUCCES);
                    Jmassage.put("Tagihan Ditemukan,success");
                }

                Jrespon.put("status", Jstatus);
                Jrespon.put("message", Jmassage);
                Jrespon.put("dataRespon", dataTableDetail);
            } catch (JSONException ex) {
                Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ParseException ex) {
                Logger.getLogger(PelaporanPajakReklame.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //================== End detail skpdkb reklame ===================
        //======================perpanjang detail Reklame==================
        else if(iCommand == 1351){
            String ActUSer = FRMQueryString.requestString(request,"ActUSer");
            String DtUser[] = ActUSer.split(",");//get user action
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray Jstatus = new JSONArray();
            JSONArray Jerror = new JSONArray();
            
            String Status = "";
            String Error = "";
            int iErrCode = FRMMessage.NONE;
            long oidSkpdMain = 0;
            CtrlESPTPD ctrlESPTPD = new CtrlESPTPD(request);
            CtrlESPTPD ctrlESPTPDDenda = new CtrlESPTPD(request);
            CtrlESPTPD ctrlESPTPDJbb = new CtrlESPTPD(request);
            
            try {
                String oidMMainSkpdkb = FRMQueryString.requestString(request,"oidMMainSkpdkb");//odi master detail 
                Double jbbBaruSkpdkb = FRMQueryString.requestDouble(request,""+FrmReklame_jbb.fieldNames[FrmReklame_jbb.FRM_FIELD_JBB_SETOR]+"_SKPDKB");//FRMQueryString.requestDouble(request,"JbbBaruSkpdkb");//jumlah setor
                ReklameSkpdMain UpReklameSkpdMain = new ReklameSkpdMain();
                CtrlReklameSkpdMain ctrlReklameSkpdMain = new CtrlReklameSkpdMain(request);
                PelaporanPajakHandler pelaporan = new PelaporanPajakHandler();
                ESPTPD listprint = new ESPTPD();

                String oidBadan = FRMQueryString.requestString(request,"oid_badan");//get oid badan
                UpReklameSkpdMain.setOID(Long.valueOf(oidMMainSkpdkb));
                UpReklameSkpdMain.setBadan_id(Long.valueOf(oidBadan));
                try {
                    //create new no 
                    oidSkpdMain = generateOidSkpd(UpReklameSkpdMain, ctrlReklameSkpdMain, request, "0",ActUSer);
                } catch (JSONException ex) {
                    Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                    Status =""+cmd_response.FAILED;
                    Error = ""+ex+",";
                }
                if(UpReklameSkpdMain.getOID() !=0 ){//create new detail
                    //get old data
                    long OidDetail = 0;
                    ReklameSkpdDetail oldReklameSkpdDetail = new ReklameSkpdDetail();
                    String wrGetDetail = ""+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMMainSkpdkb+"";
                    Vector getOldData = PstReklameSkpdDetail.list(0, 0, wrGetDetail, "");
                    ReklameSkpdMain getOldMainSkpd = PstReklameSkpdMain.fetchExc(Long.valueOf(oidMMainSkpdkb));
                    if(getOldData.size()>0){
                        for (int i = 0; i < getOldData.size(); i++) {
                            oldReklameSkpdDetail = (ReklameSkpdDetail) getOldData.get(i);
                            getOldMainSkpd.setOID(UpReklameSkpdMain.getOID());
                            try {
                                OidDetail = newMasterMainDetail(getOldMainSkpd, String.valueOf(oldReklameSkpdDetail.getOID()),Long.valueOf(oidMMainSkpdkb));
                            } catch (Exception e) {
                                Status =""+cmd_response.FAILED;
                                Error = ""+e+",";
                            }
                        }
                        //insert jbb
                        iErrCode = pelaporan.generateOidJbbReklame(request, response, Command.SAVE, 0, ctrlESPTPDJbb,DtUser[0],DtUser[1],listprint);//inser skpdkb
                        Reklame_jbb entReklame_jbb = new Reklame_jbb();
                        entReklame_jbb.setSkpd_main_id(UpReklameSkpdMain.getOID());
                        entReklame_jbb.setJbb_setor(Double.valueOf(jbbBaruSkpdkb));
                        entReklame_jbb.setKode_skpd(ctrlESPTPDJbb.getStatus());
                        //set date
                        Date dateobj = new Date();
                        entReklame_jbb.setJbb_tgl_setor(dateobj);
                        PstReklame_jbb.insertExc(entReklame_jbb);
                        
                        //inser denda
                        iErrCode = pelaporan.generateOidDendaReklame(request, response, Command.SAVE, 0, ctrlESPTPDDenda,DtUser[0],DtUser[1],listprint);//inser skpdkb
                        Reklamedenda entReklamedenda = new Reklamedenda();
                        String jumlahDenda = FRMQueryString.requestString(request,FrmReklamedenda.fieldNames[FrmReklamedenda.FRM_FIELD_JUMLAH_DENDA]);
                        String jmlhDendaNewTarif = FRMQueryString.requestString(request,FrmReklamedenda.fieldNames[FrmReklamedenda.FRM_FIELD_JUMLAH_DENDA]+"_NEW");
                        int besarDenda = FRMQueryString.requestInt(request,"Jmlh_Besar_dendaSkpdkb");
                        entReklamedenda.setSkpd_main_id(UpReklameSkpdMain.getOID());
                        entReklamedenda.setBesar_denda(Integer.valueOf(besarDenda));
                        entReklamedenda.setJumlah_denda(Double.valueOf(jumlahDenda));
                        entReklamedenda.setKode_skpd(ctrlESPTPDDenda.getStatus());
                        PstReklamedenda.insertExc(entReklamedenda);
                    }
                    if (OidDetail != 0) {
                        try {
                            //save to table sptpd 
                            iErrCode = pelaporan.generateOid(request, response, Command.SAVE, 0, ctrlESPTPD,DtUser[0],DtUser[1],listprint);//inser skpdkb
                            PstReklameSkpdMain.updateSkpd(UpReklameSkpdMain.getOID(), ctrlESPTPD.getStatus());
                        } catch (JSONException ex) {
                            Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                        }
                    }else{
                        Status = ""+cmd_response.FAILED;
                    }
                }else{
                    Status = ""+cmd_response.FAILED;
                }
            } catch (Exception e) {
                Status =""+cmd_response.FAILED;
                Error = ""+e+",";
            }
            
            //respon
            Jstatus.put(Status);
            Jerror.put(Error);
            try {
                Jrespon.put("Status", Jstatus);
                Jrespon.put("noSptpd", ctrlESPTPD.getStatus());
            } catch (JSONException ex) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
            response.getWriter().print(Jrespon);
        }
        //==================end perpanjang detail==================
        //================== tanggal ijin custom ==================
        else if(iCommand == 1352){
            //respons
            JSONObject Jrespon = new JSONObject();
            JSONArray JstartDate = new JSONArray();
            JSONArray JendDate = new JSONArray();
            try {
                String jmlDurasi = FRMQueryString.requestString(request,"jmlDurasi");
                String oidPeriode = FRMQueryString.requestString(request,"oidPeriode");
                String startDate = FRMQueryString.requestString(request,"startDate");
                
                int jumlahHari = 0;
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Date dateNow = sdf.parse(startDate);  

                Calendar calTambah = Calendar.getInstance();
                //get qty periode
                Vector getQtyPeriode = PstRekPeriode.list(0, 0, PstRekPeriode.fieldNames[PstRekPeriode.FLD_REK_PERIODE_ID]+"="+oidPeriode, "");
                if (getQtyPeriode.size() >0) {
                    RekPeriode entRekPeriode = (RekPeriode) getQtyPeriode.get(0);
                    jumlahHari = Integer.valueOf(jmlDurasi) * entRekPeriode.getQty_periode();
                    // Menambah hari
                    int tambah = jumlahHari;

                    calTambah.setTime(dateNow);
                    calTambah.add(Calendar.DAY_OF_MONTH, tambah);
                }
                
                JstartDate.put(sdf.format(dateNow));
                JendDate.put(sdf.format(calTambah.getTime()));

                try {
                    Jrespon.put("dateStart", JstartDate);
                    Jrespon.put("dateEnd",JendDate);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (Exception e) {
            }
            response.getWriter().print(Jrespon);
        }
        //=============== end tanggal ijin custom =================
        else if(iCommand == 1353){
            //respons
            JSONObject Jrespon = new JSONObject();
            String dataHtml = "";
            try {
                String kdKecamatan = FRMQueryString.requestString(request,"kdKecamatan");
                String wrKecamatan = PstKelurahan.fieldNames[PstKelurahan.FLD_ID_KECAMATAN]+" = "+kdKecamatan;
                Vector getKelurahan = PstKelurahan.list(0, 0, wrKecamatan, PstKelurahan.fieldNames[PstKelurahan.FLD_NM_KELURAHAN]+" ASC");
                dataHtml +="<option value='0'>--- Tampil Semua ---</option>";
                for (int i = 0; i <=getKelurahan.size()-1; i++) {
                    Kelurahan entKelurahan = (Kelurahan) getKelurahan.get(i);  
                    dataHtml +="<option value='"+entKelurahan.getOID()+"'>"+entKelurahan.getNmKelurahan()+"</option>";
                }
                
                try {
                    Jrespon.put("dataHtml", dataHtml);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (Exception e) {
                dataHtml +="<option value=''>"+e.getMessage()+"</option>";
            }
            response.getWriter().print(Jrespon);
        }
        //get no reg
        else if(iCommand == 1354){
            //respons
            JSONObject Jrespon = new JSONObject();
            String dataHtml = "";
            
            try {
                //generate no register
                ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();
                int year = Calendar.getInstance().get(Calendar.YEAR);
                ReklameSkpdMain reeEntReklameSkpdMain = new ReklameSkpdMain();
                String wrClause = "YEAR("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_EDIT_DATE]+") = "+year;
                String order2 = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+" DESC LIMIT 1";
                Vector nomerPajak = PstReklameSkpdMain.list(0, 0, wrClause, order2);
                if(nomerPajak.size()>0){
                    reeEntReklameSkpdMain = (ReklameSkpdMain) nomerPajak.get(0);
                    long serialNoPajak = reeEntReklameSkpdMain.getNomer_register()+1;
                    entReklameSkpdMain.setNomer_register(serialNoPajak);
                }else{
                    entReklameSkpdMain.setNomer_register(1);
                }
                
                try {
                    Jrespon.put("dataHtml", entReklameSkpdMain.getNomer_register());
                } catch (JSONException ex) {
                    System.err.println(ex.getMessage());
                    dataHtml +=ex.getMessage();
                }
            } catch (Exception e) {
                dataHtml +=e.getMessage();
                System.err.println(e.getMessage());
            }
            response.getWriter().print(Jrespon);
        }
        //get no wp
        else if(iCommand == 1355){
            //respons
            String kategori = FRMQueryString.requestString(request,"idkategori");
            JSONObject Jrespon = new JSONObject();
            String dataHtml = "";
            try {
                //generate no register
                ReklameSkpdMain entReklameSkpdMain = new ReklameSkpdMain();
                int year = Calendar.getInstance().get(Calendar.YEAR);
                ReklameSkpdMain reeEntReklameSkpdMain = new ReklameSkpdMain();
                String wrClause = " "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+" = "+kategori;
                        if(kategori.equals("504404770158655953")){
                            int backYear = year - 1;
                            wrClause+= " AND YEAR("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_EDIT_DATE]+") IN ("+backYear+","+year+")";
                        }else{
                            wrClause+= " AND YEAR("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_EDIT_DATE]+") = "+year;
                        }
                       wrClause+= " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+" = 0";
                       wrClause+= " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+" = 1";
                String order2 = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" DESC LIMIT 1";
                Vector noPajak = PstReklameSkpdMain.list(0, 0, wrClause, order2);
                if(noPajak.size()>0){
                    reeEntReklameSkpdMain = (ReklameSkpdMain) noPajak.get(0);
                    long serialNoPajak = reeEntReklameSkpdMain.getNomer_pajak()+1;
                    entReklameSkpdMain.setNomer_pajak(serialNoPajak);
                }else{
                    entReklameSkpdMain.setNomer_pajak(1);
                }
                
                try {
                    Jrespon.put("dataHtml", entReklameSkpdMain.getNomer_pajak());
                } catch (JSONException ex) {
                    System.err.println(ex.getMessage());
                    dataHtml +=ex.getMessage();
                }
            } catch (Exception e) {
                dataHtml +=e.getMessage();
                System.err.println(e.getMessage());
            }
            response.getWriter().print(Jrespon);
        }
        // delete detail reklame baru
        else if(iCommand == 1356){
            //respons
            long oidDetal = FRMQueryString.requestLong(request,"detailOid");
            JSONObject Jrespon = new JSONObject();
            String dataHtml = "";
            String status = "";
            
            try {
                if(oidDetal !=0){
                    long res = PstReklameSkpdDetail.deleteExc(oidDetal);
                    if(res !=0){
                        dataHtml = "Berhasil Menghapus";
                        status = "1";
                        
                        String ditail = "OID = "+oidDetal;
                        String urlaction = url+""+AppSetting.MASTER_FOLDER+"/wp-namabadan.jsp";
                        log_office logSysHistory = new log_office();
                        logSysHistory.deleteLog(oidDetal, ditail, PstReklameSkpdDetail.TBL_REKLAME_SKPD_DETAIL , "", urlaction, userId);
                        
                    }else{
                        dataHtml = "Gagal Menghapus";
                        status = "3";
                    }
                }else{
                    dataHtml = "Internal Error";
                    status = "4";
                }
                
                try {
                    Jrespon.put("dataHtml", dataHtml);
                    Jrespon.put("status", status);
                } catch (JSONException ex) {
                    System.err.println(ex.getMessage());
                    dataHtml +=ex.getMessage();
                }
            } catch (Exception e) {
                dataHtml +=e.getMessage();
                System.err.println(e.getMessage());
            }
            response.getWriter().print(Jrespon);
        }
        
        //dropdown Jenis Reklame
        else if(iCommand == 1357){
            //respons
            JSONObject Jrespon = new JSONObject();
            String dataHtml = "";
            try {
                String idKategori = FRMQueryString.requestString(request,"idKategori");
                String wrJenisRek = PstRekJenis.fieldNames[PstRekJenis.FLD_ID_KATEGORI]+" = "+idKategori;
                Vector getJnsRek = PstRekJenis.list(0, 0, wrJenisRek, PstRekJenis.fieldNames[PstRekJenis.FLD_NAMA_REK_JENIS]+" ASC");
                dataHtml +="<option value='0'>--- Tampil Semua ---</option>";
                for (int i = 0; i <=getJnsRek.size()-1; i++) {
                    RekJenis entKelurahan = (RekJenis) getJnsRek.get(i);  
                    dataHtml +="<option value='"+entKelurahan.getOID()+"'>"+entKelurahan.getNama_rek_jenis()+"</option>";
                }
                
                try {
                    Jrespon.put("dataHtml", dataHtml);
                } catch (JSONException ex) {
                    Logger.getLogger(AbtAjax.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (Exception e) {
                dataHtml +="<option value=''>"+e.getMessage()+"</option>";
            }
            response.getWriter().print(Jrespon);
        }
    }
    
    //================== get tarif new reklame ========================
    synchronized  public double getTarifNew(String oidJenisReklame,String kdStrategis,String oidDurasi){
        double tarif = 0.0;
        
        String orderMasterMainPeriode = PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_COUNT]+" DESC LIMIT 1";
        Vector masterMainPeriode = PstReklame_master_main_periode.list(0, 0, "", orderMasterMainPeriode);
        if(masterMainPeriode.size()>0){
            Reklame_master_main_periode Reklame_master_main_periode = (Reklame_master_main_periode) masterMainPeriode.get(0);
            //get data oid master
            String masterWhere = PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_JENIS_ID]+"="+oidJenisReklame+" AND "
                    + ""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_LOKASI_ID]+"="+kdStrategis+" AND "
                    + ""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_OID_MAIN_PERIODE]+"="+Reklame_master_main_periode.getOID();
            Vector getOidMaster = PstIklanMasterMain.list(0, 0, masterWhere, "");
            if(getOidMaster.size()>0){
                //get data tarif iklan in detail
                IklanMasterMain entIklanMasterMain = (IklanMasterMain) getOidMaster.get(0);
                String detailWhere = PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_MAIN_ID]+"="+entIklanMasterMain.getOID()+" AND "
                        + PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_PERIODE_ID]+"="+oidDurasi;
                Vector getIklanTarif = PstIklanMasterDetail.list(0, 0, detailWhere, "");
                if(getIklanTarif.size()>0){
                    IklanMasterDetail entIklanMasterDetail = (IklanMasterDetail) getIklanTarif.get(0);
                    tarif = entIklanMasterDetail.getJumlahPajak();
                }
            }
        }
        
        return tarif;
    }
    //================== get tarif new reklame ========================
    
    //================== count tarif reklame ==========================
    synchronized double countNewTarifReklame(String panjang,String lebar,String sisi,String jumlah,double jumlahPajak){
        double tagihan = 0.0;
            tagihan = Double.valueOf(panjang) * Double.valueOf(lebar) * Double.valueOf(sisi) * Double.valueOf(jumlah) * jumlahPajak;
        return tagihan;
    }
    //=============== end count tarif reklame ==========================
    
    //================== merubah status rekalme menjadi turun dan normal ========================
    synchronized public long updateStatusReklame(String skdpMainId,String typeUpdateStatus){
        long statusUpdate = 0;
        try {
            statusUpdate = PstReklameSkpdMain.updateStatusReklame(skdpMainId,typeUpdateStatus);
        } catch (DBException ex) {
            Logger.getLogger(PelaporanPajakReklame.class.getName()).log(Level.SEVERE, null, ex);
        }
        return statusUpdate;
    }
    
    //=============== end merubah status rekalme menjadi turun dan normal =======================
    
    /**
     * Membuat kode skpd dan melakukan insert 
     * @param entReklameSkpdMain1
     * @param ctrlReklameSkpdMain
     * @param request
     * @param OidMMain
     * @param ActUSer -> data user yang melakukan aksi
     * @return
     * @throws JSONException 
     */
    synchronized public long generateOidSkpd(ReklameSkpdMain entReklameSkpdMain1,CtrlReklameSkpdMain ctrlReklameSkpdMain,HttpServletRequest request,String OidMMain,String ActUSer) throws JSONException{
        long kodeSkpd = 0;
        long oid = 0;
        try {
            String orderBy = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+" DESC LIMIT 1";
            String jenisPajak = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TYPE_PAJAK]);
            String jenisLaporan = FRMQueryString.requestString(request, FrmESPTPD.fieldNames[FrmESPTPD.FRM_FIELD_TYPE_LAPORAN]);
            
            JenisPajak entJenisPajak = PstJenisPajak.fetchExc(Long.valueOf(jenisPajak));
            String Wrclause = " "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+" LIKE '"+entJenisPajak.getNomor()+"%'";
            Vector getData = PstReklameSkpdMain.list(0, 0, Wrclause, orderBy);
            
            String SptpdAfter = "0";    
            if(getData.size()==0){
               SptpdAfter = entJenisPajak.getNomor()+"0000001";
               kodeSkpd = Long.valueOf(SptpdAfter);
               ctrlReklameSkpdMain.action(Command.SAVE,Long.valueOf(OidMMain), 0,request,ActUSer);
               entReklameSkpdMain1.setOID(ctrlReklameSkpdMain.getOidDetail());
               oid = ctrlReklameSkpdMain.getOidDetail();
            }else{
                ReklameSkpdMain entReklameSkpdMain = (ReklameSkpdMain) getData.get(0);
                kodeSkpd = entReklameSkpdMain.getKode_skpd()+1;

                if(entReklameSkpdMain1.getJenis_permohonan() == AppSetting.JNS_PERMOHONAN_PERPANJANG ){//insert perpanjang
                    entReklameSkpdMain1.setKode_skpd(0);
                    
                    //get old data
                    ReklameSkpdMain oldReklameSkpdMain = new ReklameSkpdMain();
                    String whereClause = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+entReklameSkpdMain1.getOID()+" AND "
                            + ""+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]+"="+entReklameSkpdMain1.getBadan_id();
                    Vector getOldData = PstReklameSkpdMain.list(0, 0, whereClause, "");
                    if(getOldData.size()>0){
                        oldReklameSkpdMain = (ReklameSkpdMain) getOldData.get(0);
                    }
                    
                    //generate no register
                    if(entReklameSkpdMain1.getNomer_register()!=0){
                        oldReklameSkpdMain.setNomer_register(entReklameSkpdMain1.getNomer_register());
                    }else{
                        int year = Calendar.getInstance().get(Calendar.YEAR);
                        ReklameSkpdMain reeEntReklameSkpdMain = new ReklameSkpdMain();
                        String wrClause = "YEAR("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_EDIT_DATE]+") = "+year;
                        String order = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+" DESC LIMIT 1";
                        Vector nomerPajak = PstReklameSkpdMain.list(0, 0, wrClause, order);
                        if(nomerPajak.size()>0){
                            reeEntReklameSkpdMain = (ReklameSkpdMain) nomerPajak.get(0);
                            long serialNoPajak = reeEntReklameSkpdMain.getNomer_register()+ 1;
                            oldReklameSkpdMain.setNomer_register(serialNoPajak);
                        }else{
                            oldReklameSkpdMain.setNomer_register(1);
                        }
                    }
                    
                    try {
                        oid = PstReklameSkpdMain.insertPerpanjang(oldReklameSkpdMain, entReklameSkpdMain1);//set perpanjnag
                    } catch (DBException ex) {
                        Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }else if(entReklameSkpdMain1.getJenis_permohonan() == AppSetting.JNS_PERMOHONAN_TURUN ){//insert Turun
                    entReklameSkpdMain1.setKode_skpd(0);
                    
                    //get old data
                    ReklameSkpdMain oldReklameSkpdMain = new ReklameSkpdMain();
                    String whereClause = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+entReklameSkpdMain1.getOID()+" AND "
                            + ""+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]+"="+entReklameSkpdMain1.getBadan_id();
                    Vector getOldData = PstReklameSkpdMain.list(0, 0, whereClause, "");
                    if(getOldData.size()>0){
                        oldReklameSkpdMain = (ReklameSkpdMain) getOldData.get(0);
                    }
                    
                    //generate no register
                    oldReklameSkpdMain.setNomer_register(0);
                    
                    try {
                        oid = PstReklameSkpdMain.insertPerpanjang(oldReklameSkpdMain, entReklameSkpdMain1);//set perpanjnag
                    } catch (DBException ex) {
                        Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }else if(jenisLaporan.equals("1")){//insert kurang bayar
                    entReklameSkpdMain1.setKode_skpd(0);
                    entReklameSkpdMain1.setStatus(Long.valueOf(jenisLaporan));
                    //get old data
                    ReklameSkpdMain oldReklameSkpdMain = new ReklameSkpdMain();
                    String whereClause = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+entReklameSkpdMain1.getOID()+" AND "
                            + ""+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]+"="+entReklameSkpdMain1.getBadan_id();
                    Vector getOldData = PstReklameSkpdMain.list(0, 0, whereClause, "");
                    if(getOldData.size()>0){
                        oldReklameSkpdMain = (ReklameSkpdMain) getOldData.get(0);
                    }
                    
                    //generate nomer register
                    int year = Calendar.getInstance().get(Calendar.YEAR);
                    ReklameSkpdMain reeEntReklameSkpdMain = new ReklameSkpdMain();
                    String wrClause = "YEAR("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_EDIT_DATE]+") = "+year;
                    wrClause += " AND `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPDKB_KD_PARENT]+"` !=0";
                    String order = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+" DESC LIMIT 1";
                    Vector nomerPajak = PstReklameSkpdMain.list(0, 0, wrClause, order);
                    if(nomerPajak.size()>0){
                        reeEntReklameSkpdMain = (ReklameSkpdMain) nomerPajak.get(0);
                        long serialNoPajak = reeEntReklameSkpdMain.getNomer_register()+ 1;
                        oldReklameSkpdMain.setNomer_register(serialNoPajak);
                    }else{
                        oldReklameSkpdMain.setNomer_register(1);
                    }
                    
                    try {
                        oid = PstReklameSkpdMain.insertMainSkpdkb(oldReklameSkpdMain, entReklameSkpdMain1);//set perpanjnag
                    } catch (DBException ex) {
                        Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
                    }
                }else{
                    ctrlReklameSkpdMain.action(Command.SAVE,Long.valueOf(OidMMain), 0,request,ActUSer);
                    entReklameSkpdMain1.setOID(ctrlReklameSkpdMain.getOidDetail());
                    oid = ctrlReklameSkpdMain.getOidDetail();
                }
            }
        } catch (DBException ex) {
            Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return oid;
    }
    //======================================end generate no skpd====================================== 
    /**
     * membuat reklame ditail baru
     * @param newOidMasterMain
     * @param oidMasterDetail
     * @param oldOidMasterMain
     * @return 
     */
    synchronized public long newMasterMainDetail(ReklameSkpdMain newOidMasterMain,String oidMasterDetail,long oldOidMasterMain){
        long oidMain = 0;
        ReklameSkpdDetail upReklameSkpdDetail = new ReklameSkpdDetail();
        //new data
        upReklameSkpdDetail.setSkpd_main_id(newOidMasterMain.getOID());
        upReklameSkpdDetail.setReg_date( new Date());
        upReklameSkpdDetail.setEdit_date(new Date());
       
        //get data old
        String whereClause = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_DETAIL_ID]+"="+oidMasterDetail+" AND "+PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oldOidMasterMain;
        Vector getDataOld = PstReklameSkpdDetail.list(0, 0, whereClause, "");
        if(getDataOld.size()>0){
            ReklameSkpdDetail oldReklameSkpdDetail = (ReklameSkpdDetail) getDataOld.get(0);
            //============event thought perpanjang==============
            //-get tarif-
            double Pa_iklan = 0;
            double totalBayarPerRek = 0.0;
            String orderMasterMainPeriode = PstReklame_master_main_periode.fieldNames[PstReklame_master_main_periode.FLD_COUNT]+" DESC LIMIT 1";
            Vector masterMainPeriode = PstReklame_master_main_periode.list(0, 0, "", orderMasterMainPeriode);
            if(masterMainPeriode.size()>0){
            Reklame_master_main_periode Reklame_master_main_periode = (Reklame_master_main_periode) masterMainPeriode.get(0);
                String masterWhere = PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_JENIS_ID]+"="+oldReklameSkpdDetail.getRek_jenis_id()+" AND "
                        + ""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_REK_LOKASI_ID]+"="+newOidMasterMain.getNilai_strategis()+ " AND "
                        + ""+PstIklanMasterMain.fieldNames[PstIklanMasterMain.FLD_OID_MAIN_PERIODE]+"="+Reklame_master_main_periode.getOID();
                Vector getOidMaster = PstIklanMasterMain.list(0, 0, masterWhere, "");
                if(getOidMaster.size()>0){
                    //get data tarif iklan in detail
                    IklanMasterMain entIklanMasterMain = (IklanMasterMain) getOidMaster.get(0);
                    String detailWhere = PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_MAIN_ID]+"="+entIklanMasterMain.getOID()+" AND "
                            + PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_PERIODE_ID]+"="+newOidMasterMain.getRek_periode_id();
                    Vector getIklanTarif = PstIklanMasterDetail.list(0, 0, detailWhere, "");
                    if(getIklanTarif.size()>0){
                        IklanMasterDetail entIklanMasterDetail = (IklanMasterDetail) getIklanTarif.get(0);
                        Pa_iklan = newOidMasterMain.getDurasi() * entIklanMasterDetail.getJumlahPajak();
                        totalBayarPerRek = oldReklameSkpdDetail.getPanjang() * oldReklameSkpdDetail.getLebar() * oldReklameSkpdDetail.getSisi() * oldReklameSkpdDetail.getJumlah() * Pa_iklan;
                        upReklameSkpdDetail.setTarif(entIklanMasterDetail.getTarif());
                        upReklameSkpdDetail.setNilai_pajak(Pa_iklan);
                        if(newOidMasterMain.getJenis_permohonan() != 3){
                            upReklameSkpdDetail.setTotal(Math.floor(totalBayarPerRek));
                        }
                    }
                }
            }
            //========end event thought perpanjang==============
            try {
                PstReklameSkpdDetail.insertNewDetail(oldReklameSkpdDetail, upReklameSkpdDetail);
            } catch (DBException ex) {
                Logger.getLogger(PelaporanPajakHandler.class.getName()).log(Level.SEVERE, null, ex);
            }
            oidMain = oldReklameSkpdDetail.getOID();
        }
        return oidMain;
    }
    //=================== end perpajang reklame ======================
    
    //===================hitung persen denda==========================
    public double denda_perbln(int tanggal,int tempo_bulan,int bts_tahun){
        int bts_bulan = tempo_bulan;
        int tahun = 12;
        int persenDenda = 2;
        
        Vector listViewSysProp = PstSystemProperty.list(0, 0, "`SYSPROP_ID`=504404721012714166", ""); 
        SystemProperty systemProperty = (SystemProperty) listViewSysProp.get(0);
    
        int tglBatasDenda = Integer.parseInt(systemProperty.getValue());

        Calendar cal = Calendar.getInstance();
        
        Calendar calLastDate = Calendar.getInstance();
        calLastDate.set(bts_tahun, tempo_bulan-1, 1);
        int lastDateLimit = calLastDate.getActualMaximum(calLastDate.DAY_OF_MONTH);
        
        cal.setTime(new Date());
        int nowDate = cal.get(Calendar.DATE);
        int currentYear = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);

        int nowMonth = month+1;

        int totTahun = (currentYear - bts_tahun)*tahun;
        //alert(totTahun);
        int totBulan = (totTahun - bts_bulan) + nowMonth;
        
        if(tanggal >= nowDate && bts_bulan < nowMonth && tanggal != lastDateLimit){
            totBulan=totBulan+1;
        }else if(tanggal < nowDate && bts_bulan == nowMonth && tanggal != lastDateLimit){
            totBulan=totBulan+1;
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
        if (totPersenDenda<0){totPersenDenda = 0;}
        return totPersenDenda;
    }
    //===================hitung persen denda========================== 
    
    //=====hitung persen denda jika pasang duluan di bandingken pelaporam=======
    public double dendaNormal(int tanggal,int tempo_bulan,int bts_tahun,String[] datePasang){
        int bts_bulan = tempo_bulan;
        int tahun = 12;
        int persenDenda = 2;
        
        String tglDenda = PstSystemProperty.getValueByName("TGL_UPDATE_DENDA"); 
    
        int tglBatasDenda = Integer.parseInt(""+tglDenda);

        Calendar cal = Calendar.getInstance();
        
        Calendar calLastDate = Calendar.getInstance();
        calLastDate.set(bts_tahun, tempo_bulan-1, 1);
        int lastDateLimit = calLastDate.getActualMaximum(calLastDate.DAY_OF_MONTH);
        
        cal.setTime(new Date());
        int nowDate = Integer.valueOf(datePasang[0]);//cal.get(Calendar.DATE);
        int currentYear = Integer.valueOf(datePasang[2]);//cal.get(Calendar.YEAR);
        int month = Integer.valueOf(datePasang[1]);//cal.get(Calendar.MONTH);

        int nowMonth = month;

        int totTahun = (bts_tahun - currentYear)*tahun;
        //alert(totTahun);
        int totBulan = (totTahun - nowMonth) + bts_bulan;
        
        if(tanggal >= nowDate && bts_bulan < nowMonth && tanggal != lastDateLimit){
            totBulan=totBulan+1;
        }else if(tanggal > nowDate && bts_bulan >= nowMonth && tanggal != lastDateLimit){
            totBulan=totBulan+1;
        }else if(tanggal > nowDate && bts_bulan >= nowMonth && tanggal == lastDateLimit){
            totBulan=totBulan+1;
        }else if(bts_bulan > nowMonth && bts_tahun == currentYear){
            totBulan=totBulan+1;
        }
        
        int totPersenDenda = 0 ;
        //if(bts_bulan >= nowMonth && bts_tahun >= currentYear){
            totPersenDenda = totBulan*2; 
        //}
        //alert(totPersenDenda);
        //maksimal denda 48%
        
        String min = String.valueOf(totPersenDenda);
        String[] dendas = min.split("");
        
//        if (nowMonth<=tempo_bulan || currentYear<bts_tahun) {
//            totPersenDenda = 0;  
//        }
        
//        if(totPersenDenda>0){
//            int denda = 0;
//            denda += diffDate(tanggal, tempo_bulan, bts_tahun, datePasang);
//            totPersenDenda = denda * 2;
//        }
        
        if (totPersenDenda>=48){totPersenDenda = 48;}
        if (totPersenDenda<0){totPersenDenda = 0;}
        return totPersenDenda;
    }
    
    public double dendaPasangDulu(int tanggal,int tempo_bulan,int bts_tahun,String[] datePasang){
        int bts_bulan = tempo_bulan;
        int tahun = 12;
        int persenDenda = 2;
        
        String tglDenda = PstSystemProperty.getValueByName("TGL_UPDATE_DENDA"); 
    
        int tglBatasDenda = Integer.parseInt(""+tglDenda);

        Calendar cal = Calendar.getInstance();
        
        Calendar calLastDate = Calendar.getInstance();
        calLastDate.set(bts_tahun, tempo_bulan-1, 1);
        int lastDateLimit = calLastDate.getActualMaximum(calLastDate.DAY_OF_MONTH);
        
        cal.setTime(new Date());
        int nowDate = Integer.valueOf(datePasang[0]);//cal.get(Calendar.DATE);
        int currentYear = Integer.valueOf(datePasang[2]);//cal.get(Calendar.YEAR);
        int month = Integer.valueOf(datePasang[1]);//cal.get(Calendar.MONTH);

        int nowMonth = month;

        int totTahun = (bts_tahun - currentYear)*tahun;
        //alert(totTahun);
        int totBulan = (totTahun - nowMonth) + bts_bulan;
        if(totBulan<0){
            totBulan = totBulan * -1;
        }
        
//        if(tanggal >= nowDate && bts_bulan < nowMonth && tanggal != lastDateLimit){
//            totBulan=totBulan+1;
//        }else if(tanggal > nowDate && bts_bulan >= nowMonth && tanggal != lastDateLimit){
//            totBulan=totBulan+1;
//        }else if(tanggal > nowDate && bts_bulan >= nowMonth && tanggal == lastDateLimit){
//            totBulan=totBulan+1;
//        }else if(bts_bulan > nowMonth && bts_tahun == currentYear){
//            totBulan=totBulan+1;
//        } 
        
        if(nowDate >= tanggal && nowMonth < bts_bulan && tanggal != lastDateLimit){
            totBulan=totBulan+1;
        }else if(nowDate > tanggal && nowMonth >= bts_bulan && tanggal != lastDateLimit){
            totBulan=totBulan+1;
        }else if(nowDate > tanggal && nowMonth >= bts_bulan && tanggal == lastDateLimit){
            totBulan=totBulan+1;
        }else if(nowMonth > bts_bulan && bts_tahun == currentYear){
            totBulan=totBulan+1;
        }
        
        int totPersenDenda = 0 ;
        //if(bts_bulan >= nowMonth && bts_tahun >= currentYear){
            totPersenDenda = totBulan*2; 
        //}
        //alert(totPersenDenda);
        //maksimal denda 48%
        
        String min = String.valueOf(totPersenDenda);
        String[] dendas = min.split("");
        
//        if (nowMonth<=tempo_bulan || currentYear<bts_tahun) {
//            totPersenDenda = 0;  
//        }
        
//        if(totPersenDenda>0){
//            int denda = 0;
//            denda += diffDate(tanggal, tempo_bulan, bts_tahun, datePasang);
//            totPersenDenda = denda * 2;
//        }
        //jika bayar duluan tidak kena denda
        try {
            String Dstart = Integer.valueOf(datePasang[2])+"-"+Integer.valueOf(datePasang[1])+"-"+Integer.valueOf(datePasang[0]);
            String Dend = bts_tahun+"-"+tempo_bulan+"-"+tanggal;

            Date tglBayar = new SimpleDateFormat("yyyy-MM-dd").parse(Dstart);
            Date tglPasang = new SimpleDateFormat("yyyy-MM-dd").parse(Dend);
            if (tglBayar.before(tglPasang)) {
                totPersenDenda = 0;
            }
        } catch (Exception e) {
        }
        
        if (totPersenDenda>=48){totPersenDenda = 48;}
        if (totPersenDenda<0){totPersenDenda = 0;}
        return totPersenDenda;
    }
    //=====hitung persen denda jika pasang duluan di bandingken pelaporam======= 
    public int diffDate(int tanggal,int tempo_bulan,int bts_tahun,String[] datePasang){
        int data = 0;
        try {
            String Dstart = Integer.valueOf(datePasang[2])+"-"+Integer.valueOf(datePasang[1])+"-"+Integer.valueOf(datePasang[0]);
            String Dend = bts_tahun+"-"+tempo_bulan+"-"+tanggal;
            
            Date Start = new SimpleDateFormat("yyyy-MM-dd").parse(Dstart);
            Date End = new SimpleDateFormat("yyyy-MM-dd").parse(Dend);
            
            long diff = End.getTime() - Start.getTime();
            
            long diffDays = diff / (24 * 60 * 60 * 1000);
            long bagi = diffDays/31;
            data = (int) bagi;
            if(tempo_bulan != Integer.valueOf(datePasang[1]) && bts_tahun != Integer.valueOf(datePasang[2])){
                data += 1;
            }
        } catch (Exception e) {
        }
        return data;
    }
    
    /**
     * mengecek apakah nomer register ada
     * @param NoReg
     * @return 
     */
    public boolean chkNoreg (int NoReg){
        boolean status = true;
        int year = Calendar.getInstance().get(Calendar.YEAR);
        String wrClause = "YEAR("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_EDIT_DATE]+") = "+year;
        wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+" = "+NoReg;
        String order2 = PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+" DESC";
        Vector nomerPajak = PstReklameSkpdMain.list(0, 0, wrClause, order2);
        if(nomerPajak.size()>0){
            status = false;
        }
        return status;
    }
    
    /**
     * mengecek apakah nomer wp sudah ada atau belum
     * @param NoWp
     * @param request
     * @return 
     */
    public boolean chkWp (int NoWp, HttpServletRequest request){
        boolean status = true;
        long oidRekKain = Long.valueOf(PstSystemProperty.getValueByName("OID_REKLAME_KAIN")); 
        long katReklame = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        long kategori = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        
        String wrClause = " "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+" = "+NoWp;
               wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+" = "+kategori;
               wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+" = 1";
               wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+" = 0";
        
        if(katReklame == oidRekKain){
            int year = Calendar.getInstance().get(Calendar.YEAR);
            wrClause += " AND YEAR("+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+") = "+year;
        }
        
        Vector noWp = PstReklameSkpdMain.list(0, 0, wrClause, "");
        if(noWp.size()>0){
            status = false;
        }
        return status;
    }
    
    /**
     * mengecek apakah tagihan tersebut sudah ada atau belum
     * @param request
     * @return 
     */
    public boolean chkTagihanreklame(HttpServletRequest request){
        boolean status = true;
        long badanid = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_BADAN_ID]);
        long kategori = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
        long kecamatan = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
        long kelurahan = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
        long Nstrategis = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NILAI_STRATEGIS]);
        int durasi = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_DURASI]);
        long idDurasi = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_REK_PERIODE_ID]);
        String awal = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_MULAI_IJIN]);
        String akhir = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TANGGAL_SELESAI_IJIN]);
        
        String NoPajak = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_PAJAK]);
        String NoRegister = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_NOMER_REGISTER]);
        
        try {
            String wrClause = "";
            wrClause += PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_BADAN_ID]+"="+badanid;
            wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_KATEGORI]+"="+kategori;
            wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KEC_ID]+"="+kecamatan;
            wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KEL_ID]+"="+kelurahan;
            wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NILAI_STRATEGIS]+"="+Nstrategis;
            wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_DURASI]+"="+durasi;
            wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REK_PERIODE_ID]+"="+idDurasi;
            wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+"='"+awal+"'";
            wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"='"+akhir+"'";
            wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"='"+NoPajak+"'";
            wrClause += " AND "+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+"='"+NoRegister+"'";
            
            Vector chkTghReklmae = PstReklameSkpdMain.list(0, 0, wrClause, "");
            if(chkTghReklmae.size()>0){
                status = false;
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        
        return status;
    }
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
