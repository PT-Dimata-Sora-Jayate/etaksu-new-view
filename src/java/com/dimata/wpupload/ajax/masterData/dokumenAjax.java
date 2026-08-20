/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax.masterData;

import com.dimata.abt_pdam.entity.jenisPajak.JenisPajak;
import com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak;
import com.dimata.gui.jsp.ControlCombo;
import com.dimata.harisma.entity.masterdata.Division;
import com.dimata.harisma.entity.masterdata.DocMaster;
import com.dimata.harisma.entity.masterdata.DocType;
import com.dimata.harisma.entity.masterdata.PstDivision;
import com.dimata.harisma.entity.masterdata.PstDocMaster;
import com.dimata.harisma.entity.masterdata.PstDocMasterTemplate;
import com.dimata.harisma.entity.masterdata.PstDocType;
import com.dimata.harisma.form.masterdata.CtrlDocMaster;
import com.dimata.harisma.form.masterdata.CtrlDocType;
import com.dimata.harisma.form.masterdata.FrmDocMaster;
import com.dimata.harisma.form.masterdata.FrmDocType;
import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.esptpd.PstMapping_pajak;
import com.dimata.wpupload.entity.esptpd.PstViewJenisKetetapan;
import com.dimata.wpupload.entity.mapingLaporan.Mappinglaporan;
import com.dimata.wpupload.entity.mapingLaporan.PstMappinglaporan;
import com.dimata.wpupload.form.mappingPajak.CtrlMappinglaporan;
import com.dimata.wpupload.form.mappingPajak.FrmMappinglaporan;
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
 * @author Asus
 */
