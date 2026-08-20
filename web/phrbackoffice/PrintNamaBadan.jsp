<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.dimata.abt_pdam.entity.jenisPajak.JenisPajak"%>
<%@page import="com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak"%>
<%@page import="com.dimata.abt_pdam.entity.jenisPajak.PstJenisPajak"%>
<%@page import="com.dimata.wpupload.entity.mapingLaporan.Mappinglaporan"%>
<%@page import="com.dimata.wpupload.entity.mapingLaporan.PstMappinglaporan"%>
<%@page import="com.dimata.wponline.entity.abt.PstABTMasterDetail"%>
<%@page import="com.dimata.wponline.entity.abt.PstAbtMasterMain"%>
<%@page import="com.dimata.wponline.entity.abt.ABTMasterDetail"%>
<%@page import="com.dimata.wponline.entity.abt.AbtMasterMain"%>
<%@page import="com.dimata.harisma.entity.masterdata.DocMasterTemplate"%>
<%@page import="com.dimata.harisma.entity.masterdata.PstDocMasterTemplate"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.Subjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstJenisUsaha"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%@page import="com.dimata.common.entity.system.SystemProperty"%>
<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.wpupload.entity.compareesptpd.CompareEsptpd"%>
<%@page import="com.dimata.wpupload.entity.compareesptpd.PstCompareEsptpd"%>
<%@page import="java.text.DecimalFormatSymbols"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="com.dimata.qdep.form.FRMQueryString"%>
<%@page import="com.dimata.gui.jsp.ControlCombo"%>
<%@page import="java.util.Calendar"%>
<%@page import="com.dimata.util.Command"%>
<%@page import="com.dimata.util.Formater"%>
<%@page import="java.util.Date"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmESPTPD"%>
<%@page import="com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.wpupload.entity.wpuser.PstAppUserWP"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.NamaBadan"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ESPTPD"%>
<%@page import="java.util.Vector"%>
<%@page import="org.apache.commons.lang.StringEscapeUtils"%>


