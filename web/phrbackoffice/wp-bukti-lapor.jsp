<%@page import="org.json.JSONObject"%>
<%@page import="org.json.JSONArray"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%@page import="com.dimata.common.entity.system.SystemProperty"%>
<%@page import="com.dimata.saras.entity.admin.AppObjInfo"%>
<%@page import="com.dimata.wpupload.entity.esptpd.PstESPTPD"%>
<%@page import="com.dimata.wpupload.entity.esptpd.ESPTPD"%>
<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.qdep.form.FRMQueryString"%>
<%@page import="com.dimata.gui.jsp.ControlCombo"%>
<%@page import="java.util.Calendar"%>
<%@page import="com.dimata.util.Command"%>
<%@page import="com.dimata.util.Formater"%>
<%@page import="java.util.Date"%>
<%@page import="com.dimata.wpupload.form.esptpd.FrmESPTPD"%>
<%@page import="com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan"%>
<%@page import="com.dimata.wpupload.form.wpnamabadan.FrmSubjenisusaha"%>
<%@page import="com.dimata.wpupload.entity.wpuser.PstAppUserWP"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.NamaBadan"%>
<%@page import="java.util.Vector"%>
<%@page import="com.dimata.saras.entity.admin.PstAppUser"%>

<%@ include file = "../main/javainit.jsp" %>
<%@ include file = "../main/checkuser.jsp" %>
<%@include file="menu/menuactive.jsp" %>
<%
    pelaporan = "";
    pelaporanChil = "show";
%>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Dashboard - SB Admin</title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="css/styles.css" rel="stylesheet" />
        <link href="https://cdn.datatables.net/1.10.20/css/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
        <style type="text/css">
            #dataList li{
                background-color: #cccccc;
                height: 30px;
                line-height: 30px;
            }
            #dataList li button{
                width: 100%;
                background-color: transparent;
                border: none;
            }
            #dataList li:hover{
                background-color: #ffffff;
            }
        </style>
    </head>
    <%
        Calendar cal = Calendar.getInstance();
        int currentYear =  cal.get(Calendar.YEAR);
        int nowYear = currentYear;
    %>
    <body class="sb-nav-fixed">
        <nav class="sb-topnav navbar navbar-expand navbar-dark" style="background-color: #00ba8b">
            <%@include file="menu/menutop.jsp" %>
        </nav>
        <div id="layoutSidenav">
            <div id="layoutSidenav_nav">
                <nav class="sb-sidenav accordion sb-sidenav-dark" id="sidenavAccordion">
                    <%@include file="menu/menuleft.jsp" %>
                </nav>
            </div>
            <div id="layoutSidenav_content">
                <main>
                    <div class="container-fluid">
                        <h1 class="mt-4">Bukti Lapor</h1>
                        <br>
                        <div class="card mb-4">
                            <div class="card-header">
                                <i class="fas fa-table mr-1"></i>
                                Bukti Lapor
                            </div>
                            <div class="col-lg-12 formDatabank" id="menuSearch">
                            </div>
                            <hr>
                            <div class="col-lg-12" id="menuprint">
                                <%if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PAJAK,AppObjInfo.OBJ_DATA_BANK, AppObjInfo.COMMAND_PRINT)){%>
                                <div>
                                    <div style="float: right;margin-right:10px">
                                        <button style="margin-left: 10px;display: none" type="button" value="0" class="btn btn-outline-secondary printDataBankExcle">Export Excle</button> <!--id="btnTambahWP">-->
                                    </div>
                                </div><div style="float: right;margin-right: 10px">
                                    <button style="margin-left: 10px;display: none" type="button" value="0" class="btn btn-outline-secondary printDataBankPdf">Print PDF</button>
                                </div>
                                <%}%>
                            </div>
                            <div class="card-body">
                                <div class="table-responsive" id="tbDataBank">
                                    <table class="table table-bordered" style="font-size:  14px" id="tabledatalist" width="100%" cellspacing="0">
                                        <thead>
                                            <tr>
                                                <th>NO</th>
                                                <th>BULAN</th>
                                                <th>TGL LAPOR</th>
                                                <th>PAJAK</th>
                                                <th>TGL BAYAR</th>
                                                <th>JUMLAH BAYAR</th>
                                                <th>SISA</th>
                                            </tr>
                                        </thead>
                                    </table>
                                </div>
                            </div>
                        </div>
                    </div>
                </main>
                <footer class="py-4 bg-light mt-auto">
                    <div class="container-fluid">
                        <div class="d-flex align-items-center justify-content-between small">
                            <div class="text-muted">&copy; 2015 DISPENDA.</div>
                            <div>
                                <a href="#">Privacy Policy</a>
                                &middot;
                                <a href="#">Terms &amp; Conditions</a>
                            </div>
                        </div>
                    </div>
                </footer>
            </div>
        </div>
        <div id="add-edit-modal" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        <h4 class="modal-title">Tambah Wajib Pajak</h4>
                    </div>
                    <form id="<%= FrmNamaBadan.FRM_NAME_NAMABADAN %>" enctype="multipart/form-data">
                        <input type="hidden" name="FRM_FIELD_DATA_FOR" id="generaldatafor">
                        <input type="hidden" name="command" value="<%= Command.SAVE %>">      