public class dokumenAjax extends HttpServlet {
    private String searchTerm;
    private String colName;
    private int colOrder;
    private String dir;
    private int start;
    private int amount;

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
            throws ServletException, IOException{
        response.setContentType("text/html;charset=UTF-8");
        int iCommand = FRMQueryString.requestCommand(request);
        String action = FRMQueryString.requestString(request, "action");
        Long userId = FRMQueryString.requestLong(request, "userid");
        String url = request.getContextPath();
        
        if(iCommand == Command.LIST){
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String dataHtml = "";
            
            if(action.equals("formAddMaster")){
                try {
                    DocMaster docmas = new DocMaster();
                    Long dataID = FRMQueryString.requestLong(request, "dataId");
                    
                    if(dataID!=0){
                        String wrKetetapan = PstDocMaster.fieldNames[PstDocMaster.FLD_DOC_MASTER_ID]+"="+dataID;
                        Vector datEdit = PstDocMaster.list(0, 0, wrKetetapan, "");
                        if (datEdit.size()>0) {
                            docmas = (DocMaster) datEdit.get(0);
                        }
                    }
                    
                    Vector docType_key = new Vector(1,1);
                    Vector docType_val = new Vector(1,1);
                    docType_key.add("0");
                    docType_val.add("-- Pilih --");
                    Vector listdoctype = PstDocType.list(0, 0, "", "");
                    for (int i = 0; i<listdoctype.size();i++){
                        DocType entkaKategori = (DocType)listdoctype.get(i);
                        docType_key.add(""+entkaKategori.getOID());
                        docType_val.add(""+entkaKategori.getType_name());
                    }
                    
                    Vector dev_key = new Vector(1,1);
                    Vector dev_val = new Vector(1,1);
                    dev_key.add("0");
                    dev_val.add("-- Pilih --");
                    String whereClause = PstDivision.fieldNames[PstDivision.FLD_VALID_STATUS ]+"="+PstDivision.VALID_ACTIVE;
                    Vector divisionList = PstDivision.list(0, 0, whereClause, PstDivision.fieldNames[PstDivision.FLD_DIVISION]);
                    for (int i = 0; i<divisionList.size();i++){
                        Division entdev = (Division)divisionList.get(i);
                        dev_key.add(""+entdev.getOID());
                        dev_val.add(""+entdev.getDivision());
                    }
                    
                    String modal = "";
                    modal   +=""
                    +   "<div class=\"row\">\n" +
                            "<div class=\"col-xl-12\">\n" +
                                "<div class=\"card-body\">\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Tipe Dokumen</label>\n" +
                                                "<input type=\"hidden\" value='"+docmas.getOID()+"' id='"+FrmDocMaster.fieldNames[FrmDocMaster.FRM_FIELD_DOC_MASTER_ID]+"' name='"+FrmDocMaster.fieldNames[FrmDocMaster.FRM_FIELD_DOC_MASTER_ID]+"' class=\"form-control form-control-sm searchPayment ui-autocomplete-input\" > \n" +
                                                ControlCombo.draw(FrmDocMaster.fieldNames[FrmDocMaster.FRM_FIELD_DOC_TYPE_ID],"", ""+docmas.getDoc_type_id(), docType_key, docType_val, "", "form-control") +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Judul Dokumen</label>\n" +
                                                "<input type=\"TEXT\" value='"+docmas.getDoc_title()+"' id='"+FrmDocMaster.fieldNames[FrmDocMaster.FRM_FIELD_TITLE]+"' autocomplete=\"off\" name='"+FrmDocMaster.fieldNames[FrmDocMaster.FRM_FIELD_TITLE]+"' class=\"form-control searchPayment ui-autocomplete-input\"> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Satuan Kejra</label>\n" +
                                                ControlCombo.draw(FrmDocMaster.fieldNames[FrmDocMaster.FRM_FIELD_DIVISION_ID],"", ""+docmas.getDivisionId(), dev_key, dev_val, "", "form-control") +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Deskripsi</label>\n" +
                                                "<textarea type=\"TEXT\" id='"+FrmDocMaster.fieldNames[FrmDocMaster.FRM_FIELD_DESCRIPTION]+"' autocomplete=\"off\" name='"+FrmDocMaster.fieldNames[FrmDocMaster.FRM_FIELD_DESCRIPTION]+"' class=\"form-control searchPayment ui-autocomplete-input\">"+docmas.getDescription()+"</textarea>\n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
                    dataHtml = modal;
                    msgStatus = "success";
                } catch (Exception e) {
                    dataHtml = ""+e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("formDocTipe")){
                try {
                    DocType doctype = new DocType();
                    Long dataID = FRMQueryString.requestLong(request, "dataId");
                    
                    if(dataID!=0){
                        String wrKetetapan = PstDocType.fieldNames[PstDocType.FLD_DOC_TYPE_ID]+"="+dataID;
                        Vector datEdit = PstDocType.list(0, 0, wrKetetapan, "");
                        if (datEdit.size()>0) {
                            doctype = (DocType) datEdit.get(0);
                        }
                    }
                    
                    String modal = "";
                    modal   +=""
                    +   "<div class=\"row\">\n" +
                            "<div class=\"col-xl-12\">\n" +
                                "<div class=\"card-body\">\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">TIpe Name</label>\n" +
                                                "<input type=\"hidden\" value='"+doctype.getOID()+"' id='"+FrmDocType.fieldNames[FrmDocType.FRM_FIELD_DOC_TYPE_ID]+"' name='"+FrmDocType.fieldNames[FrmDocType.FRM_FIELD_DOC_TYPE_ID]+"' class=\"form-control form-control-sm searchPayment ui-autocomplete-input\" > \n" +
                                                "<input type=\"TEXT\" value='"+doctype.getType_name()+"' id='"+FrmDocType.fieldNames[FrmDocType.FRM_FIELD_TYPE_NAME]+"' autocomplete=\"off\" name='"+FrmDocType.fieldNames[FrmDocType.FRM_FIELD_TYPE_NAME]+"' class=\"form-control searchPayment ui-autocomplete-input\"> \n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-6\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Deskripsi</label>\n" +
                                                "<textarea type=\"TEXT\" id='"+FrmDocType.fieldNames[FrmDocType.FRM_FIELD_DESCRIPTION]+"' autocomplete=\"off\" name='"+FrmDocType.fieldNames[FrmDocType.FRM_FIELD_DESCRIPTION]+"' class=\"form-control searchPayment ui-autocomplete-input\">"+doctype.getDescription()+"</textarea>\n" +
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
                    dataHtml = modal;
                    msgStatus = "success";
                } catch (Exception e) {
                    dataHtml = ""+e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("formMapDocPajak")){
                try {
                    Mappinglaporan dataEdt = new Mappinglaporan();
                    Long dataID = FRMQueryString.requestLong(request, "dataId");
                    
                    if(dataID!=0){
                        String wrKetetapan = PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_MAPPING_OID_LAPORAN]+"="+dataID;
                        Vector datEdit = PstMappinglaporan.list(0, 0, wrKetetapan, "");
                        if (datEdit.size()>0) {
                            dataEdt = (Mappinglaporan) datEdit.get(0);
                        }
                    }
                    
                     //list pajak
                    Vector JnsPjk_key = new Vector(1,1);
                    Vector JnsPjk_val = new Vector(1,1);
                    JnsPjk_key.add("0");
                    JnsPjk_val.add("-- Pilih --");
                    Vector listJenisPajak = PstJenisPajak.list(0, 0,"","");
                    JenisPajak entJenisPajak =  new JenisPajak();
                    for (int i =0 ; i<=listJenisPajak.size()-1;i++){
                        entJenisPajak = (JenisPajak) listJenisPajak.get(i);
                        JnsPjk_key.add(""+entJenisPajak.getOID());
                        JnsPjk_val.add(""+entJenisPajak.getNama());
                    }
                    
                    //list Ketetapan
                    Vector ket_key = new Vector(1,1);
                    Vector key_val = new Vector(1,1);
                    ket_key.add("0");
                    key_val.add("-- Pilih --");
                    if(dataID!=0){
                        String weKtp = "pjk."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"="+dataEdt.getOid_pajak();
                        JSONArray mapKetetapan = PstMapping_pajak.listJoin(0, 0,weKtp,"");
                        for (int i =0 ; i<=mapKetetapan.length()-1;i++){
                            JSONObject list = (JSONObject) mapKetetapan.get(i);
                            ket_key.add(""+list.getString("ID_KETETAPAN"));
                            key_val.add(""+list.getString("KETETAPAN"));
                        }
                    }
                    
                    Vector lap_key = new Vector(1,1);
                    Vector lap_val = new Vector(1,1);
                    lap_key.add("0");
                    lap_val.add("-- Pilih --");
                    Vector listLap = PstDocMaster.list(0, 0,"","");
                    DocMaster ectDocMas =  new DocMaster();
                    for (int i =0 ; i<=listLap.size()-1;i++){
                        ectDocMas = (DocMaster) listLap.get(i);
                        lap_key.add(""+ectDocMas.getOID());
                        lap_val.add(""+ectDocMas.getDoc_title());
                    }
                    
                    String modal = "";
                    modal   +=""
                    +   "<div class=\"row\">\n" +
                            "<div class=\"col-xl-12\">\n" +
                                "<div class=\"card-body\">\n" +
                                    "<div class=\"form-row\">\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Nama Pajak</label>\n" +
                                                "<input type=\"hidden\" value='"+dataEdt.getOID()+"' id='"+FrmMappinglaporan.fieldNames[FrmMappinglaporan.FRM_FIELD_MAPPING_OID_LAPORAN]+"' name='"+FrmMappinglaporan.fieldNames[FrmMappinglaporan.FRM_FIELD_MAPPING_OID_LAPORAN]+"' class=\"form-control form-control-sm searchPayment ui-autocomplete-input\" > \n" +
                                                ControlCombo.draw(FrmMappinglaporan.fieldNames[FrmMappinglaporan.FRM_FIELD_OID_PAJAK],"", String.valueOf(dataEdt.getOid_pajak()), JnsPjk_key, JnsPjk_val, "", "form-control ") +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Jenis Ketetapan</label>\n" +
                                                ControlCombo.draw(FrmMappinglaporan.fieldNames[FrmMappinglaporan.FRM_FIELD_OID_KETETAPAN],"", String.valueOf(dataEdt.getOid_ketetapan()), ket_key, key_val, "", "form-control") +
                                            "</div>\n" +
                                        "</div>\n" +
                                        "<div class=\"col-md-4\">\n" +
                                            "<div class=\"form-group\">\n" +
                                                "<label class=\"control-label\">Dokumen</label>\n" +
                                                ControlCombo.draw(FrmMappinglaporan.fieldNames[FrmMappinglaporan.FRM_FIELD_OID_LAPORAN],"", String.valueOf(dataEdt.getOid_laporan()), lap_key, lap_val, "", "form-control") +
                                            "</div>\n" +
                                        "</div>\n" +
                                    "</div>\n" +
                                "</div>\n" +
                            "</div>\n" +
                        "</div>";
                    dataHtml = modal;
                    msgStatus = "success";
                } catch (Exception e) {
                    dataHtml = ""+e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("drpJnsKete")){
                try {
                    Long pajakId = FRMQueryString.requestLong(request, "pajakId");
                    String data = "";
                    if (pajakId != 0) {
                        String weKtp = "pjk."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"="+pajakId;
                        JSONArray mapKetetapan = PstMapping_pajak.listJoin(0, 0,weKtp,"");
                        for (int i =0 ; i<=mapKetetapan.length()-1;i++){
                            JSONObject list = (JSONObject) mapKetetapan.get(i);
                            data += "<option value='"+list.getString("ID_KETETAPAN")+"'>"+list.getString("KETETAPAN")+"</option>";
                        }
                    }else{
                        data += "<option value=''>Data Tidak Lengkap</option>";
                    }
                    
                    dataHtml = data;
                    msgStatus = "success";
                } catch (Exception e) {
                    dataHtml = ""+e.getMessage();
                    msgStatus = "error";
                }
            }else{
                dataHtml = "ACTION NOT'T FOUND";
                msgStatus = "error";
            }
            
            try {
                Jrespon.put("htmldata", dataHtml);
                Jrespon.put("status", msgStatus);
            } catch (JSONException e) {
            }
            response.getWriter().print(Jrespon);
        }
        
        if(iCommand == Command.SAVE){
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String dataHtml = "";
            if(action.equals("savedocmas")){
                CtrlDocMaster ctrlDocMas = new CtrlDocMaster(request);
                long dataEdit = FRMQueryString.requestLong(request, FrmDocMaster.fieldNames[FrmDocMaster.FRM_FIELD_DOC_MASTER_ID]);
                try {
                    Vector chekNo = new Vector();
                    if(dataEdit == 0 && dataEdit == 0){
                        String type = FRMQueryString.requestString(request, FrmDocMaster.fieldNames[FrmDocMaster.FRM_FIELD_DOC_TYPE_ID]);
                        String title = FRMQueryString.requestString(request, FrmDocMaster.fieldNames[FrmDocMaster.FRM_FIELD_TITLE]);
                        
                        String wrCheck = PstDocMaster.fieldNames[PstDocMaster.FLD_DOC_TYPE_ID]+"='"+type+"'";
                               wrCheck+= " AND "+PstDocMaster.fieldNames[PstDocMaster.FLD_DOC_TITLE]+" = '"+title+"'";
                               if(dataEdit!=0){
                                   wrCheck+= " AND "+PstDocMaster.fieldNames[PstDocMaster.FLD_DOC_MASTER_ID]+" != '"+dataEdit+"'";
                               }
                        chekNo = PstDocMaster.list(0, 5, wrCheck, "");
                    }
                    if(chekNo.size() == 0){
                        ctrlDocMas.action(Command.SAVE, dataEdit,userId,url);
                        String status = dataEdit == 0 ? "Menambah" : "Mengubah";
                        if(ctrlDocMas.getoid() != 0){
                            dataHtml = "Berhasil "+status+" Jenis Ketetapan";
                            msgStatus = "success";
                        }else{
                            dataHtml = "Gagal "+status+" Jenis Ketetapan";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Nama Atau Kode Ketetapan Sudah Ada";
                        msgStatus = "error";
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("savedoctipe")){
                CtrlDocType ctrlDocTy = new CtrlDocType(request);
                long dataEdit = FRMQueryString.requestLong(request, FrmDocType.fieldNames[FrmDocType.FRM_FIELD_DOC_TYPE_ID]);
                try {
                    Vector chekNo = new Vector();
                    if(dataEdit == 0 && dataEdit == 0){
                        String name = FRMQueryString.requestString(request, FrmDocType.fieldNames[FrmDocType.FRM_FIELD_TYPE_NAME]);
                        
                        String wrCheck = PstDocType.fieldNames[PstDocType.FLD_TYPE_NAME]+"='"+name+"'";
                               if(dataEdit!=0){
                                   wrCheck+= " AND "+PstDocType.fieldNames[PstDocType.FLD_DOC_TYPE_ID]+" != '"+dataEdit+"'";
                               }
                        chekNo = PstDocType.list(0, 5, wrCheck, "");
                    }
                    if(chekNo.size() == 0){
                        ctrlDocTy.action(Command.SAVE, dataEdit,userId,url);
                        String status = dataEdit == 0 ? "Menambah" : "Mengubah";
                        if(ctrlDocTy.getoid() != 0){
                            dataHtml = "Berhasil "+status+" Jenis Ketetapan";
                            msgStatus = "success";
                        }else{
                            dataHtml = "Gagal "+status+" Jenis Ketetapan";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Nama Tipe Dokumen Sudah Ada";
                        msgStatus = "error";
                    }
                } catch (Exception e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("saveMapDocPajak")){
                CtrlMappinglaporan ctrlAction = new CtrlMappinglaporan(request);
                long dataEdit = FRMQueryString.requestLong(request, FrmMappinglaporan.fieldNames[FrmMappinglaporan.FRM_FIELD_MAPPING_OID_LAPORAN]);
                long pajak = FRMQueryString.requestLong(request, FrmMappinglaporan.fieldNames[FrmMappinglaporan.FRM_FIELD_OID_PAJAK]);
                long ketetapan = FRMQueryString.requestLong(request, FrmMappinglaporan.fieldNames[FrmMappinglaporan.FRM_FIELD_OID_KETETAPAN]);
                long dokumen = FRMQueryString.requestLong(request, FrmMappinglaporan.fieldNames[FrmMappinglaporan.FRM_FIELD_OID_LAPORAN]);
                
                if(pajak != 0 && ketetapan != 0 & dokumen != 0){
                    try {
                        Vector chekNo = new Vector();
                        String wrCheck = PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_OID_PAJAK]+"='"+pajak+"'";
                               wrCheck+= " AND "+PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_OID_KETETAPAN]+" = '"+ketetapan+"'";
                               if(dataEdit!=0){
                                   wrCheck+= " AND "+PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_MAPPING_OID_LAPORAN]+" != '"+dataEdit+"'";
                               }
                        chekNo = PstMappinglaporan.list(0, 5, wrCheck, "");
                        
                        if(chekNo.size() == 0){
                            ctrlAction.action(Command.SAVE, dataEdit,userId,url);
                            String status = dataEdit == 0 ? "Menambah" : "Mengubah";
                            if(ctrlAction.getoid() != 0){
                                dataHtml = "Berhasil "+status+" Jenis Ketetapan";
                                msgStatus = "success";
                            }else{
                                dataHtml = "Gagal "+status+" Jenis Ketetapan";
                                msgStatus = "error";
                            }
                        }else{
                            dataHtml = "Nama Atau Kode Ketetapan Sudah Ada";
                            msgStatus = "error";
                        }
                    } catch (Exception e) {
                        dataHtml = e.getMessage();
                        msgStatus = "error";
                    }
                }else{
                    dataHtml = "Data Kurang Lengkap";
                    msgStatus = "error";
                }
            }else{
                dataHtml = "ACTION NOT'T FOUND";
                msgStatus = "error";
            }
            try {
                Jrespon.put("htmldata", dataHtml);
                Jrespon.put("status", msgStatus);
            } catch (JSONException e) {
            }
            response.getWriter().print(Jrespon);
        }
        
        if(iCommand == Command.DELETE){
            JSONObject Jrespon = new JSONObject();
            String msgStatus = "";
            String dataHtml = "";
            if(action.equals("delMaterDoc")){
                long dataDel = FRMQueryString.requestLong(request, "dataDel");
                try {
                    DocMaster docmas = new DocMaster();
                    Vector DataChek = new Vector();
                    if(dataDel!=0){
                        docmas = PstDocMaster.fetchExc(dataDel);
                        String datachek = PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_OID_LAPORAN]+"="+docmas.getOID();
                        DataChek = PstMappinglaporan.list(0, 5, datachek, "");
                    }
                    if(DataChek.size()==0){
                        long oidDel = PstDocMaster.deleteExc(dataDel);

                        if(oidDel != 0){
                            dataHtml = "Berhasil Menghapus Jenis Ketetapan";
                            msgStatus = "success";
                            
                            
                            PstDocMasterTemplate.DelByDocMaster(dataDel);
                            log_office logSysHistory = new log_office();
                            String ditail = "Tipe Doc : "+docmas.getDoc_type_id()+" | Title "+docmas.getDoc_title()+" | Devisi "+docmas.getDivisionId()+"";
                            String urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/dokumen-template.jsp";
                            logSysHistory.deleteLog(oidDel, ditail, PstDocMaster.TBL_HR_DOC_MASTER +" & "+PstDocMasterTemplate.TBL_HR_DOC_MASTER_TEMPLATE , "", urlaction, userId);
                            
                        }else{
                            dataHtml = "Gagal Menghapus Jenis Ketetapan";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Gagal Menghapus Dokumen Sudah Di Gunakan";
                        msgStatus = "error";
                    }
                } catch (DBException e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("delDocType")){
                long dataDel = FRMQueryString.requestLong(request, "dataDel");
                try {
                    DocType docType = new DocType();
                    Vector DataChek = new Vector();
                    if(dataDel!=0){
                        docType = PstDocType.fetchExc(dataDel);
                        String datachek = PstDocMaster.fieldNames[PstDocMaster.FLD_DOC_TYPE_ID]+"="+docType.getOID();
                        DataChek = PstDocMaster.list(0, 5, datachek, "");
                    }
                    String ditail = "";
                    String urlaction = "";
                    if(DataChek.size()==0){
                        if(dataDel!=0){
                            //log
                            ditail = "Name : "+docType.getDoc_type_id()+" | Dec "+docType.getDescription()+" ";
                            urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/doc_tipe.jsp";
                        }

                        long oidDel = PstDocType.deleteExc(dataDel);

                        if(oidDel != 0){
                            dataHtml = "Berhasil Menghapus Jenis Ketetapan";
                            msgStatus = "success";
                            log_office logSysHistory = new log_office();
                            logSysHistory.deleteLog(oidDel, ditail, PstDocType.TBL_HR_DOC_TYPE , "", urlaction, userId);
                        }else{
                            dataHtml = "Gagal Menghapus Jenis Ketetapan";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Gagal Menghapus Jenis Ketetapan Sudah Di Gunakan";
                        msgStatus = "error";
                    }
                } catch (DBException e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
            }else if(action.equals("delMapDocPjk")){
                long dataDel = FRMQueryString.requestLong(request, "dataDel");
                try {
                    Mappinglaporan entDel = new Mappinglaporan();
                    Vector DataChek = new Vector();
                    if(dataDel!=0){
                        entDel = PstMappinglaporan.fetchExc(dataDel);
                        String datachek = PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"="+entDel.getOid_laporan();
                        DataChek = PstESPTPD.list(0, 5, datachek, "");
                    }
                    String ditail = "";
                    String urlaction = "";
                    if(DataChek.size()==0){
                        long oidDel = PstMappinglaporan.deleteExc(dataDel);

                        if(oidDel != 0){
                            dataHtml = "Berhasil Menghapus Jenis Ketetapan";
                            msgStatus = "success";
                            
                            //log
                            ditail = "Pajak : "+entDel.getOid_pajak()+" | Ketetapan "+entDel.getOid_ketetapan()+" | Laporan "+entDel.getOid_laporan()+"";
                            urlaction = url+""+AppSetting.MASTER_FOLDER+"/master_data/doc-map-pajak.jsp";
                            log_office logSysHistory = new log_office();
                            logSysHistory.deleteLog(oidDel, ditail, PstMappinglaporan.TBL_MAPPINGLAPORAN , "", urlaction, userId);
                        }else{
                            dataHtml = "Gagal Menghapus Jenis Ketetapan";
                            msgStatus = "error";
                        }
                    }else{
                        dataHtml = "Gagal Menghapus Mapping karena Sudah Di Gunakan";
                        msgStatus = "error";
                    }
                } catch (DBException e) {
                    dataHtml = e.getMessage();
                    msgStatus = "error";
                }
            }else{
                dataHtml = "ACTION NOT'T FOUND";
                msgStatus = "error";
            }
            
            try {
                Jrespon.put("htmldata", dataHtml);
                Jrespon.put("status", msgStatus);
            } catch (JSONException e) {
            }
            response.getWriter().print(Jrespon);
        }
    }

    //table all Doc Master 
    public JSONObject listDocTemplate(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        
        String[] cols = {
                            "doctype."+PstDocType.fieldNames[PstDocType.FLD_TYPE_NAME]+"",
                            "docmas."+PstDocMaster.fieldNames[PstDocMaster.FLD_DOC_TITLE]+"",
                            "docmas."+PstDocMaster.fieldNames[PstDocMaster.FLD_DESCRIPTION]+"",
                            "docdev."+PstDivision.fieldNames[PstDivision.FLD_DIVISION]+""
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
            whereClause +=" AND (doctype."+PstDocType.fieldNames[PstDocType.FLD_TYPE_NAME]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or docmas."+PstDocMaster.fieldNames[PstDocMaster.FLD_DOC_TITLE]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or docmas."+PstDocMaster.fieldNames[PstDocMaster.FLD_DESCRIPTION]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or docdev."+PstDivision.fieldNames[PstDivision.FLD_DIVISION]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        int total = -1;
        JSONArray listDoc = PstDocMaster.listjoin(0, 0,whereClause, "");
        total = listDoc.length();
        
        try {
             result = getDocTemplate(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDocTemplate(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray data = new JSONArray();
        String order = "";
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        JSONArray listDoc = PstDocMaster.listjoin(start, amount, whereClause, order);
        
        for (int i =0 ; i<=listDoc.length()-1;i++){
            JSONObject list = (JSONObject) listDoc.get(i);
            JSONArray ja = new JSONArray();
            String button = "";
            String btnAction = "";
            
            ja.put(""+list.getString("DOC_TYPE"));
            ja.put(""+list.getString("DOC_TITLE"));
            ja.put(""+list.getString("DOC_DESC"));
            ja.put(""+list.getString("DOC_DEVISI"));
            button += "<button  type='button' class='btn btn-secondary btntemplate'"
                    + " value='"+list.getString("ID_DOC_MAS")+ "'>Template</button>";
            btnAction += "<button  type='button' id='btnadd' class='btn btn-warning btnadd'"
                    + " value='"+list.getString("ID_DOC_MAS")+ "'>Edit</button>&nbsp;&nbsp;";
            btnAction += "<button  type='button' id='btndel' class='btn btn-danger btndel'"
                    + " value='"+list.getString("ID_DOC_MAS")+ "'>Delete</button>";
            ja.put(button);
            ja.put(btnAction);
            data.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", data);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //table all Doc Master 
    public JSONObject listDocTipe(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        
        String[] cols = {
                            ""+PstDocType.fieldNames[PstDocType.FLD_TYPE_NAME]+"",
                            ""+PstDocType.fieldNames[PstDocType.FLD_DESCRIPTION]+""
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
            whereClause +=" AND ("+PstDocType.fieldNames[PstDocType.FLD_TYPE_NAME]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or "+PstDocType.fieldNames[PstDocType.FLD_DESCRIPTION]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        int total = -1;
        Vector listDoctipe = PstDocType.list(0, 0,whereClause, "");
        total = listDoctipe.size();
        
        try {
             result = getDocTipe(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDocTipe(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray data = new JSONArray();
        String order = "";
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        Vector listDoctipe = PstDocType.list(start, amount, whereClause, order);
        
        for (int i =0 ; i<=listDoctipe.size()-1;i++){
            DocType list = (DocType) listDoctipe.get(i);
            JSONArray ja = new JSONArray();
            String btnAction = "";
            
            ja.put(""+list.getType_name());
            ja.put(""+list.getDescription());
            btnAction += "<button  type='button' id='btnadd' class='btn btn-warning btnadd'"
                    + " value='"+list.getOID()+ "'>Edit</button>&nbsp;&nbsp;";
            btnAction += "<button  type='button' id='btndel'class='btn btn-danger btndel'"
                    + " value='"+list.getOID()+ "'>Delete</button>";
            ja.put(btnAction);
            data.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", data);
        } catch (Exception e) {

        }
        
        return result;
    }
    
    //table all Doc Master 
    public JSONObject listDocMapPajak(HttpServletRequest request, HttpServletResponse response,String user){
        JSONObject result = new JSONObject();
        String pajakId= FRMQueryString.requestString(request, "schJenisPajak");
        
        String[] cols = {
                            "pjk."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+"",
                            "kete."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"",
                            "docmas."+PstDocMaster.fieldNames[PstDocMaster.FLD_DOC_TITLE]+""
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
            whereClause +=" AND (pjk."+PstJenisPajak.fieldNames[PstJenisPajak.FLD_NAMA]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or kete."+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+" like '%"+this.searchTerm+"%'";
            whereClause +=" or docmas."+PstDocMaster.fieldNames[PstDocMaster.FLD_DOC_TITLE]+" like '%"+this.searchTerm+"%'";
            whereClause += ")";
        }
        
        if (!pajakId.equals("")) {
            whereClause +=" AND mapdoc."+PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_OID_PAJAK]+" = "+pajakId+"";
        }
        
        int total = -1;
        JSONArray listDocMapPajak = PstMappinglaporan.listJoin(0, 0,whereClause, "");
        total = listDocMapPajak.length();
        
        try {
             result = getDocMapPajak(total, request,whereClause);
        } catch(Exception ex){
            System.out.println(ex);
        }
       
       return result;
    }
    public JSONObject getDocMapPajak(int total, HttpServletRequest request,String whereClause) throws JSONException{
        int totalAfterFilter = total;
        JSONObject result = new JSONObject();
        JSONArray data = new JSONArray();
        String order = "";
        
        if (this.colOrder>=0){
            order += ""+colName+" "+dir+"";
        }
        
        JSONArray listDocMapPajak = PstMappinglaporan.listJoin(start, amount, whereClause, order);
        
        for (int i =0 ; i<=listDocMapPajak.length()-1;i++){
            JSONObject list = (JSONObject) listDocMapPajak.get(i);
            JSONArray ja = new JSONArray();
            String btnAction = "";
            
            ja.put(""+list.getString("NAMA_PAJAK"));
            ja.put(""+list.getString("JNS_KETETAPAN"));
            ja.put(""+list.getString("DOC_NAME"));
            btnAction += "<button  type='button' id='btnadd' class='btn btn-warning btnadd'"
                    + " value='"+list.getString("MAP_OID")+ "'>Edit</button>&nbsp;&nbsp;";
            btnAction += "<button  type='button' id='btndel' class='btn btn-danger btndel'"
                    + " value='"+list.getString("MAP_OID")+ "'>Delete</button>";
            ja.put(btnAction);
            data.put(ja);
        }
        
        totalAfterFilter = total;
        
        try {
            result.put("iTotalRecords", total);
            result.put("iTotalDisplayRecords", totalAfterFilter);
            result.put("aaData", data);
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
                
                result = listDocTemplate(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==2){
                //load all tagihan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listDocTipe(request, response,user);
                response.setContentType("application/json");
                response.setHeader("Cache-Control", "no-store");
                PrintWriter out = response.getWriter();
                out.print(result);
            }else if (table==3){
                //load all tagihan
                JSONObject result = new JSONObject();
                String user = request.getParameter("user");
                
                result = listDocMapPajak(request, response,user);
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
