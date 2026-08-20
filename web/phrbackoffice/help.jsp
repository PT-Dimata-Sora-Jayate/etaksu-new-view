<%@page import="com.dimata.gui.jsp.ControlCombo"%>
<%@page import="com.dimata.saras.entity.admin.AppObjInfo"%>
<%@page import="com.dimata.saras.entity.admin.PstAppUser"%>
<%@page import="com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpuser.PstAppUserWP"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.NamaBadan"%>
<%@page import="java.util.Vector"%>
<%@page import="com.dimata.wpupload.session.SessUserWPSession"%>

<%@ include file = "../main/javainit.jsp" %>
<%@ include file = "../main/checkuser.jsp" %>
<%@include file="menu/menuactive.jsp" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <title>Home | <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <link href="css/styles.css" rel="stylesheet" />
        <link href="https://cdn.datatables.net/1.10.20/css/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
        <script src="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.1/js/all.min.js" crossorigin="anonymous"></script>
    </head>
    <body class="sb-nav-fixed">
        <nav class="sb-topnav navbar navbar-expand navbar-dark bg-green" style="background-color: #00ba8b">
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
                        <h1 class="mt-4">Manual Book</h1>
                        <ol class="breadcrumb mb-4">
                            <li class="breadcrumb-item active">Manual Book pemakaian aplikasi I-Taksu</li>
                        </ol>
                        <div class="row">
                            <div class="col-xl-12">
                                <% String dftIsi = "conten-daftar-isi"; %>
                                <div class="card mb-4">
                                    <div class="card-header">
                                        <i class="fas fa-chart-bar mr-1"></i>
                                        Daftar Isi
                                        <div style="float: right">
                                            <button class="btn btn-primary btn-<%=dftIsi%>" onclick="hideCon('<%=dftIsi%>')">Sembunyikan Konten</button>
                                            <button class="btn btn-primary btns-<%=dftIsi%>" onclick="showCon('<%=dftIsi%>')" style="display: none">Tampilkan Konten</button>
                                        </div>
                                    </div>
                                    <div class="contect <%=dftIsi%>">
                                        <div style="padding: 10px">
                                            <div class="row" ><div class="col-2"><h5>Air Bawah Tanah(ABT)</h5></div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Manajemen Wp</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Manajemen Pelaporan</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Pembayran Manual</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Report</div></div>
                                            
                                            <div class="row" ><div class="col-2"><h5>Parkir</h5></div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Manajemen Wp</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Manajemen Pelaporan</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Pembayran Manual</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Report</div></div>
                                            
                                            <div class="row" ><div class="col-2"><h5>Penerangan Jalan</h5></div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Manajemen Wp</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Manajemen Pelaporan</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Pembayran Manual</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Report</div></div>
                                            
                                            <div class="row" ><div class="col-2"><h5>Reklame</h5></div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Manajemen Wp</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Manajemen Pelaporan</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Pembayaran Manual</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Pengembalian JBB</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Pembayaran Manual</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Report</div></div>
                                            
                                            <div class="row" ><div class="col-2"><h5>Pelaporan Pajak</h5></div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Air Bawah Tanah(ABT)</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Parkir</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Penerangan Jalan</div></div>
                                            <div class="row" style="margin-left: 20px"><div class="col-3">Reklame</div></div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div class="col-xl-12">
                                <% String mnjwp = "mnj-wp"; %>
                                <div class="card mb-4">
                                    <div class="card-header">
                                        <i class="fas fa-chart-bar mr-1"></i>
                                        Manajemen Wajib Pajak
                                        <div style="float: right">
                                            <button class="btn btn-primary btn-<%=mnjwp%>" onclick="hideCon('<%=mnjwp%>')">Sembunyikan Konten</button>
                                            <button class="btn btn-primary btns-<%=mnjwp%>" onclick="showCon('<%=mnjwp%>')" style="display: none">Tampilkan Konten</button>
                                        </div>
                                    </div>
                                    <div class="contect <%=mnjwp%>">
                                        <div style="padding: 10px">
                                            <div class="row" ><div class="col-2"><h5>Air Bawah Tanah(ABT)</h5></div></div>
                                            <div class="row" ><div class="col-2"><h5>Parkir</h5></div></div>
                                            <div class="row" ><div class="col-2"><h5>Penerangan Jalan</h5></div></div>
                                            <div class="row" ><div class="col-2"><h5>Reklame</h5></div></div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </main>
                <%@include file="../footer.jsp" %>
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
            
            function hideCon(data){
                $("."+data).fadeOut(600);
                $(".btns-"+data).fadeIn(600);
                $(".btn-"+data).hide();
            }
            function showCon(data){
                $("."+data).fadeIn(600);
                $(".btn-"+data).fadeIn(600);
                $(".btns-"+data).hide();
            }
        </script>
    </body>
</html>
