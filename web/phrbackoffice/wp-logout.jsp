<%@page  language="java" %>
<!DOCTYPE html>
<%@include file="../main/javainit-wp.jsp" %>
<%    try {
        if (userSessionWp.isLoggedIn() == true) {
            userSessionWp.printAppUser();
            userSessionWp.doLogout();
            session.removeValue(SessUserWPSession.HTTP_SESSION_WPNAME);
        }
        if (userSessionWp != null) {
            session.removeValue(SessUserWPSession.HTTP_SESSION_WPNAME);
        }
    } catch (Exception exc) {
        System.out.println(" ==> Exception during logout user");
    }
%>
<html lang="en">

    <head>
        <meta charset="utf-8">
        <title>Keluar Sistem - Wajib Pajak</title>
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

    <style>
        body { 
            background: url('../images/background.jpg')  no-repeat center center fixed; 
            -webkit-background-size: cover;
            -moz-background-size: cover;
            -o-background-size: cover;
            background-size: cover;  

        }
    </style>
    <body>
        <div id="layoutSidenav">
            <div class="container-fluid">
            <div class="row">
                <div class="col-xl-4 mt-4"></div>
                <div class="col-xl-4 mt-4">
                    <div class="card mb-4">
                        <div class="card-body">
                            <div class="row">
                                <div class="col-xl-12 mt-4"><h2>Anda berhasil keluar dari sistem</h2><h5>Terima kasih telah menggunakan sistem kami</h5></div>
                            </div>
                            <div class="row">
                                <div class="col-xl-12 mt-4 modal-footer">
                                    <a href="<%= approot%>/" class="btn btn-large btn-primary">
                                        <i class="icon-chevron-left"></i>
                                        &nbsp;
                                        Kembali ke halaman Login						
                                    </a>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="col-xl-4 mt-4"></div>
            </div>
            </div>
        </div>
        <script src="../styles/wpupload/js/bootstrap.js"></script>
        <script src="../styles/wpupload/js/signin.js"></script>
    </body>
</html>
