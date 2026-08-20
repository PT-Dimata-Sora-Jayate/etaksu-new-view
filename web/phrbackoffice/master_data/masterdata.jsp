<%@page import="com.dimata.gui.jsp.ControlCombo"%>
<%@page import="com.dimata.saras.entity.admin.AppObjInfo"%>
<%@page import="com.dimata.saras.entity.admin.PstAppUser"%>
<%@page import="com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpuser.PstAppUserWP"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan"%>
<%@page import="com.dimata.wpupload.entity.wpnamabadan.NamaBadan"%>
<%@page import="java.util.Vector"%>
<%@page import="com.dimata.wpupload.session.SessUserWPSession"%>

<%@ include file = "../../main/javainit.jsp" %>
<%@ include file = "../../main/checkuser.jsp" %>
<%@include file="../menu/menuactive.jsp" %>
<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Master Data | <%=appName%></title>
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="../css/styles.css" rel="stylesheet" />
        <link href="https://cdn.datatables.net/1.10.20/css/dataTables.bootstrap4.min.css" rel="stylesheet" crossorigin="anonymous" />
        <script src="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/5.15.1/js/all.min.js" crossorigin="anonymous"></script>
    </head>
    <body class="sb-nav-fixed">
        <nav class="sb-topnav navbar navbar-expand navbar-dark bg-green" style="background-color: #00ba8b">
            <%@include file="../menu/menutop.jsp" %>
        </nav>
        <div id="layoutSidenav">
            <div id="layoutSidenav_nav">
                <nav class="sb-sidenav accordion sb-sidenav-dark" id="sidenavAccordion">
                    <%@include file="../menu/menuleft.jsp" %>
                </nav>
            </div>
            <div id="layoutSidenav_content">
                <main>
                    <div class="container-fluid">
                        <h1 class="mt-4">Master Data</h1>
                        <ol class="breadcrumb mb-4">
                            <li class="breadcrumb-item active">Master Data</li>
                        </ol>
                        <div class="row">
                            <div class="col-xl-3 col-md-6">
                                <div class="card mb-4" style="color: black;background-color:#1574d4">
                                    <div class="card-body text-white">Master Pajak</div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="jenis-instansi.jsp" style="color: black">Jenis Instansi</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="jenis-ketetapan.jsp" style="color: black">Jenis Ketetapan</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="mapping-ketetapan.jsp" style="color: black">Mapping Ketetapan</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                </div>
                            </div>
                            <div class="col-xl-3 col-md-6">
                                <div class="card mb-4" style="color: black ;background-color:#cf19cf">
                                    <div class="card-body text-white">Jenis Usaha</div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="jenis_usaha.jsp" style="color: black">Jenis Usaha</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="kategori_usaha.jsp" style="color: black">Kategori Usaha</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="sub_jenis_usaha.jsp" style="color: black">Sub Jenis Usaha</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                </div>
                            </div>
                            <div class="col-xl-3 col-md-6">
                                <div class="card mb-4" style="color: black;background-color:#482fba">
                                    <div class="card-body text-white">Master Wilayah</div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="master-kabupaten.jsp" style="color: black">Kabupaten / Kota</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="master-kecamatan.jsp" style="color: black">Kecamatan</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="master-kelurahan.jsp" style="color: black">Kelurahan</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="master-banjar.jsp" style="color: black">Banjar</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                </div>
                            </div>
                            <div class="col-xl-3 col-md-6">
                                <div class="card mb-4" style="color: black ;background-color:#db2121">
                                    <div class="card-body text-white">Master Dokumen</div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="dokumen-template.jsp" style="color: black">Dokumen Template</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="doc-tipe.jsp" style="color: black">Tipe Dokumen</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="doc-map-pajak.jsp" style="color: black">Mapping Dokumen Pajak</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="nama-kabid.jsp" style="color: black">Nama Kabid</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="../error_page/404.jsp" style="color: black">Nama Kaban</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="row">
                            <div class="col-xl-3 col-md-6">
                                <div class="card mb-4" style="color: black ;background-color:#2f80ba">
                                    <div class="card-body text-white">Pajak Air Bawah Tanah</div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="pdam-tarif.jsp" style="color: black">Tarif Air Bawah Tanah</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                </div>
                            </div>
                            <div class="col-xl-3 col-md-6">
                                 <div class="card mb-4" style="color: black ;background-color:#ba2f70">
                                    <div class="card-body text-white">Pajak Parkir</div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="parkir-tarif.jsp" style="color: black">Tarif Parkir</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                </div>
                            </div>
                            <div class="col-xl-3 col-md-6">
                                <div class="card mb-4" style="color: black ;background-color:#ba772f">
                                    <div class="card-body text-white">Pajak Reklame</div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="reklame-tarif.jsp" style="color: black">Tarif Reklame</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="reklame-periode.jsp" style="color: black">Periode Reklame</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="reklame_kategori.jsp" style="color: black">Kategori Reklame</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="reklame-satuan.jsp" style="color: black">Satuan Reklame</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="reklame-jenis.jsp" style="color: black">Jenis Raklame</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                </div>
                            </div>
                            <div class="col-xl-3 col-md-6">
                                 <div class="card mb-4" style="color: black ;background-color:#ba2f70">
                                    <div class="card-body text-white">Penerangan Jalan</div>
                                    <div class="card-footer d-flex align-items-center justify-content-between bg-white">
                                        <a class="text-black" href="parkir-tarif.jsp" style="color: black">Tarif Parkir</a>
                                        <div class="text-black"><i class="fas fa-angle-right"></i></div>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </main>
                <%@include file="../../footer.jsp" %>
            </div>
        </div>
        <script src="<%=rootLoc%>js/dashboard/jquery.min.js"></script>
        <script src="<%=rootLoc%>js/dashboard/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
        <script src="<%=rootLoc%>js/scripts.js"></script>
        <script src="<%=rootLoc%>js/dashboard/jquery.dataTables.min.js" crossorigin="anonymous"></script>
        <script src="<%=rootLoc%>js/dashboard/dataTables.bootstrap4.min.js" crossorigin="anonymous"></script>
        <script src="<%=rootLoc%>assets/demo/datatables-demo.js"></script>
        <script src="<%=rootLoc%>js/dashboard/all.min.js" crossorigin="anonymous"></script>
        <script src="../../styles/sweetalert.js"></script>
        <script src="../../styles/mask.js"></script>
    </body>
</html>
