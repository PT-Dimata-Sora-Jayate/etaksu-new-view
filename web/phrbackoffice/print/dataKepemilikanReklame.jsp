<%@page import="java.util.HashMap"%>
<%@page import="org.json.JSONObject"%>
<%@page import="org.json.JSONArray"%>
<%@page import="com.dimata.wpupload.entity.reklame.Reklamepermohonan"%>
<%@page import="com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklamepermohonan"%>
<%@page import="com.dimata.wpupload.entity.reklame.PstReklameKategori"%>
<%@page import="com.dimata.wpupload.entity.reklame.ReklameKategori"%>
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

<%@ page contentType="application/vnd.ms-excel" pageEncoding="ISO-8859-1" %>
<%response.setHeader("Content-Disposition","attachment;filename=Laporan Kepemilikan Reklame.xls"); %>
<%
    int col = 8;
    int coltdd = 3;
    int height = 20;
    String titleRepost = "";
    String namakabib = PstSystemProperty.getValueByName("NAMA_KEPALA_BIDANG");
    String nipkabib = PstSystemProperty.getValueByName("NIP_KEPALA_BIDANG");
 %>
 <%!
    public static String dataNamaBadan(NamaBadan namaBadan){
        String data = "";
//        data += "Nama Usaha     : "+namaBadan.getNbNamaBadan()+"\n";
//        data += "NIK                   : -"+"\n";
//        data += "NPWPD            : "+namaBadan.getNbNPWPD()+"\n";
//        data += "Alamat              : "+namaBadan.getNbAlamatUsaha()+"\n";
//        data += "No Hp/Hp         : "+namaBadan.getnNoTelepon()+"";
        data += "<table>"
                + "<tr>"
                    + "<td>Nama Usaha</td>"
                    + "<td>:</td>"
                    + "<td>"+namaBadan.getNbNamaBadan()+"</td>"
                + "</tr>"
                + "<tr>"
                    + "<td>NIK</td>"
                    + "<td>:</td>"
                    + "<td>-</td>"
                + "</tr>"
                + "<tr>"
                    + "<td>NPWPD</td>"
                    + "<td>:</td>"
                    + "<td>"+namaBadan.getNbNPWPD()+"</td>"
                + "</tr>"
                + "<tr>"
                    + "<td>Alamat</td>"
                    + "<td>:</td>"
                    + "<td>"+namaBadan.getNbAlamatUsaha()+"</td>"
                + "</tr>"
                + "<tr>"
                    + "<td>No Hp/Hp</td>"
                    + "<td>:</td>"
                    + "<td>"+namaBadan.getnNoTelepon()+"</td>"
                + "</tr>"
                + "</table>";
        return data;
    }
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
                    <td height="<%=height%>" colspan="<%=col%>" valign="middle" class="command">
                        <b>
                            <strong>
                                <center>REPORT KEPEMILIKAN REKLAME</center>
                            </strong>
                        </b>
                    </td>
                </tr>
        </table>
        <br>
        <table border='1'>
            <tr>
                <td>NO</td>
                <td>Nama WP</td>
                <td>Jumlah Media</td>
                <td>Lokasi</td>
                <td>Ukuran Reklame</td>
                <td>Ket</td>
            </tr>
            <%
            String wrClause = " `PARENT_ID` <> 0 AND `KODE_JENIS_WP` = 4 ";
            String order = " `NPWPD` ASC";
            Vector listWp = PstNamaBadan.list(0, 0, wrClause, order);
            int no = 1;
            
            for (int i = 0; i < listWp.size(); i++) {
                NamaBadan namaBadan = (NamaBadan)listWp.get(i);
            
                int jmlhRek = PstReklameSkpdMain.countReklame(namaBadan.getOID());
                
                int main = 1;  
                String whereKec = " main.`BADAN_ID` = "+namaBadan.getOID();
                String orderKec = " GROUP BY detail.`ID_KEC`";
                Vector dataKec = PstReklameSkpdMain.getDataKepemilikan(whereKec, orderKec, namaBadan.getOID());
            %>
            <tr>
                <td valign="top"><%=no%></td>
                <td><%=dataNamaBadan(namaBadan)%></td>
                <td valign="top"><%=jmlhRek%></td>
                    <%
                    String wilayah = "<table border='1'>";
                    String Ukuran = "<table border='1'>";
                    String ket = "<table border='1'>";
                    for (int j = 0; j < dataKec.size(); j++) {
                        HashMap<String,String> dataParent = (HashMap) dataKec.get(j);
                        wilayah += "<tr><td valign='top' bgcolor='yellow'>"+main+"."+dataParent.get("NMKEC")+"</td></tr>";
                        Ukuran += "<tr><td bgcolor='yellow'></td></tr>";
                        ket += "<tr><td bgcolor='yellow'></td></tr>";
                        int detail = 1;
                        String whereChild = " main.`BADAN_ID` = "+namaBadan.getOID()+" AND detail.`ID_KEC` = "+dataParent.get("IDKEC");
                        String orderChild = "";
                        Vector dataWilayahChild = PstReklameSkpdMain.getDataKepemilikan(whereChild, orderChild, namaBadan.getOID());
                        for (int b = 0; b < dataWilayahChild.size(); b++) {
                            HashMap<String,String> dataChild = (HashMap) dataWilayahChild.get(b);
                            wilayah +="<tr><td valign='top'>"+main+"."+detail+"."+dataChild.get("LOKASI")+"</td></tr>";
                            Ukuran += "<tr><td valign='top'>"+dataChild.get("PANJANG")+"x"+dataChild.get("LEBAR")+"x"+dataChild.get("SISI")+"x"+dataChild.get("JUMLAH")+"</td></tr>";
                            ket += "<tr><td valign='top'>-</td></tr>";
                            detail++;
                        }
                        main++;
                    }
                    wilayah +="</table>";
                    Ukuran +="</table>";
                    ket +="</table>";
                    %>
                <td><%=wilayah%></td>
                <td><%=Ukuran%></td>
                <td><%=ket%></td>
            </tr>
            <% 
                no++;
            }
            %>
        </table>
        <br>
        <table width="100%" cellspacing="0" cellpadding="3">
            <tr align="left" valign="top">
                <td colspan="<%=coltdd%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong>KEPALA BIDANG PAJAK DAERAH LAINNYA, DANA TRANSFER</strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="<%=coltdd%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong>DAN PENERIMAAN LAIN-LAIN</strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td height="50" colspan="<%=coltdd%>" valign="middle" class="command">
                </td>
                <td height="50" colspan="3" valign="middle" class="command">
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="<%=coltdd%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong><div style='text-decoration: underline'><%=namakabib%></div></strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="<%=coltdd%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b ><strong>Pembina</strong> </b></center>
                </td>
            </tr>
            <tr align="left" valign="top">
                <td colspan="<%=coltdd%>" valign="middle" class="command">
                </td>
                <td colspan="3" valign="middle" class="command">
                    <center><b><strong>NIP.<%=nipkabib%></strong> </b></center>
                </td>
            </tr>
        </table>
        
    </body>
</html>