<%@include file="../main/javainit-wp.jsp" %>
<%
        String[] indoMonth = {
        "",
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
        
        String param = FRMQueryString.requestString(request, "param");
        String[] paramSplit = param.split(" ");
        
        //get data Nama Badan
        String WrNamaBadan = PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"="+paramSplit[0];
        NamaBadan entNamaBadan = new NamaBadan();
        Vector getNamaBadan = PstNamaBadan.list(0, 0, WrNamaBadan,"");
        if (getNamaBadan.size()>0) {
            entNamaBadan = (NamaBadan) getNamaBadan.get(0);
        }
        
        //get data Nama Wp
        String WrNamaWp = PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"="+entNamaBadan.getParentId();
        NamaBadan entNamaWp = new NamaBadan();
        Vector getNamaWp = PstNamaBadan.list(0, 0, WrNamaWp,"");
        if (getNamaBadan.size()>0) {
            entNamaWp = (NamaBadan) getNamaWp.get(0);
        }
        
        //split create date
        String DataCreDate = String.valueOf(entNamaBadan.getCreateDate());
        String CreDate[] = DataCreDate.split("-");
      
%>
<%! 
    String[] indoMonth = {
    "",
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
            
    public String ConDate(String DataDate){
    String Date = "";
    String CreDate[] = DataDate.split("-");
    Date += CreDate[2] +" "+indoMonth[Integer.valueOf(CreDate[1])]+" "+CreDate[0];
    return Date;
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
%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>Report SPT 1</title>
    <link href="../styles/wpupload/css/bootstrap.min.css" rel="stylesheet">
    <link href="../styles/wpupload/css/bootstrap-responsive.min.css" rel="stylesheet">
    <link href="../styles/wpupload/css/font-google.css" rel="stylesheet">
    <link href="../styles/wpupload/css/font-awesome.css" rel="stylesheet">
    <link href="../styles/wpupload/css/style.css" rel="stylesheet">
    <script src="../styles/jqueryPrint.js"></script>
    <script type="text/javascript" src="../styles/printThis.js"></script>
<style>
	body{
		font-size:12px;	
	}
	.squarelabel{
		float:left;
		height:20px;
		line-height:20px;
	}
	.square{
		float:left;
		width:20px;
		height:20px;
		border: thin solid grey;
		margin-left:20px;
                text-align: center;
	}
	
	.square2{
		float:left;
		width:20px;
		height:20px;
		border: thin solid grey;
		text-align: center;
	}
	.square3{
		float:left;
		width:20px;
		height:20px;
		border: thin solid grey;
		border-left:none;
                text-align: center;
	}
	.square4{
		float:left;
		width:20px;
		height:20px;
		border: thin solid grey;
		margin-left:20px;
                text-align: center;
	}
	.square5{
		float:left;
		width:20px;
		height:20px;
		border: thin solid grey;
		border-top:none;
                text-align: center;
		
	}
	.square6{
		float:left;
		width:20px;
		height:20px;
		border: thin solid grey;
		border-left:none;
		border-top:none;
                text-align: center;
	}
	.square7{
		float:left;
		width:20px;
		height:20px;
		border: thin solid grey;
		text-align:center;
		line-height:20px;
	}
	.square8{
		float:left;
		width:200px;
		height:20px;
		border: thin solid grey;
		border-left:none;
		text-align:right;
		line-height:20px;
                padding-right: 10px;
	}
	.square9{
		float:left;
		width:20px;
		height:20px;
		border-bottom: thin solid grey;
		margin-left:20px;
                text-align: center;
	}
	.square10{
		float:left;
		width:20px;
		height:20px;
		border-bottom: thin solid grey;
                text-align: center;
	}
	.space{
		margin-left:10px;
		}
	.space2{
		margin-left:20px;
		}
	.transform{
		/*transform: rotate(90deg);*/
	}
	.tablereport .container {
		width:20cm;
		height:35.56cm;
	}
	.tablereport table{
		margin-left:20px;
		}
        @media print{
            .btnprint {display:none;}
        }
</style>
</head>
 <button style="float: right" class="btn btn-success btnprint" type="button">Cetak</button>
 <%if(paramSplit[2].equals(""+AppSetting.SK_PENGUKUHAN)){%>
 <!--Nomer Formulir  :   <input type="text" id="NoFormulir" value="0">-->
 <%}%>
<body class="tablereport">
    <div class="container" style="margin-left: 5%;">
        <center>
        <div class="row" id="DocSk">
                    <!--set to doc-->
                    <%
                        //get document
                        String id_Doc = "0";
                        Mappinglaporan entMappinglaporan = new Mappinglaporan();
                        String whereClause =  PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_OID_PAJAK]+"="+paramSplit[1]+" AND "
                                            + PstMappinglaporan.fieldNames[PstMappinglaporan.FLD_OID_KETETAPAN]+"="+paramSplit[2]+"";
                        Vector getDocument = PstMappinglaporan.list(0, 0, whereClause, "");
                        if (getDocument.size()>0) {
                            entMappinglaporan = (Mappinglaporan) getDocument.get(0);
                            id_Doc = String.valueOf(entMappinglaporan.getOid_laporan());
                        }
                        String Document = "";
                        Vector getDoc = PstDocMasterTemplate.list(0, 0, PstDocMasterTemplate.fieldNames[PstDocMasterTemplate.FLD_DOC_MASTER_ID]+"="+id_Doc, "");
                        if (getDoc.size()>0) {
                            DocMasterTemplate entDocMasterTemplate = (DocMasterTemplate) getDoc.get(0);
                            Document = entDocMasterTemplate.getText_template();
                        }
                        
                        String[] data = entNamaBadan.getNbNPWPD().split("");
                        String newNpwpd = "";
                        for (int i = 0; i < data.length; i++) {
                            if(data[i].equals(".")){
                                newNpwpd +=",";
                            }else{
                                newNpwpd +=data[i];
                            }
                        }
                        String[] SerialNumber = newNpwpd.split(",");
                        String masaBerlaku=" - ";
                        String bulanBerlakuRomawi = "0";
                        String tmtChek = entNamaBadan.getTmt();
                        if(tmtChek != null){
                            String[] dataMasaBerlaku = entNamaBadan.getTmt().split("-");
                            bulanBerlakuRomawi = dataMasaBerlaku[1];
                            masaBerlaku = dataMasaBerlaku[2]+" "+indoMonth[Integer.valueOf(dataMasaBerlaku[1])]+" "+Integer.valueOf(dataMasaBerlaku[0]);
                        }
                        
                        //get jenis pajak
                        String JenisPajakLaporan = "";
                        Vector getJenisPajak = PstJenisPajak.list(0, 0, PstJenisPajak.fieldNames[PstJenisPajak.FLD_OID_JENIS]+"="+entNamaBadan.getNbKDJenisWP(), "");
                        if(getJenisPajak.size()>0){
                            JenisPajak entJenisPajak = (JenisPajak) getJenisPajak.get(0);
                            JenisPajakLaporan = entJenisPajak.getNama();
                        }
                        
                        if(entNamaBadan.getNbKDJenisWP().equals(""+AppSetting.TYPE_REPORT_ABT)){
                            JenisPajakLaporan="AIR TANAH";
                        }
                        
                         //get jenis usaha
                        String DjenisUsaha= "";
                        String WrJenisUsaha = PstJenisUsaha.fieldNames[PstJenisUsaha.FLD_NOMER]+"="+entNamaBadan.getNbJenisUsaha();
                        Vector getJnsUsaha = PstSubjenisusaha.list(0, 0, WrJenisUsaha, "");
                        Subjenisusaha entSubjenisusaha = new Subjenisusaha();
                        if (getJnsUsaha.size()>0) {
                            entSubjenisusaha = (Subjenisusaha) getJnsUsaha.get(0);
                            DjenisUsaha = entSubjenisusaha.getNama();
                        }else{
                            DjenisUsaha = "Data Tidak Relevan";
                        }
                        //get tahun daftar
                        String[] dataTahun = String.valueOf(entNamaBadan.getCreateDate()).split("-");
                        //serial umber untuk kartu pengenal
                        String nomerPengenal = String.valueOf(SerialNumber[1]).substring(4, 7);
                        //replace to documnet
                        Document = Document.replace("${imageCompany}",String.valueOf(""+approot+"/imgcompany/tbn.png")); 
                        Document = Document.replace("${NamaBadan}",String.valueOf(entNamaBadan.getNbNamaBadan())); 
                        Document = Document.replace("${NbAlamat}",String.valueOf(entNamaBadan.getNbAlamatUsaha())); 
                        Document = Document.replace("${npwpd}",String.valueOf(entNamaBadan.getNbNPWPD())); 
                        Document = Document.replace("${NamaWp}",String.valueOf(entNamaWp.getNbNama())); 
                        Document = Document.replace("${WpAlamat}",String.valueOf(entNamaWp.getNbAlamat())); 
                        Document = Document.replace("${RegDate}", ConDate(DataCreDate)); 
                        Document = Document.replace("${monthReg}",String.valueOf(gnNumToRow(Integer.valueOf(bulanBerlakuRomawi)))); 
                        Document = Document.replace("${yearReg}",String.valueOf(CreDate[0])); 
                        Document = Document.replace("${serialNumber}",String.valueOf(Integer.parseInt(SerialNumber[1]))); 
                        Document = Document.replace("${effectiveDate}", masaBerlaku); 
                        Document = Document.replace("${jenisPajak}", JenisPajakLaporan);
                        Document = Document.replace("${jenisUsaha}", DjenisUsaha);
                        Document = Document.replace("${thDaftar}", dataTahun[0]);
                        Document = Document.replace("${numberPengenal}",nomerPengenal);
                        Document = Document.replace("${kodeJenisPajak}",SerialNumber[0]);
                        Document = Document.replace("${jenisWp}",entNamaBadan.getNbKDJenisWP());
                        
                        //Galang 08 Januari 2026
                        //Pergantian pejabat dengan batas tanggal antara pejabat lama dan pejabat baru
                        //Melalui sistem properti agar lebih mudah maintenancenya serta tidak mengubah kode lagi
                        String batasTanggalPejabatBaru =PstSystemProperty.getValueByName("TANGGAL_SURAT_PEJABAT_BARU");
                        
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                        
                        Date batas = sdf.parse(batasTanggalPejabatBaru);
                        Date input = sdf.parse(DataCreDate);
                                                
                        String namaPejabat = PstSystemProperty.getValueByName("NAMA_PEJABAT_LAMA");
                        String nipPejabat = PstSystemProperty.getValueByName("NIP_PEJABAT_LAMA");
                        String jabatanPejabat = PstSystemProperty.getValueByName("JABATAN_PEJABAT_LAMA");
                        String namaJabatan = PstSystemProperty.getValueByName("NAMA_JABATAN_LAMA");
                        
                        if(input.after(batas) || input.equals(batas)){
                            namaPejabat = PstSystemProperty.getValueByName("NAMA_PEJABAT_BARU");
                            nipPejabat = PstSystemProperty.getValueByName("NIP_PEJABAT_BARU");
                            jabatanPejabat = PstSystemProperty.getValueByName("JABATAN_PEJABAT_BARU");
                            namaJabatan = PstSystemProperty.getValueByName("NAMA_JABATAN_BARU");                                                                                        
                        }                                                                                                                           
                        Document = Document.replace("${namaJabatan}", namaJabatan);                                                                         
                        Document = Document.replace("${namaPejabat}", namaPejabat);
                        Document = Document.replace("${jabatanPejabat}", jabatanPejabat);
                        Document = Document.replace("${nipPejabat}", nipPejabat);
                        
                        
                    %>
                    
                    <%if(!id_Doc.equals("0")){%>
                        <%=Document%>
                    <%}%>
        </div>
        </center>
    </div>
</body>
<script type="text/javascript">
        $(document).ready(function (){
            $('.btnprint').click(function(){
                 $('#DocSk').printThis();
                 //$.print(".tablereport");
                 //window.print();
             });
            $("#NoFormulir").keyup(function (){
                var NoDoc = $("#NoFormulir").val();
                $("#formatNumer").text(NoDoc);
            });
        });
        </script> 
        <!--<button style="float: right" class="btn btn-success btnprint" type="button">Cetak</button>-->
</html>
