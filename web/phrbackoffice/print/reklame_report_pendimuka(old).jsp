<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ReklameSkpdMain"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmReklameSkpdMain"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain"%>
<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PaymentPhrforOpenPhr"%>
<%@page import="com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ESPTPD"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ViewBelumBayar"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstViewBelumBayar"%>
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
	    "Desember"};
%>
<%!//proses yang akan ditampilkan

    public String drawListDataPaymentPBBDispenda(int iCommand, Vector objectClass, long gradeId,int tahun) {

        SimpleDateFormat dateformat = new SimpleDateFormat("dd/MM/yyyy");
        
        Date lastDayOfMonth = new Date();
        try {  
            String lastyear = "01/12/"+tahun;
            Date jthTempo = dateformat.parse(lastyear);
            Calendar calendar = Calendar.getInstance();  
            calendar.setTime(jthTempo);  
            calendar.add(Calendar.MONTH, 1);  
            calendar.set(Calendar.DAY_OF_MONTH, 1);  
            calendar.add(Calendar.DATE, -1);  
            lastDayOfMonth = calendar.getTime(); 
        } catch (Exception e) {
        }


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
	    "Desember"};
            
        //format decimal
        String format = PstSystemProperty.getValueByName("FORMAT_RUPAIAH_REKLAME");
        DecimalFormat rupiah = new DecimalFormat("###");
        DecimalFormat rupiahRek = new DecimalFormat("###.###");

        ControlList ctrlist = new ControlList();

        ctrlist.setAreaWidth("100%");
        ctrlist.setListStyle("listgen");
        ctrlist.setTitleStyle("tableheader");
        ctrlist.setCellStyle("cellStyle");
        ctrlist.setHeaderStyle("tableheader");
        ctrlist.setBorder(1);
        
        ctrlist.addHeader("NO.", "200px");
        ctrlist.addHeader("NPWPD", "200px");
        ctrlist.addHeader("NO.REGISTER", "10px");
        ctrlist.addHeader("NAMA WAJIP PAJAK", "200px");
        ctrlist.addHeader("TIPE LAPORAN", "200px");
        ctrlist.addHeader("ALAMAT", "200px");
        ctrlist.addHeader("ISI REKLAME", "200px");
        ctrlist.addHeader("LOKASI REKLAME", "200px");
        ctrlist.addHeader("KECAMATAN", "200px");
        ctrlist.addHeader("KELURAHAN", "200px");
        ctrlist.addHeader("JENIS REKLAME", "200px");
        ctrlist.addHeader("UKURAN", "200px");
        ctrlist.addHeader("AWAL MASSA PAJAK", "200px");
        ctrlist.addHeader("AKHIR MASSA PAJAK", "200px");
        ctrlist.addHeader("TANGGAL PROSES", "200px");
        ctrlist.addHeader("TOTAL PAJAK", "200px");
        ctrlist.addHeader("PER AKHIR TAHUN "+tahun, "200px");
        ctrlist.addHeader("KESELURUHAN HARI SEWA", "200px");
        ctrlist.addHeader("JUMLAH HARI SEWA PER TANGGAL", "200px");
        ctrlist.addHeader("NILAI PER HARI SEWA (Rp)", "200px");
        ctrlist.addHeader("JMLH PENERIMAAN/PENDAPATAN ( Rp.) PER", "200px");
        ctrlist.addHeader("BEBAN PENDAPATAN/PENERIMAAN DIMUKA", "200px");

        ctrlist.addHeader("PELUNASAN KB PAJAK", "200px");
        ctrlist.addHeader("NILAI PER HARI SEWA ( Rp)", "200px");
        ctrlist.addHeader("JMLH PENDAPATAN ( Rp.) PER", "200px");
        ctrlist.addHeader("BEBAN PENDAPATAN/PENERIMAAN DIMUKA", "200px");
        
        
        if (iCommand != Command.EDIT) {
            ctrlist.setLinkRow(0);
        }
        
        ctrlist.setLinkSufix("");
        Vector lstData = ctrlist.getData();
        ctrlist.reset();

        Vector rowx = new Vector(1, 1);
        double totalPajak = 0;
        double totalDenda = 0;
        double totalJbb = 0;
        double jmlhPenerimaan = 0;
        double bebanPendapatan = 0;
        double jmlhPenerimaanKb = 0;
        double bebanPendapatanKb = 0;
        
        int no = 1;

        for (int i = 0; i < objectClass.size(); i++) {
            HashMap<String,String> data = (HashMap) objectClass.get(i);
            double pajak = 0;
            double denda = 0;
            double jbb = 0;
            double pajakKurang = 0;

            ReklameSkpdMain entMain = new ReklameSkpdMain();
            try {
                entMain = PstReklameSkpdMain.fetchExc(Long.valueOf(data.get("REKMAINSKPD")));
            } catch (Exception e) {
            }
            
            HashMap<String,String> rekMainData = new HashMap<String,String>();
            String wrRekMain = " rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"` = "+Long.valueOf(data.get("REKMAINSKPD"))+"";
            Vector RekMain = PstESPTPD.getRekMain(0, 0, wrRekMain, "", "");
            if(RekMain.size()>0){
                for (int z = 0; z < RekMain.size(); z++) {
                    rekMainData = (HashMap) RekMain.get(z);
                }
                pajak = Double.valueOf(rekMainData.get("PAJAK"));
                denda = Double.valueOf(rekMainData.get("DENDA"));
                jbb = Double.valueOf(rekMainData.get("JBB"));
            }
            
            HashMap<String,String> getsptpd = new HashMap<String,String>();
            if(!rekMainData.get("SKPDKBPARENT").equals("0")){
                String wrGetSptpd = " rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` = "+Long.valueOf(rekMainData.get("SKPDKBPARENT"))+"";
                Vector vecGetsptpd = PstESPTPD.getRekMain(0, 0, wrGetSptpd, "", "");
                if(vecGetsptpd.size()>0){
                    for (int z = 0; z < vecGetsptpd.size(); z++) {
                        getsptpd = (HashMap) vecGetsptpd.get(z);
                    }
                }
                pajak = Double.valueOf(rekMainData.get("PAJAK")) - Double.valueOf(getsptpd.get("PAJAK"));
                denda = Double.valueOf(rekMainData.get("DENDA"));
            }
            

            totalPajak += pajak;
            totalDenda += denda;
            totalJbb += jbb;
            rowx = new Vector(1, 1);

            //hitung selisih hari
            long selisihHari = countDay(""+data.get("MULAI_IJIN"), lastDayOfMonth);
            int selisihHari1 = 0;
            if(selisihHari > 0){
                if(selisihHari > Integer.valueOf(""+data.get("JMLHHARI"))){
                    selisihHari1 = Integer.valueOf(""+data.get("JMLHHARI"));
                }else{
                    selisihHari1 = Integer.valueOf(""+selisihHari);
                }
            }

            //kurang bayar
            pajakKurang = Double.valueOf(data.get("JMLHKURANGBAYAR"));
            //jumlah hari sewa double
            Double jmlhHariSewaKb = pajakKurang / Double.valueOf(""+data.get("JMLHHARI"));
            //jumlah pendapatan
            Double pendapatanKb = jmlhHariSewaKb*selisihHari1;
            //bebean pendapatan dimuka
            double penDimukaKb = pajakKurang - pendapatanKb;

            //jumlah hari sewa double
            double jmlhHariSewa = pajak/Double.valueOf(""+data.get("JMLHHARI"));
            //jumlah pendapatan
            double pendapat = jmlhHariSewa*selisihHari1;
            //bebean pendapatan dimuka
            double penDimuka = pajak - pendapat;

            rowx.add(""+no);
            rowx.add(""+data.get("NPWPD"));
            rowx.add(""+data.get("NOREGISTER"));
            rowx.add(""+data.get("NAMABADAN"));
            rowx.add(""+data.get("TYPELAPORANNAMA"));
            rowx.add(""+data.get("ALAMATUSAHA"));
            rowx.add(""+entMain.getReklame_isi());
            rowx.add(""+entMain.getLokasi());
            rowx.add(""+data.get("KEC"));
            rowx.add(""+data.get("KEL"));
            rowx.add(""+rekMainData.get("REKJENIS"));
            rowx.add(""+tbSkpdReklame(Long.valueOf(data.get("REKMAINSKPD"))));
            rowx.add(""+data.get("MULAI_IJIN"));
            rowx.add(""+data.get("AKHIR_IJIN"));
            rowx.add(""+data.get("TGLTRANSAKSI"));
            rowx.add(FRMHandler.FormatRupiah(Math.round(pajak)));
            rowx.add(""+dateformat.format(lastDayOfMonth));
            rowx.add(""+data.get("JMLHHARI"));
            rowx.add(""+selisihHari1);
            rowx.add(FRMHandler.FormatRupiah(Math.round(jmlhHariSewa)));
            rowx.add(FRMHandler.FormatRupiah(Math.round(pendapat)));
            jmlhPenerimaan += pendapat;
            rowx.add(FRMHandler.FormatRupiah(Math.round(penDimuka)));
            bebanPendapatan += penDimuka;

            rowx.add(FRMHandler.FormatRupiah(Math.round(pajakKurang)));
            rowx.add(FRMHandler.FormatRupiah(Math.round(jmlhHariSewaKb)));
            rowx.add(FRMHandler.FormatRupiah(Math.round(pendapatanKb)));
            jmlhPenerimaanKb += pendapatanKb;
            rowx.add(FRMHandler.FormatRupiah(Math.round(penDimukaKb)));
            bebanPendapatanKb += penDimukaKb;
            
            lstData.add(rowx);
            no++;
        }
        rowx = new Vector(1, 1);
        
        rowx.add("");//3
        rowx.add("");//3
        rowx.add("");//4
        rowx.add("");//5
        rowx.add("");//6
        rowx.add("");//7
        rowx.add("");//8
        rowx.add("");//9
        rowx.add("");//10
        rowx.add("");//11
        rowx.add("");//12
        rowx.add("");//11
        rowx.add("");//12
        rowx.add("");//12
        rowx.add("<b>Total</b>");//9
        rowx.add(""+FRMHandler.FormatRupiah(Math.round(totalPajak)));//10
        rowx.add("");
        rowx.add("");
        rowx.add("");
        rowx.add("");
        rowx.add(""+FRMHandler.FormatRupiah(Math.round(jmlhPenerimaan)));//11
        rowx.add(""+FRMHandler.FormatRupiah(Math.round(bebanPendapatan)));//11
        rowx.add("");
        rowx.add("");
        rowx.add(""+FRMHandler.FormatRupiah(Math.round(jmlhPenerimaanKb)));//11
        rowx.add(""+FRMHandler.FormatRupiah(Math.round(bebanPendapatanKb)));//11

        lstData.add(rowx);
        
        
        return ctrlist.draw();
    }

    //for skpd reklame tbale rincian
    public String tbSkpdReklame(long oidMain){
        String dataTb = "";
        String wrGetJenisReklame = PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SKPD_MAIN_ID]+"="+oidMain+"";
        Vector getJenisReklame = PstReklameSkpdDetail.listJoinReklameJenis(0, 0, wrGetJenisReklame, "");
        if(getJenisReklame.size()>0){
            for (int i = 0; i < getJenisReklame.size(); i++) {
                HashMap dataReklame = (HashMap) getJenisReklame.get(i);
                dataTb +=""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_PANJANG])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_LEBAR])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_SISI])+" x "
                       + ""+dataReklame.get(PstReklameSkpdDetail.fieldNames[PstReklameSkpdDetail.FLD_JUMLAH])+",";

            }
        }
        return dataTb;
    }

    public long countDay(String start,Date end){
        long days = 0;
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");

        try {
            Date dateparse = format.parse(start);
            long diff = end.getTime() - dateparse.getTime();
            days = diff / (24 * 60 * 60 * 1000);
        } catch (Exception e) {
        }
        return days;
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
    String jthBulan = FRMQueryString.requestString(request,"schJthBulan");
    String jthTahun = FRMQueryString.requestString(request,"schJthTahun");
    String statusTagihan = FRMQueryString.requestString(request,"statusTagihan");
    String noPajak = FRMQueryString.requestString(request,"noPajak");
    String kecamatan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEC_ID]);
    String kelurahan = FRMQueryString.requestString(request,FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_KEL_ID]);
    
    String typeSearch = FRMQueryString.requestString(request,"typeSearch");
    
    String whereClause = " 1=1 ";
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
            WeCategory += " And YEAR(`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`)="+tahun+"\n";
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
    //untuk mencari tagihan yang tidak mempunyai skpdkb
