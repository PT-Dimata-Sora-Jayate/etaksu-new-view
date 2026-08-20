<%@page import="com.dimata.iklan.entity.jbbReturn.PstJbbRetun"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklameKategori"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklamepermohonan"%>
<%@page import="com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan"%>
<%@page import="com.dimata.wpupload.entity.reklame.ReklameKategori"%>
<%@page import="com.dimata.wpupload.entity.reklame.Reklamepermohonan"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmReklameSkpdMain"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklame_jbb"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain"%>
<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ESPTPD"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.NamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ViewSudahBayar"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstViewSudahBayar"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PaymentPbb"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPbb"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.dimata.dtaxintegration.session.DTaxIntegrationMonitor"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PaymentPhr"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPhr"%>
<%@page import="com.dimata.dtaxintegration.entity.inquery.Payment"%>
<%@page import="com.dimata.webclient.EchoLaporanPaymentDetail"%>
<%@page import="com.dimata.dtaxintegration.entity.laporan.LaporanPayment"%>
<%@page import="com.dimata.util.Formater"%>
<%@page import="java.util.Date"%>
<%@page import="com.dimata.dtaxintegration.entity.inquery.Simpatda"%>
<%@page import="com.dimata.dtaxintegration.session.SessSimpatda"%>
<%@page import="com.dimata.dtaxintegration.session.SrcReport"%>
<%@page import="com.dimata.qdep.form.FRMHandler"%>
<%@page import="com.dimata.gui.jsp.ControlDate"%>
<%@page import="com.dimata.gui.jsp.ControlCombo"%>
<%@page import="com.dimata.util.Command"%>
<%@page import="com.dimata.gui.jsp.ControlLine"%>
<%@page import="com.dimata.qdep.form.FRMMessage"%>
<%@page import="com.dimata.qdep.form.FRMQueryString"%>
<%@page import="com.dimata.gui.jsp.ControlList"%>
<%@page import="java.util.Vector"%>
<!DOCTYPE html>
<%@ include file = "../../main/javainit.jsp" %>
<% //int  appObjCode = AppObjInfo.composeObjCode(AppObjInfo.G1_LOGIN, AppObjInfo.G2_LOGIN, AppObjInfo.OBJ_LOGIN_LOGIN); %>
<%//@ include file = "../../main/checkuser.jsp" %>
<%
    String[] indoMonth = {
	    "JANUARI",
	    "FEBRUARI",
	    "MARET",
	    "APRIL",
	    "MEI",
	    "JUNI",
	    "JULI",
	    "AGUSTUS",
	    "SEPTEMBER",
	    "OKTOBER",
	    "NOVEMBER",
	    "DESEMBER"};
%>

