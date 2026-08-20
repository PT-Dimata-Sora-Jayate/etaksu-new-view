<%@page import="com.dimata.wpupload.automatic.manager.DTaxManagerAutoAbt"%>
<%@page import="com.dimata.wpupload.automatic.manager.DTaxManagerAutoRek"%>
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

<%
    psysprop = "active";
    msysprop = "show";
%>
<!DOCTYPE html>
<%
    int action = FRMQueryString.requestInt(request, "action");
    
    //reklame
    DTaxManagerAutoRek dTaxManagerAutoRek = new DTaxManagerAutoRek();
    boolean runautorek = dTaxManagerAutoRek.getStatus();
    String statusrek = dTaxManagerAutoRek.getstatus();
    if(action == 1){
        if(dTaxManagerAutoRek.getStatus() == false){
            dTaxManagerAutoRek.startMonitor();
        }
    }else if(action == 2){
        dTaxManagerAutoRek.stopMonitor();
    }
    
    //abt
    DTaxManagerAutoAbt dTaxManagerAutoAbt = new DTaxManagerAutoAbt();
    boolean runautoabt = dTaxManagerAutoAbt.getStatus();
    String statusabt = dTaxManagerAutoAbt.getstatus();
    if(action == 3){
        if(dTaxManagerAutoAbt.getStatus() == false){
            dTaxManagerAutoAbt.startMonitor();
        }
    }else if(action == 4){
        dTaxManagerAutoAbt.stopMonitor();
    }
    

    response.setIntHeader("Refresh", 5);
%>
<html lang="en">
    <head>
        <meta charset="utf-8" />
        <meta http-equiv="X-UA-Compatible" content="IE=edge" />
        <meta name="viewport" content="width=device-width, initial-scale=1, shrink-to-fit=no" />
        <meta name="description" content="" />
        <meta name="author" content="" />
        <title>Automatic | <%=appName%></title>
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
                        <h1 class="mt-4">AUTOMATIC CANCEL PAYMENT</h1>
                        <ol class="breadcrumb mb-4">
                            <li class="breadcrumb-item active">Automatic Cancel Payment</li>
                        </ol>
                        <div class="row">
                            <div class="col-xl-4">
                                <div class="card mb-4">
                                    <div class="card-header">
                                        <i class="fas fa-robot"></i>
                                        Instansi Reklame
                                    </div>
                                    <div class="card-body align-content-center">
                                        <div class="col-lg-12" id="menuSearch">
                                            <div class="row">
                                                <div class="col-sm-12">
                                                    <div class="input-group">
                                                        Status : <%=statusrek%>
                                                    </div>
                                                    <div class="input-group mt-4">
                                                        <form name="AUTO_REK_FRM" id="AUTO_REK_FRM"  method ="post" action="" role="form">
                                                            <input type="hidden" name="action" id="actionautorek" value="1">
                                                            <button type="button" class="btn btn-primary" id="startatuorek" <%=(runautorek) ? "disabled" : ""%>>Start</button>
                                                            <button type="button" class="btn btn-danger ml-1" id="stopautorek" <%=(runautorek) ? "" : "disabled"%>>Stop</button>
                                                        </form>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            
                            <div class="col-xl-4">
                                <div class="card mb-4">
                                    <div class="card-header">
                                        <i class="fas fa-robot"></i>
                                        Instansi ABT
                                    </div>
                                    <div class="card-body align-content-center">
                                        <div class="col-lg-12" id="menuSearch">
                                            <div class="row">
                                                <div class="col-sm-12">
                                                    <div class="input-group">
                                                        Status : <%=statusabt%>
                                                    </div>
                                                    <div class="input-group mt-4">
                                                        <form name="AUTO_ABT_FRM" id="AUTO_ABT_FRM"  method ="post" action="" role="form">
                                                            <input type="hidden" name="action" id="actionautoabt" value="3">
                                                            <button type="button" class="btn btn-primary" id="startabtauto" <%=(runautoabt) ? "disabled" : ""%>>Start</button>
                                                            <button type="button" class="btn btn-danger ml-1" id="stopabtauto" <%=(runautoabt) ? "" : "disabled"%>>Stop</button>
                                                        </form>
                                                    </div>
                                                </div>
                                            </div>
                                        </div>
                                    </div>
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
        <script src="../js/dashboard/jquery.min.js"></script>
        <script src="../js/dashboard/bootstrap.bundle.min.js" crossorigin="anonymous"></script>
        <script src="../js/scripts.js"></script>
        <script src="../js/dashboard/jquery.dataTables.min.js" crossorigin="anonymous"></script>
        <script src="../js/dashboard/dataTables.bootstrap4.min.js" crossorigin="anonymous"></script>
        <script src="../assets/demo/datatables-demo.js"></script>
        <script src="../js/dashboard/all.min.js" crossorigin="anonymous"></script>
        <script src="../../styles/sweetalert.js"></script>
        <script src="../../styles/mask.js"></script>
        
        <script type="text/javascript">
            $(document).ready(function(){
                $("#layoutSidenav_content #startatuorek").click(function (){
                    $("#layoutSidenav_content #AUTO_REK_FRM").submit();
                });
                $("#layoutSidenav_content #stopautorek").click(function (){
                    $("#layoutSidenav_content #actionautorek").val("2");
                    $("#layoutSidenav_content #AUTO_REK_FRM").submit();
                });
                
                $("#layoutSidenav_content #startabtauto").click(function (){
                    $("#layoutSidenav_content #AUTO_ABT_FRM").submit();
                });
                $("#layoutSidenav_content #stopabtauto").click(function (){
                    $("#layoutSidenav_content #actionautoabt").val("4");
                    $("#layoutSidenav_content #AUTO_ABT_FRM").submit();
                });
            });
        </script>
    </body>
</html>