<!--                        <div class="modal-body" class="box-body addedit_wp">
                        </div>-->
                        <div class="modal-footer">
                            <input type="button" value="Simpan" id="btnSimpanWP" class="btn btn-success">
                            <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
        <div id="add-edit-modal2" class="modal fade">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <h4 class="modal-title" id="title-addedt">Tambah Usaha</h4>
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                    </div>
                    <form id="<%= FrmNamaBadan.FRM_NAME_NAMABADAN %>_2" enctype="multipart/form-data">
                        <input type="hidden" name="FRM_FIELD_DATA_FOR" id="generaldatafor">
                        <input type="hidden" name="command" value="<%= Command.SAVE %>">
                        <div class="modal-body">
                            <div class="box-body addedit_usaha">

                            </div>
                        </div>
                        <div class="modal-footer addeditWp">
                            <input type="button" value="Simpan" id="btnSimpanUsaha" class="btn btn-success">
                            <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
        <!-- modal untuk report -->
        <div id="reportSPT"  class="modal fade modals" tabindex="-1" style="width: 100%">
            <div class="modal-dialog modal-xl">
                <div class="modal-content">
                    <div class="modal-header">
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        <h4 class="modal-title"></h4>
                    </div>
                    <div class="modal-body" >
                         <div id="map" style="display:none;">
                            <iframe id="iniiframe" style="zoom:0.60" width="99.6%" height="920" frameborder="0"></iframe>
                         </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                    </div>
                </div>
            </div>
        </div>

        <div id="list-modal" class="modal fade" style="width: 90%;left: 0;margin-left: 5%;">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        <h4 class="modal-title">Daftar Usaha</h4>
                    </div>
        <!--            <form id="FRM_LIST_USAHA" enctype="multipart/form-data">-->
                        <input type="hidden" name="FRM_FIELD_DATA_FOR" id="generaldatafor">
                        <div class="modal-body">
                            <div class="row">
                                <div class="col-md-12">
                                    <div class="box-body list_usaha">

                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="modal-footer">
                            <!--<input type="button" value="Tambah" id="btnTambahUsaha" class="btn btn-success">-->
                            <button type="button" data-dismiss="modal" class="btn btn-danger">Tutup</button>
                        </div>
        <!--	    </form>-->
                </div>
            </div>
        </div>

        <div id="loadSystem" class="modal fade" tabindex="-1">
            <div class="modal-dialog">
                <div class="modal-content">
                    <div class="modal-header">
                        <button type="button" class="close" data-dismiss="modal" aria-hidden="true">&times;</button>
                        <h4 class="modal-title">Mohon Menunggu</h4>
                    </div>
                    <div class="modal-body">
                        <div id="loadSystem"></div>
                    </div>
                    <div class="modal-footer">
                    </div>
                </div>
            </div>
        </div> 
        
        <script src="js/dashboard/jquery.min.js"></script>
        <script src="js/dashboard/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
        <script src="js/scripts.js"></script>
        <script src="js/dashboard/jquery.dataTables.min.js" crossorigin="anonymous"></script>
        <script src="js/dashboard/dataTables.bootstrap4.min.js" crossorigin="anonymous"></script>
        <script src="assets/demo/datatables-demo.js"></script>
        <script src="js/dashboard/all.min.js" crossorigin="anonymous"></script>
        <script src="../styles/sweetalert.js"></script>
        <script src="../styles/mask.js"></script>
        <script type="text/javascript">
            $(document).ready(function(){
                formDataBank(0,<%=nowYear%>);
                function formDataBank(idBadan,tahun){
                    $.ajax({
                        type	    : "POST",
                        url             : "<%= approot %>/dataBankAjax?command=<%=Command.MOD_DATA_BANK%>&idBadan="+idBadan+"&tahun="+tahun,
                        cache	    : false,
                    success         : function(data){
                        $(".formDatabank").html(data);
                    },
                    error : function(data){
                        alert(data);
                    }
                    }).done(function(){
                    });
                }

                //keyup npwpd(cari nama badan)
                $(".formDatabank").on("keyup","#dataNPWPD",function (){
                    var dataSerarch = $("#dataNPWPD").val();
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/dataBankAjax?command=<%=Command.AUTO_COMPLETE %>&dataSerarch="+dataSerarch,
                        cache	    : false,
                        success    : function(data){
                            $("#dataList").html(""+data);
                        }
                    });
                });
                //get data nama badan
                 $(".formDatabank").on("click","#getDataPaymnet",function (){
                    var idNamaBadan = $(this).val();
                    var dataNpwpd = $(this).data("npwpd");
                    var jenisPajak = $(this).data("jnspajak");
        //            alert(jenisPajak);
                    $("#dataIdBadan").val(idNamaBadan);
                    $("#dataNPWPD").val(dataNpwpd);
                    $("#jenisPajak").val(jenisPajak);

                    //get data badan
                    var dataTahun = $("#dataTahun").val();
                    formDataBank(idNamaBadan,dataTahun);

                     $("#dataList").html("");

                     //show tb databank
                     showTableDataBank();

                     //show button print
                     $(".printDataBankPdf").show();
                     $(".printDataBankExcle").show();
                });

                //tahun change
                $(".formDatabank").on("change","#dataTahun",function (){
                    //show tb databank
                     showTableDataBank();
                });

                //function show table 
                function showTableDataBank(){
                    var jenisPajak = $("#jenisPajak").val();
        //            alert(jenisPajak);
                    var idNamaBadan = $("#dataIdBadan").val();
                    var dataTahun = $("#dataTahun").val();
                    $.ajax({
                        type	    : "POST",
                        url	    : "<%= approot %>/dataBankAjax?command=<%=Command.TB_DATA_BANK %>&idNamaBadan="+idNamaBadan+"&tahunPajak="+dataTahun+"&jenisPajak="+jenisPajak+"",
                        cache	    : false,
                        success    : function(data){
                            $("#tbDataBank").html(""+data);
                        }
                    });
                }

                $(".printDataBankPdf").click(function (){
                    var jenisPajak = $("#jenisPajak").val();
                    var periode = $("#dataTahun").val();
                    var idBadan = $("#dataIdBadan").val();
                    var myWindow = window.open("<%=approot%>/printDataBank?idBadan="+idBadan+"&periode="+periode+"&jenisPajak="+jenisPajak+"","",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                    if (window.focus) 
                     {
                       myWindow.focus();
                     }
                });
                $(".printDataBankExcle").click(function (){
                    var jenisPajak = $("#jenisPajak").val();
                    var periode = $("#dataTahun").val();
                    var idBadan = $("#dataIdBadan").val();
                    var myWindow = window.open("print/dataBank_excle.jsp?idBadan="+idBadan+"&periode="+periode+"&jenisPajak="+jenisPajak+"","",'scrollbars=yes,status=yes,width=750,height=600,resizable=yes');
                    if (window.focus) 
                     {
                       myWindow.focus();
                     }
                });
            });
        </script>
    </body>
</html>