<%!//proses yang akan ditampilkan

    public String reportJbb(int iCommand, ArrayList objectClass, long gradeId) {
        ControlList ctrlist = new ControlList();

        ctrlist.setAreaWidth("100%");
        ctrlist.setListStyle("listgen");
        ctrlist.setTitleStyle("tableheader");
        ctrlist.setCellStyle("cellStyle");
        ctrlist.setHeaderStyle("tableheader");
        ctrlist.setBorder(1);
        
        ctrlist.addHeader("No", "200px");
        ctrlist.addHeader("NPWPD", "200px");
        ctrlist.addHeader("No.SKPD", "200px");
        ctrlist.addHeader("NO.REGISTER", "10px");
        ctrlist.addHeader("NAMA WP", "200px");
        ctrlist.addHeader("TIPE LAPORAN", "200px");
        ctrlist.addHeader("ALAMAT USAHA", "200px");
        ctrlist.addHeader("ISI REKLAME", "200px");
        ctrlist.addHeader("LOKASI PEMASANGAN", "800px");
        ctrlist.addHeader("KECAMATAN", "800px");

        ctrlist.addHeader("KELURAHAN", "800px");
        ctrlist.addHeader("JENIS REKLAME", "200px");
        ctrlist.addHeader("STATUS", "200px");
        ctrlist.addHeader("UKURAN", "200px");
        ctrlist.addHeader("AWAL MASSA PAJAK", "200px");
        ctrlist.addHeader("AKHIR MASSA PAJAK", "200px");
        ctrlist.addHeader("TANGGAL PROSES", "200px");
        ctrlist.addHeader("JUMLAH PAJAK", "200px");
        ctrlist.addHeader("TOTAL JBB", "200px");
        //ctrlist.addHeader("TANGGAL SETOR", "200px");
        
        if (iCommand != Command.EDIT) {
            ctrlist.setLinkRow(0);
        }
        
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        Vector lstLinkData = ctrlist.getLinkData();
        ctrlist.reset();

        int index = -1;
        int count=0;
        Vector rowx = new Vector(1, 1);
        double totalSetor =0.0;
        double totalTarik = 0.0;
        double totalSaldo = 0.0;
        double totalpjk = 0.0;
        double totalJbbLama = 0.0;
        
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH");
        DecimalFormat rupiah = new DecimalFormat(format);
        
        for (int i = 0; i < objectClass.size(); i++) {
            HashMap<String,String> data = (HashMap) objectClass.get(i);

            double pajak = 0;

            String stsRek = "";
            try {
                stsRek = PstReklameSkpdMain.getStsRek(data.get("NOPAJAK"), data.get("BADANID"));      
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

            String statusRekview = "";
            if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME) && data.get("STATUSREK").equals("3")){
                statusRekview = "TURUN "+stsRek+"";
            }else if(data.get("TYPEPAJAK").equals(""+AppSetting.TYPE_REPORT_REKLAME)){
                statusRekview = ""+data.get("PERMOHONAN")+" "+stsRek+"";
            }

            //mencari jbb pertama kali lapor
            double tagihanJbb = 0;
            String tglProses = "";

            String setor = "0";
            String tarik = "0";
            String tglSetor = "";
            String tglTarik = "";
            String skpdMain = "0";
            String awalIjin = "-";
            String akhirIjin = "-";
            String Noreg = "0";
            String jlmhPjk= "0";
            String tglReg = "-";
            String skpdParent = data.get("SKPDPARENT");
            if(data.get("SKPDPARENT").equals("0")){
                skpdParent = data.get("SKPDMAINID");
            }
            boolean chek = true;
            while (chek) { 
                String WrGetOld = " rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"="+data.get("NOPAJAK");
                WrGetOld += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"="+skpdParent;//baru
                WrGetOld += " AND (rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPDKB_KD_PARENT]+"=0";
                WrGetOld += " OR ISNULL(rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPDKB_KD_PARENT]+"))";
                if(data.get("STATUSREK").equals("3")){
                    WrGetOld += " AND rekMain."+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+" NOT IN (SELECT `"+PstJbbRetun.fieldNames[PstJbbRetun.FLD_ID_SKPD]+"` FROM `"+PstJbbRetun.TBL_JBB_RETUN+"`)";
                }
                ArrayList <HashMap> getOldData = PstReklame_jbb.listJbbJoin(0, 0, WrGetOld, "");
                if(getOldData.size()>0){
                    HashMap<String,String> dataOld = (HashMap) getOldData.get(0);
                    tglSetor = ""+dataOld.get("TGLSETOR");
                    tglTarik = ""+dataOld.get("TGLTARIK");
                    skpdMain = ""+dataOld.get("SKPDMAINID");
                    tarik = ""+dataOld.get("TARIK");
                    awalIjin = ""+dataOld.get("AKHIRIJIN");
                    akhirIjin = ""+dataOld.get("SELESAIIJIN");
                    skpdParent = ""+dataOld.get("SKPDPARENT");
                    Noreg = ""+dataOld.get("NOREGISTER");
                    jlmhPjk = ""+dataOld.get("JMLHPJK");
                    tglReg = ""+dataOld.get("REGDATE");
                    if(data.get("JNSPERMO").equals("1") && !data.get("STATUSREK").equals("3")){
                        setor = ""+dataOld.get("SETOR");
                    }
                    if(String.valueOf(dataOld.get("JNSPERMO")).equals("1")){
                        skpdParent = skpdMain;
                        chek = false;
                    }
                }else{
                    chek = false;
                    setor = "0";
                    tglSetor = "-";
                    tglTarik = "-";
                    skpdMain = "0";
                    tarik = "0";
                    awalIjin = "-";
                    akhirIjin = "-";
                    skpdParent = "0";
                    Noreg = "0";
                    jlmhPjk = "0";
                    tglReg = "-";
                }
            }

            //rek jenis
            HashMap<String,String> rekMainData = new HashMap<String,String>();
            String wrRekMain = " rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"` = "+Long.valueOf(data.get("SKPDMAINID"))+"";
            Vector RekMain = PstESPTPD.getRekMain(0, 0, wrRekMain, "", "");
            if(RekMain.size()>0){
                for (int z = 0; z < RekMain.size(); z++) {
                    rekMainData = (HashMap) RekMain.get(z);
                }
                if(data.get("JNSPERMO").equals("1") && !data.get("STATUSREK").equals("3")){
                    pajak = Double.valueOf(rekMainData.get("PAJAK"));
                }
                totalpjk += Math.round(pajak);
            }else{
                pajak = 0;
            }
            tglProses = data.get("TGLTRANS");
            tagihanJbb = Double.valueOf(""+data.get("SETOR"));
            totalJbbLama += tagihanJbb;

            count=count+1;
            rowx = new Vector(1, 1);
            
            rowx.add(""+count);//1
            rowx.add(""+data.get("NPWPD"));//2
            rowx.add(""+data.get("NOSKPD"));
            rowx.add(""+data.get("NOREGISTER"));
            rowx.add(""+data.get("NAMAUSAHA"));//4
            rowx.add(""+data.get("TYPELAPORANNAME"));
            rowx.add(""+data.get("ALAMATUSAHA"));
            rowx.add(""+data.get("REKISI"));
            rowx.add(""+tbLokasiPemasangan(Long.valueOf(data.get("SKPDMAINID"))));
            rowx.add(""+tbKec(Long.valueOf(data.get("SKPDMAINID"))));

            rowx.add(""+tbKel(Long.valueOf(data.get("SKPDMAINID"))));
            rowx.add(""+data.get("KATREK"));
            rowx.add(""+statusRekview);
            rowx.add(""+tbSkpdReklame(Long.valueOf(data.get("SKPDMAINID"))));
            rowx.add(""+awalIjin);
            rowx.add(""+akhirIjin);
            rowx.add(""+tglProses);
            rowx.add(""+FRMHandler.FormatRupiah(pajak));
            totalSetor += Math.round(Double.valueOf(setor));
            rowx.add(""+FRMHandler.FormatRupiah(Math.round(Double.valueOf(setor))));
            //rowx.add(""+tglSetor);
            
            lstData.add(rowx);
        }
        rowx = new Vector(1, 1);
        
        rowx.add("");//1
        rowx.add("");//2
        rowx.add("");//3
        rowx.add("");//4
        rowx.add("");//5
        rowx.add("");//1
        rowx.add("");//2
        rowx.add("");//3
        rowx.add("");//4
        rowx.add("");//5
        rowx.add("");//1
        rowx.add("");//2
        rowx.add("");//3
        rowx.add("");//4
        rowx.add("");//5
        rowx.add("");//5
        rowx.add("<b>Total</b>");//6
        rowx.add(""+FRMHandler.FormatRupiah(Math.round(Double.valueOf(totalpjk))));//7
        rowx.add(""+FRMHandler.FormatRupiah(Math.round(Double.valueOf(totalJbbLama))));//7
        //rowx.add("");//8
        
        lstData.add(rowx);
        
        
        return ctrlist.draw();
    }

    //for skpd reklame tbale rincian
    public String tbSkpdReklame(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            int p = 1;
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +="<div>P"+p+") "+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH])+"</div>";
                p++;
            }
        }
        return dataTb;
    }

    //for skpd reklame tbale rincian
    public String tbLokasiPemasangan(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            int p = 1;
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +="<div>P"+p+")"+dataReklame.get("LOKASI_REK")+"</div>";
                p++;
            }
        }
        return dataTb;
    }
    //for skpd reklame tbale rincian
    public String tbKec(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            int p = 1;
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +="<div>P"+p+")"+dataReklame.get("KEC")+"</div>";
                p++;
            }
        }
        return dataTb;
    }
    //for skpd reklame tbale rincian
    public String tbKel(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            int p = 1;
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +="<div>P"+p+")"+dataReklame.get("KEL")+"</div>";
                p++;
            }
        }
        return dataTb;
    }
%>

<% 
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
    String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
    String noPajak = FRMQueryString.requestString(request,"noPajak");
    int kecamatan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
    int kelurahan = FRMQueryString.requestInt(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
    Long kategoriRek = FRMQueryString.requestLong(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_ID_KATEGORI]);
    String searchTerm = FRMQueryString.requestString(request,"DataTabelSch");

    String typeSearch = FRMQueryString.requestString(request,"typeSearch");

    String reklameKat = "";
    if(kategoriRek !=0){
        ReklameKategori entrek = PstReklameKategori.fetchExc(kategoriRek);
        reklameKat =" "+entrek.getNama();
    }
    
    String status = "";
    if(!statusRek.equals("")){
        Reklamepermohonan entpermo = PstReklamepermohonan.fetchExc(Long.valueOf(statusRek));
        status = " "+entpermo.getJenis_permohonan();
    }
    /* get record to display */
    String whereClause =" 1=1 ";
    if (searchTerm == null){       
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
        if(statusTagihan.equals("1")){
            WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
            WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnTahun+"')";
        }else if(statusTagihan.equals("2")){
            WeCategory += " And (MONTH(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`) = '"+blnBulan+"'";
            WeCategory += " And YEAR(`payment`.`"+PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_TGLTRANSAKSI]+"`)='"+blnTahun+"')\n";
        }else{
            WeCategory += " And (MONTH(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnBulan+"'";
            WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`) = '"+blnTahun+"')";
        }
    }
    //pertahun
    if(tahun != "" && typeSearch.equals("3")){
        if(statusTagihan.equals("1")){
            //WeCategory += " And YEAR(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`)='"+tahun+"'\n";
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
    String order = "rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+"` asc";
    ArrayList <HashMap> dataJbb = new ArrayList<HashMap>();
    dataJbb = PstReklame_jbb.listJbbJoin(0, 0, WeCategory, order);
    
%>
<%@ page contentType="application/x-msexcel" %>
<%
    int col = 20;
    int height = 20;
    String titleRepost = "";
    
    if(jenisDokumen.equals("21")){
        titleRepost = "KETETAPAN KURANG BAYAR";
    }else{
        titleRepost = "KETETAPAN";
    }
    String firstTitle = "REPORT "+titleRepost+" REKLAME JABONG";
%>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Report</title>
    </head>
    <body class="skin-blue">
        <table width="100%" cellspacing="0" cellpadding="3">
                <tr align="left" valign="top">
                    <td height="<%=height%>" colspan="<%=col%>" valign="middle" class="command">
                        <center><b><strong>KABUPATEN TABANAN</strong> </b></center>
                    </td>
                </tr>
                <tr align="left" valign="top">
                    <%if(typeSearch.equals("1")){%>
                    <td height="<%=height%>" colspan="<%=col%>" class="command">
                        <b>
                            <strong>
                                <center><%=firstTitle%> HARIAN<%=reklameKat%><%=status%> <%=tglawal%> S/D <%=tglakhir%></center>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("2")){%>
                    <td height="<%=height%>" colspan="<%=col%>" class="command">
                        <b>
                            <strong>
                                <center><%=firstTitle%> BULAN<%=reklameKat%><%=status%> <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%></center>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("3")){%>
                    <td height="<%=height%>" colspan="<%=col%>" class="command">
                        <b>
                            <strong>
                                <center><%=firstTitle%> TAHUN<%=reklameKat%><%=status%> <%=tahun %></center>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("4")){%>
                    <td height="<%=height%>" colspan="<%=col%>" class="command">
                        <b>
                            <strong>
                                <center><%=firstTitle%> JATUH TEMPO BULAN<%=reklameKat%><%=status%> <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%></center>
                            </strong>
                        </b>
                    </td>
                    <%}else{%>
                    <td height="<%=height%>" colspan="<%=col%>" valign="middle" class="command">
                        <b>
                            <strong>
                                <center><%=firstTitle%> <%=reklameKat%><%=status%></center>
                            </strong>
                        </b>
                    </td>
                    <%}%>
                </tr>
        </table>
         <%=reportJbb(0, dataJbb, 0)%>
         
         <%
        String namakabib = PstSystemProperty.getValueByName("NAMA_KEPALA_BIDANG");
        String nipkabib = PstSystemProperty.getValueByName("NIP_KEPALA_BIDANG");
        int colFooter = 15;
         %>
        <br>
        <table width="100%" cellspacing="0" cellpadding="3">
            <tr align="left" valign="top">
                <td colspan="<%=colFooter%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong>KEPALA BIDANG PAJAK DAERAH LAINNYA, DANA TRANSFER</strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="<%=colFooter%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong>DAN PENERIMAAN LAIN-LAIN</strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td height="50" colspan="<%=colFooter%>" valign="middle" class="command">
                </td>
                <td height="50" colspan="3" valign="middle" class="command">
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="<%=colFooter%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong><div style='text-decoration: underline'><%=namakabib%></div></strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="<%=colFooter%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b ><strong>Pembina</strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="<%=colFooter%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong>NIP.<%=nipkabib%></strong> </b></center>
                </td>
            </tr>
        </table>
    </body>
</html>
<%response.setHeader("Content-Disposition","attachment;filename=Laporan JBB Reklame Belum Bayar.xls"); %>