//    WeCategory  += " AND `"+PstESPTPD.TBL_ESPTPD+"`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` "
//                + "NOT IN (SELECT `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPDKB_KD_PARENT]+"` "
//                + "FROM `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`)";
    
    String wrJthTempo = typeSearch+","+jthBulan+","+jthTahun;
    String ordeBy = " `"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+"` ASC";
    Vector listAlltagihan = new Vector();
    listAlltagihan = PstESPTPD.listTghRekPendimuka(0, 0, WeCategory, ordeBy,wrJthTempo);
    
%>
<%@ page contentType="application/vnd.ms-excel" pageEncoding="ISO-8859-1" %>
<%
    int col = 30;
    int height = 20;
%>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Report</title>
    </head>
    <body class="skin-blue">
        <table width="100%" cellspacing="0" cellpadding="3">
                <tr align="left" valign="top">
                    <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                        <center><b><strong>KABUPATEN TABANAN</strong> </b></center>
                    </td>
                </tr>
                <tr align="left" valign="top">
                    <%if(typeSearch.equals("1")){%>
                    <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                        <center><b>
                            <strong>
                            REPORT REKAPITULASI DAN REALISASI PENERIMAAN DIMUKA PAJAK REKLAME BILLBOARD HARIAN <%=tglawal%> S/D <%=tglakhir%>
                            </strong>
                        </b></center>
                    </td>
                    <%}else if(typeSearch.equals("2")){%>
                    <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                        <center><b>
                            <strong>
                                REPORT REKAPITULASI DAN REALISASI PENERIMAAN DIMUKA PAJAK REKLAME BILLBOARD BULANAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%>
                            </strong>
                        </b></center>
                    </td>
                    <%}else if(typeSearch.equals("3")){%>
                    <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                        <center><b>
                            <strong>
                                REPORT REKAPITULASI DAN REALISASI PENERIMAAN DIMUKA PAJAK REKLAME BILLBOARD TAHUNAN <%=tahun %>
                            </strong>
                        </b>
                    </td>
                    <%}else if(typeSearch.equals("4")){%>
                    <td height="<%=height%>" valign="middle" colspan="<%=col%>" class="command">
                        <center><b>
                            <strong>
                                REPORT REKAPITULASI DAN REALISASI PENERIMAAN DIMUKA PAJAK REKLAME BILLBOARD JATUH TEMPO BULAN <%=indoMonth[Integer.valueOf(blnBulan)-1]%> TAHUN <%=blnTahun%>
                            </strong>
                            </b></center>
                    </td>
                    <%}%>
                </tr>
        </table>
         <%
             int tahunget = 0;
             if(Integer.parseInt(tahun) != 0){
                 tahunget = Integer.parseInt(tahun);
             }else{
                 tahun = blnTahun;
             }
         %>
         <%=drawListDataPaymentPBBDispenda(0, listAlltagihan, 0,tahunget)%>
    </body>
</html>
