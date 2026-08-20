/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.util.logAction;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.kategoriUsaha.Kategori;
import com.dimata.wpupload.entity.kategoriUsaha.PstKategori;
import com.dimata.wpupload.entity.wpnamabadan.JenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha;
import com.dimata.wpupload.form.kategoriUsaha.CtrlKategori;
import com.dimata.wpupload.form.kategoriUsaha.FrmKategori;
import com.dimata.wpupload.form.wpnamabadan.CtrlJenisUsaha;
import com.dimata.wpupload.form.wpnamabadan.CtrlSubjenisusaha;
import com.dimata.wpupload.form.wpnamabadan.FrmJenisUsaha;
import com.dimata.wpupload.form.wpnamabadan.FrmSubjenisusaha;
import com.dimata.wpupload.logoffice.log_office;
import java.io.IOException;
import java.io.PrintWriter;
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
 * @author 2017-132
 */
public class JenisUsahaAjax extends HttpServlet {
    
    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	response.setContentType("text/html;charset=UTF-8");
	
	
	//GET REQUEST
	int iCommand = FRMQueryString.requestCommand(request);
        String action = FRMQueryString.requestString(request,"action");
        Long userId = FRMQueryString.requestLong(request, "userid");
        logAction loAction = new logAction();
        
        if (iCommand == Command.ADD) {
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String dataHtml = "";
            
            if(action.equals("formKatJns")){
                JenisUsaha entUsaha = new JenisUsaha();
                Long dataID = FRMQueryString.requestLong(request, "dataId");
                if(dataID!=0){
                    String wrData = PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"="+dataID;
                    Vector list = PstJenisUsaha.list(0, 0, wrData, "");
                    if(list.size()>0){
                        entUsaha = (JenisUsaha) list.get(0);
                    }
                }
                
                //list pajak
                Vector pjk_key = new Vector(1,1);
                Vector pjk_val = new Vector(1,1);
                pjk_key.add("0");
                pjk_val.add("-- Pilih --");
                Vector listPjk = PstJenisPajak.list(0, 0, "", "");
                for (int i = 0; i<listPjk.size();i++){
                    JenisPajak jnsPjk = (JenisPajak)listPjk.get(i);
                    pjk_key.add(""+jnsPjk.getOID());
                    pjk_val.add(""+jnsPjk.getNama());
                }
                
                try {
                    dataHtml = "<div class=\"row\">"
                            + "<div class=\"col-xl-12\">"
                                + "<div class=\"card-body\">" +
                                    "<div class=\"form-row\">" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Kode Jenis Usaha</label>" +
                                                "<input type=\"hidden\"  id=\""+ FrmJenisUsaha.fieldNames[FrmJenisUsaha.FRM_FIELD_NOMOR] +"\" name=\""+ FrmJenisUsaha.fieldNames[FrmJenisUsaha.FRM_FIELD_NOMOR] +"\" class=\"form-control form-control-sm\" value=\""+ entUsaha.getNomer()+"\">" +
                                                "<input type=\"text\" id=\""+ FrmJenisUsaha.fieldNames[FrmJenisUsaha.FRM_FIELD_KODE] +"\" name=\""+ FrmJenisUsaha.fieldNames[FrmJenisUsaha.FRM_FIELD_KODE] +"\" class=\"form-control\" value=\""+ entUsaha.getKode() +"\">" +
                                            "</div>"+
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Jenis Pajak</label>" +
                                                ControlCombo.draw(FrmJenisUsaha.fieldNames[FrmJenisUsaha.FRM_FIELD_PAJAK_ID],"", ""+entUsaha.getJenis_pajak_id(), pjk_key, pjk_val, "", "form-control") +
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Nama Jenis Usaha</label>" +
                                                "<input type=\"text\" id=\""+ FrmJenisUsaha.fieldNames[FrmJenisUsaha.FRM_FIELD_NAMA] +"\" name=\""+ FrmJenisUsaha.fieldNames[FrmJenisUsaha.FRM_FIELD_NAMA] +"\" class=\"form-control\" value=\""+ entUsaha.getNama() +"\">" +
                                            "</div>"+
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Rekening</label>" +
                                                "<input type=\"text\" id=\""+ FrmJenisUsaha.fieldNames[FrmJenisUsaha.FRM_FIELD_REKENING] +"\" name=\""+ FrmJenisUsaha.fieldNames[FrmJenisUsaha.FRM_FIELD_REKENING] +"\" class=\"form-control\" value=\""+ entUsaha.getRekenig()+"\">" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>";
                dataHtml +=    "</div>"
                            +"</div>"
                        + "</div>";
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                }
                try {
                    Jrespon.put("htmldata", dataHtml);
                    Jrespon.put("status", msgStatus);
                } catch (JSONException e) {
                }
                response.getWriter().println(Jrespon);
            }else if(action.equals("formKatUsaha")){
                Kategori getdata = new Kategori();
                Long dataID = FRMQueryString.requestLong(request, "dataId");
                
                try {
                    if(dataID!=0){
                        getdata = PstKategori.fetchExc(dataID);
                    }
                    
                    dataHtml = "<div class=\"row\">"
                            + "<div class=\"col-xl-12\">"
                                + "<div class=\"card-body\">" +
                                    "<div class=\"form-row\">" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Kode Kategori</label>" +
                                                "<input type=\"hidden\"  id=\""+ FrmKategori.fieldNames[FrmKategori.FRM_FIELD_KATEGORI_ID] +"\" name=\""+ FrmKategori.fieldNames[FrmKategori.FRM_FIELD_KATEGORI_ID] +"\" class=\"form-control form-control-sm\" value=\""+ getdata.getOID()+"\">" +
                                                "<input type=\"text\" id=\""+ FrmKategori.fieldNames[FrmKategori.FRM_FIELD_KODE] +"\" name=\""+ FrmKategori.fieldNames[FrmKategori.FRM_FIELD_KODE] +"\" class=\"form-control\" value=\""+ getdata.getKode() +"\">" +
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Nama Kategori</label>" +
                                                "<input type=\"text\" id=\""+ FrmKategori.fieldNames[FrmKategori.FRM_FIELD_NAME] +"\" name=\""+ FrmKategori.fieldNames[FrmKategori.FRM_FIELD_NAME] +"\" class=\"form-control\" value=\""+ getdata.getName()+"\">" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>";
                dataHtml +=    "</div>"
                            +"</div>"
                        + "</div>";
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                }
                try {
                    Jrespon.put("htmldata", dataHtml);
                    Jrespon.put("status", msgStatus);
                } catch (JSONException e) {
                }
                response.getWriter().println(Jrespon);
            }else if(action.equals("formSubUsaha")){
                Subjenisusaha subjenisusaha = new Subjenisusaha();
                long dataId = FRMQueryString.requestLong(request,"usahaid");
                
                try {
                    if(dataId != 0){
                        subjenisusaha = PstSubjenisusaha.fetchExc(dataId);
                    }

                    
                    Vector jns_key = new Vector(1,1);
                    Vector jns_val = new Vector(1,1);
                    jns_key.add("0");
                    jns_val.add("-- Pilih --");
                    Vector listjenis = PstJenisUsaha.list(0, 0, "", "");
                    for (int i = 0; i<listjenis.size();i++){
                        JenisUsaha jenisUsaha = (JenisUsaha)listjenis.get(i);
                        jns_key.add(""+jenisUsaha.getNomer());
                        jns_val.add(""+jenisUsaha.getNama());
                    }

                    Vector kat_key = new Vector(1,1);
                    Vector kat_val = new Vector(1,1);
                    kat_key.add("0");
                    kat_val.add("-- Pilih --");
                    Vector listKategory = PstKategori.list(0, 0, "", "");
                    for (int i = 0; i<listKategory.size();i++){
                        Kategori entkaKategori = (Kategori)listKategory.get(i);
                        kat_key.add(""+entkaKategori.getOID());
                        kat_val.add(""+entkaKategori.getName());
                    }
                    
                    dataHtml = "<div class=\"row\">"
                            + "<div class=\"col-xl-12\">"
                                + "<div class=\"card-body\">" +
                                    "<div class=\"form-row\">" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Jenis Usaha</label>" +
                                                "<input type='hidden' id='"+FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_NOMOR]+"'  name='"+FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_NOMOR]+"' class='span4' value='"+subjenisusaha.getOID()+"'> \n" +
                                                ControlCombo.draw(FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_KD1],"", subjenisusaha.getKd1(), jns_key, jns_val, "", "form-control") +
                                            "</div>"+
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Nama Usaha</label>" +
                                                "<input type=\"text\" id=\""+ FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_NAMA] +"\" name=\""+ FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_NAMA] +"\" class=\"form-control\" value=\""+ subjenisusaha.getNama()+"\">" +
                                            "</div>"+
                                        "</div>"+
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\" >Kategori</label>" +
                                                ControlCombo.draw(FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_KATEGORI_ID],"", ""+subjenisusaha.getKategori_usaha(), kat_key, kat_val, "", "form-control") +
                                            "</div>"+
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Tarif</label>" +
                                                "<input type=\"text\" id=\""+ FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_TARIF] +"\" name=\""+ FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_TARIF] +"\" class=\"form-control\" value=\""+ subjenisusaha.getTarif()+"\">" +
                                            "</div>"+
                                            "<div class=\"form-group\">"+
                                                "<label class=\"control-label\">Rekening</label>" +
                                                "<input type=\"text\" id=\""+ FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_REKENING] +"\" name=\""+ FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_REKENING] +"\" class=\"form-control\" value=\""+ subjenisusaha.getRekening()+"\">" +
                                            "</div>"+
                                        "</div>"+
                                    "</div>";
                dataHtml +=    "</div>"
                            +"</div>"
                        + "</div>";
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                }
                try {
                    Jrespon.put("htmldata", dataHtml);
                    Jrespon.put("status", msgStatus);
                } catch (JSONException e) {
                }
                response.getWriter().println(Jrespon);
            }else{
                response.getWriter().println("Not Found 404");
            }
        }
        if(iCommand == Command.SAVE){
            String url = request.getContextPath();
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String dataHtml = "";
            
            if(action.equals("savekatJns")){
                Long dataID = FRMQueryString.requestLong(request, ""+FrmJenisUsaha.fieldNames[FrmJenisUsaha.FRM_FIELD_NOMOR]);
                
                try {
                    Vector chekNo = new Vector();
                    CtrlJenisUsaha ctrlpjk = new CtrlJenisUsaha(request);
                    
                    String namaKetJns = FRMQueryString.requestString(request, FrmJenisUsaha.fieldNames[FrmJenisUsaha.FRM_FIELD_NAMA]);
                    String KdKetJns = FRMQueryString.requestString(request, FrmJenisUsaha.fieldNames[FrmJenisUsaha.FRM_FIELD_KODE]);

                    String wrCheck = PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NAMA]+"='"+namaKetJns+"'";
                           if(dataID!=0){
                            wrCheck+= " AND "+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_KODE]+"='"+KdKetJns+"'";
                            wrCheck+= " AND "+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"!='"+dataID+"'";
                           }else{
                               wrCheck+= " OR "+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_KODE]+"='"+KdKetJns+"'";
                           }
                    chekNo = PstJenisUsaha.list(0, 5, wrCheck, "");

                    if(chekNo.size() == 0){
                        ctrlpjk.action(iCommand, dataID,userId,url);
                        String status = dataID == 0 ? "Menambah" : "Mengubah";
                        if(ctrlpjk.getoid() != 0){
                            dataHtml = "Berhasil "+status+" Jenis Usaha";
                            msgStatus = "success";
                        }else{
                            dataHtml = "Gagal "+status+" Jenis Usaha";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Nama,Nomer Atau Kode Usaha Sudah Ada";
                        msgStatus = "error";
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
                
                try {
                    Jrespon.put("htmldata", dataHtml);
                    Jrespon.put("status", msgStatus);
                } catch (JSONException e) {
                }
                response.getWriter().println(Jrespon);
            }else  if(action.equals("savekatUsaha")){
                Long dataID = FRMQueryString.requestLong(request, ""+FrmKategori.fieldNames[FrmKategori.FRM_FIELD_KATEGORI_ID]);
                
                try {
                    Vector chekNo = new Vector();
                    CtrlKategori ctrlAction = new CtrlKategori(request);
                    
                    String nameKat = FRMQueryString.requestString(request, FrmKategori.fieldNames[FrmKategori.FRM_FIELD_NAME]);
                    String KdKat = FRMQueryString.requestString(request, FrmKategori.fieldNames[FrmKategori.FRM_FIELD_KODE]);

                    String wrCheck = PstKategori.fieldNames[PstKategori.FLD_NAME]+"='"+nameKat+"'";
                    if(dataID!=0){
                        wrCheck+= " AND "+PstKategori.fieldNames[PstKategori.FLD_KODE]+"='"+KdKat+"'";
                        wrCheck+= " AND "+PstKategori.fieldNames[PstKategori.FLD_KATEGORI_ID]+"!='"+dataID+"'";
                    }else{
                        wrCheck+= " OR "+PstKategori.fieldNames[PstKategori.FLD_KODE]+"='"+KdKat+"'";
                    }
                    chekNo = PstKategori.list(0, 5, wrCheck, "");

                    if(chekNo.size() == 0){
                        ctrlAction.action(iCommand, dataID,userId,url);
                        String status = dataID == 0 ? "Menambah" : "Mengubah";
                        if(ctrlAction.getoid() != 0){
                            dataHtml = "Berhasil "+status+" Kategori Usaha";
                            msgStatus = "success";
                        }else{
                            dataHtml = "Gagal "+status+" Kategori Usaha";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Nama Atau Kode Kategori Usaha Sudah Ada";
                        msgStatus = "error";
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
                
                try {
                    Jrespon.put("htmldata", dataHtml);
                    Jrespon.put("status", msgStatus);
                } catch (JSONException e) {
                }
                response.getWriter().println(Jrespon);
            }else if(action.equals("savesubjenis")){
                long dataID = FRMQueryString.requestLong(request,"usahaid");
                String jnsUsaha = FRMQueryString.requestString(request, FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_KD1]);
                String subUsaha = FRMQueryString.requestString(request, FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_NAMA]);
                String kategori = FRMQueryString.requestString(request, FrmSubjenisusaha.fieldNames[FrmSubjenisusaha.FRM_FIELD_KATEGORI_ID]);
                
                try {
                    Vector chekNo = new Vector();
                    
                    String wrCheck = PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+"='"+jnsUsaha+"'";
                    wrCheck+= " AND "+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"='"+subUsaha+"'";
                    wrCheck+= " AND "+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KATEGORI_ID]+"='"+kategori+"'";
                    wrCheck+= " AND "+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"!='"+dataID+"'";
                    chekNo = PstSubjenisusaha.list(0, 5, wrCheck, "");
                    
                    if(chekNo.size() == 0){
                        CtrlSubjenisusaha ctrlaction = new CtrlSubjenisusaha(request);
                        ctrlaction.action(iCommand, dataID,userId,url);
                        String status = dataID == 0 ? "Menambah" : "Mengubah";
                        if(ctrlaction.getoid() != 0){
                            dataHtml = "Berhasil "+status+" Kategori Usaha";
                            msgStatus = "success";
                        }else{
                            dataHtml = "Gagal "+status+" Kategori Usaha";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Nama, Jenis Usaha Atau Kategori Usaha Sudah Ada";
                        msgStatus = "error";
                    }
                } catch (Exception e) {
                }
                
                try {
                    Jrespon.put("htmldata", dataHtml);
                    Jrespon.put("status", msgStatus);
                } catch (JSONException e) {
                }
                response.getWriter().println(Jrespon);
            }else{
                dataHtml = "Action Not Found";
                msgStatus = "error";
                try {
                    Jrespon.put("htmldata", dataHtml);
                    Jrespon.put("status", msgStatus);
                } catch (JSONException e) {
                }
                response.getWriter().println(Jrespon);
            }
        }else if(iCommand == Command.DELETE){
            Long dataDel = FRMQueryString.requestLong(request, "dataDel");
            String url = request.getContextPath();
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String dataHtml = "";
            
            if(action.equals("delkatJns")){
                try {
                    JenisUsaha entJnsUsh = new JenisUsaha();
                    Vector dataChk = new Vector();
                    if(dataDel!=0){
                        entJnsUsh = PstJenisUsaha.fetchExc(dataDel);
                        
                        String dataWp = PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+"="+entJnsUsh.getNomer();
                        dataChk = PstSubjenisusaha.list(0, 5, dataWp, "");
                    }
                    
                    if(dataChk.size()==0){
                        if(dataDel!=0){
                            JenisUsaha jenisUsaha = PstJenisUsaha.fetchExc(dataDel);
                            long oidDel = PstJenisUsaha.deleteExc(dataDel);
                            if(oidDel != 0){
                                dataHtml = "Berhasil Menghapus Jenis Instansi";
                                msgStatus = "success";
                                
                                //log
                                String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/jenis-ketetapan.jsp";
                                loAction.logAction(urlaction, oidDel, jenisUsaha.getData(jenisUsaha), userId, PstJenisUsaha.TBL_JENIS_USAHA, 3);
                            }else{
                                dataHtml = "Gagal Menghapus Jenis Instansi";
                                msgStatus = "error";
                            }
                        }
                    }else{
                        dataHtml = "Gagal Menghapus Jenis Instansi Sudah Di Gunakan";
                        msgStatus = "error";
                    }
                } catch (DBException e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
                
                try {
                    Jrespon.put("htmldata", dataHtml);
                    Jrespon.put("status", msgStatus);
                } catch (JSONException e) {
                }
                response.getWriter().println(Jrespon);
            }else if(action.equals("delkatusaha")){
                try {
                    Kategori getdata = new Kategori();
                    Vector dataChk = new Vector();
                    if(dataDel!=0){
                        getdata = PstKategori.fetchExc(dataDel);
                        
                        String dataWp = PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KATEGORI_ID]+"="+getdata.getOID();
                        dataChk = PstSubjenisusaha.list(0, 5, dataWp, "");
                    }
                    
                    if(dataChk.size()==0){
                        if(dataDel!=0){
                            Kategori kategori = PstKategori.fetchExc(dataDel);
                            long oidDel = PstKategori.deleteExc(dataDel);

                            if(oidDel != 0){
                                dataHtml = "Berhasil Menghapus Kategori Usaha";
                                msgStatus = "success";
                                
                                //log
                                String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/jenis-ketetapan.jsp";
                                loAction.logAction(urlaction, oidDel, kategori.getData(kategori), userId, PstKategori.TBL_KATEGORI, 3);
                            }else{
                                dataHtml = "Gagal Menghapus Kategori Usaha";
                                msgStatus = "error";
                            }
                        }
                    }else{
                        dataHtml = "Gagal Menghapus Kategori Usaha Sudah Di Gunakan";
                        msgStatus = "error";
                    }
                } catch (DBException e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
                
                try {
                    Jrespon.put("htmldata", dataHtml);
                    Jrespon.put("status", msgStatus);
                } catch (JSONException e) {
                }
                response.getWriter().println(Jrespon);
            }else if(action.equals("delsubusaha")){
                try {
                    Subjenisusaha getdata = new Subjenisusaha();
                    Vector dataChk = new Vector();
                    if(dataDel!=0){
                        getdata = PstSubjenisusaha.fetchExc(dataDel);
                        
                        String dataWp = PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"="+getdata.getOID();
                        dataChk = PstNamaBadan.list(0, 5, dataWp, "");
                    }
                    
                    if(dataChk.size()==0){
                        if(dataDel!=0){
                            Subjenisusaha subjenisusaha = PstSubjenisusaha.fetchExc(dataDel);
                            long oidDel = PstSubjenisusaha.deleteExc(dataDel);

                            if(oidDel != 0){
                                dataHtml = "Berhasil Menghapus Sub Jenis Usaha";
                                msgStatus = "success";
                                
                                //log
                                String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/jenis-ketetapan.jsp";
                                loAction.logAction(urlaction, oidDel, subjenisusaha.getData(subjenisusaha), userId, PstSubjenisusaha.TBL_SUBJENISUSAHA, 3);
                            }else{
                                dataHtml = "Gagal Menghapus Sub Jenis Usaha";
                                msgStatus = "error";
                            }
                        }
                    }else{
                        dataHtml = "Gagal Menghapus Sub Jenis Usaha Sudah Di Gunakan";
                        msgStatus = "error";
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
                
                try {
                    Jrespon.put("htmldata", dataHtml);
                    Jrespon.put("status", msgStatus);
                } catch (JSONException e) {
                }
                response.getWriter().println(Jrespon);
            }else{
                dataHtml = "Action Not Found";
                msgStatus = "error";
                try {
                    Jrespon.put("htmldata", dataHtml);
                    Jrespon.put("status", msgStatus);
                } catch (JSONException e) {
                }
                response.getWriter().println(Jrespon);
            }
        }else if(iCommand == Command.LIST){
            if(action.equals("drpKategori")){
                JSONObject result = new JSONObject();
                JSONArray array = new JSONArray();
                Kategori datalist = new Kategori();
                
                Vector list = PstKategori.list(0, 0,"","");

                for (int i =0 ; i<=list.size()-1;i++){
                    datalist = (Kategori) list.get(i);
                    JSONArray ja = new JSONArray();
                    ja.put("<option id='ketepanname' value='"+datalist.getOID()+"'>"+datalist.getName()+"</option>");
                    array.put(ja);
                }

                try {
                    result.put("aaData", array);
                } catch (Exception e) {
                }
                response.getWriter().println(result);
            }else  if(action.equals("drpJnsUsaha")){
                JSONObject result = new JSONObject();
                JSONArray array = new JSONArray();
                JenisUsaha datalist = new JenisUsaha();
                
                Vector list = PstJenisUsaha.list(0, 0,"","");

                for (int i =0 ; i<=list.size()-1;i++){
                    datalist = (JenisUsaha) list.get(i);
                    JSONArray ja = new JSONArray();
                    ja.put("<option id='ketepanname' value='"+datalist.getNomer()+"'>"+datalist.getNama()+"</option>");
                    array.put(ja);
                }

                try {
                    result.put("aaData", array);
                } catch (Exception e) {
                }
                response.getWriter().println(result);
            }
        }
    }
    
    //table sub kategori usaha
    public JSONObject listViewJenisUsaha (HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String schJenisPajak = FRMQueryString.requestString(request, "schJenis");
        String schKatUsaha = FRMQueryString.requestString(request, "schKatUsaha");
       
        String[] cols = {
                            ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+"", 
                            ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"", 
                            ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_TARIF]+"", 
                            ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_REKENING]+"",
                            ""+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KATEGORI_ID]+""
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
        
        String whereClause = " 1=1 ";
        if (this.searchTerm == null){
            whereClause += "";                  
        }else{
            whereClause +=" AND ("+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_TARIF]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KATEGORI_ID]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_REKENING]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        if(!schJenisPajak.equals("")){
            whereClause +=" AND "+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KD1]+" = '"+schJenisPajak+"'";
        }if(!schKatUsaha.equals("")){
            whereClause +=" AND "+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_KATEGORI_ID]+" = '"+schKatUsaha+"'";
        }
      
        int total = -1;
        Vector listViewJenisUSaha = PstSubjenisusaha.list(0, 0, whereClause, "");
        total =listViewJenisUSaha.size();
        String colName = cols[col];
        this.amount = amount;
        this.searchTerm = request.getParameter("sSearch");
        this.colName = colName;
        this.dir = dir;
        this.start = start;
        this.colOrder = col;
        
        try {
            result = getDataViewJenisUsaha(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDataViewJenisUsaha (int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        Subjenisusaha subJenisUsaha = new Subjenisusaha();
        String order ="";
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        Vector listViewSubJenisUsaha = PstSubjenisusaha.list(start, amount, whereClause, order);
        
        for (int i =0 ; i<=listViewSubJenisUsaha.size()-1;i++){
            subJenisUsaha = (Subjenisusaha) listViewSubJenisUsaha.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            JenisUsaha jenisUsaha = new JenisUsaha();
            Vector listViewJenisUsaha = PstJenisUsaha.list(0, 0, "`nomor` = "+subJenisUsaha.getKd1()+"", "");
            if(listViewJenisUsaha.size()>0){
                jenisUsaha = (JenisUsaha) listViewJenisUsaha.get(0);
                ja.put(jenisUsaha.getNama());
            }else{ja.put("Data Tidak Relevan");}
            
            ja.put(subJenisUsaha.getNama());
            ja.put(subJenisUsaha.getTarif());
            ja.put(subJenisUsaha.getRekening());
            //kategori usaha
            Kategori entkaKategori = new Kategori();
            Vector listKategory = PstKategori.list(0, 0, PstKategori.fieldNames[PstKategori.FLD_KATEGORI_ID]+"="+subJenisUsaha.getKategori_usaha(), "");
            if(listKategory.size()>0){
                entkaKategori = (Kategori)listKategory.get(0);
                ja.put(entkaKategori.getName());
            }else{ja.put("Data Tidak Relevan");}
            
            button += "<button type='button' id='btntbhkatUsaha' class='btn btn-warning btn-sm btntbhkatUsaha' value='" + subJenisUsaha.getNomor() + "' data-for='showform' data-command = '" + Command.EDIT + "' style=\"right:10px\" >Edit</button>";

            button += "&nbsp;&nbsp;&nbsp;<button id='btndelete' class='btn btn-danger btn-sm btndelete' type='button' value='" + subJenisUsaha.getNomor() + "' data-for='delete' data-command = '" + Command.DELETE + "'>Delete</button>";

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
    
    public JSONObject listKatJnsUsaha (HttpServletRequest request, HttpServletResponse response){
        JSONObject result = new JSONObject();
       
        String[] cols = {
                            "jenis."+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_KODE]+"", 
                            "jenis."+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NAMA]+"", 
                            "pjk."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"", 
                            "jenis."+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_REKENING]+""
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
        
        String whereClause = "";

        if (this.searchTerm == null){
            whereClause += "";                  
        }else{
            whereClause +=" (jenis."+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_KODE]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or jenis."+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or pjk."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or jenis."+PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_REKENING]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }

        int total = -1;
        JSONArray listKatUsaha = PstJenisUsaha.listJoinPajak(0, 0, whereClause, "");
        total =listKatUsaha.length();
        
        try {
            result = getKatJnsUsaha(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getKatJnsUsaha (int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        Subjenisusaha subJenisUsaha = new Subjenisusaha();
        String order ="";
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        JSONArray listKatUsaha = PstJenisUsaha.listJoinPajak(start, amount, whereClause, order);
        
        for (int i =0 ; i<=listKatUsaha.length()-1;i++){
            JSONObject list = (JSONObject) listKatUsaha.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            ja.put(list.get("KODE"));
            ja.put(list.get("NAMA"));
            ja.put(list.get("NAMAPAJAK"));
            ja.put(list.get("REKENING"));
            button += "<button  type='button' id='btnTambahInstansi' class='btn btn-warning btn-sm btnTambahInstansi'"
                    + " value='"+list.get("OID")+ "'>Edit</button>";
            button += "<button style=\"margin-left:10px;\"  type='button' id='btndel' class='btn btn-danger btn-sm btndel'"
                    + " value='"+list.get("OID")+ "'>Hapus</button>";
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
    
    public JSONObject listKatUsaha (HttpServletRequest request, HttpServletResponse response){
        JSONObject result = new JSONObject();
       
        String[] cols = {
                            ""+PstKategori.fieldNames[PstKategori.FLD_KODE]+"", 
                            ""+PstKategori.fieldNames[PstKategori.FLD_NAME]+""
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
        
        String whereClause = "";

        if (this.searchTerm == null){
            whereClause += "";                  
        }else{
            whereClause +=" ("+PstKategori.fieldNames[PstKategori.FLD_KODE]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstKategori.fieldNames[PstKategori.FLD_NAME]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }

        int total = -1;
        Vector listKatUsaha = PstKategori.list(0, 0, whereClause, "");
        total =listKatUsaha.size();
        
        try {
            result = getKatUsaha(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getKatUsaha (int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray array = new JSONArray();
        Subjenisusaha subJenisUsaha = new Subjenisusaha();
        String order ="";
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        Vector listKatUsaha = PstKategori.list(start, amount, whereClause, order);
        
        for (int i =0 ; i<=listKatUsaha.size()-1;i++){
            Kategori list = (Kategori) listKatUsaha.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            
            ja.put(list.getKode());
            ja.put(list.getName());
            button += "<button  type='button' id='btntbhKatUsaha' class='btn btn-warning btn-sm btntbhKatUsaha'"
                    + " value='"+list.getOID()+ "'>Edit</button>";
            button += "<button style=\"margin-left:10px;\"  type='button' id='btndel' class='btn btn-danger btn-sm btndel'"
                    + " value='"+list.getOID()+ "'>Hapus</button>";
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
    
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
        int iCommand = Integer.parseInt(request.getParameter("command"));
        if (iCommand==Command.LOAD){
            int table = Integer.parseInt(request.getParameter("table"));
            if (table==1){
                //load sub jenis Usaha
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                result = listViewJenisUsaha(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==2){
                //load master jenis usaha
                JSONObject result = new JSONObject();
                result = listKatJnsUsaha(request, response);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==3){
                //load kategori usaha
                JSONObject result = new JSONObject();
                result = listKatUsaha(request, response);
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
