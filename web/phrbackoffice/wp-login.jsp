<%@page import="com.dimata.webclient.AppSetting"%>
<%@page import="com.dimata.wpupload.session.SessUserWPSession"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page language="java"%>
<%@page import="com.dimata.wpupload.form.wpuser.FrmAppUserWP"%>
<%@include file="../main/javainit.jsp" %>
<%!    final static int MAX_SESSION_IDLE = 100000;

%>

<!DOCTYPE html>
<html lang="en">
    <head>
        <meta charset="utf-8">
        <title>Wajib Pajak - Login</title>
        <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">
        <meta name="apple-mobile-web-app-capable" content="yes"> 
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <link href="../styles/wpupload/css/bootstrap.min.css" rel="stylesheet" type="text/css" />
        <link href="../styles/wpupload/css/bootstrap-responsive.min.css" rel="stylesheet" type="text/css" />
        <link href="../styles/wpupload/css/font-awesome.css" rel="stylesheet">
        <!--<link href="http://fonts.googleapis.com/css?family=Open+Sans:400italic,600italic,400,600" rel="stylesheet">-->
        <link href="../styles/wpupload/css/style.css" rel="stylesheet" type="text/css">
        <link href="../styles/wpupload/css/pages/signin.css" rel="stylesheet" type="text/css">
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
        <div class="account-container">
            <div class="content clearfix">
                <form name="app_user" id="app_user">
                    <input type="hidden" name="approot" value="<%= approot%>">
                    <input type="hidden" name="maxidle" value="<%= MAX_SESSION_IDLE%>">
                    <center><br><br>  
                        <h1>I-Taksu</h1>
                        <h2><%=AppSetting.NAMA_KABUPATEN%></h2>	
                    </center>	
                    <div class="login-fields">
                        <br>
                        <div class="field">
                            <label for="user_id">Username</label>
                            <input type="text" id="user_id" name="user_id" value="" placeholder="User ID Anda" class="login username-field" />
                            <div class="alert alert-danger" style="display: none;margin-top:4px;" id="error_user_id"></div>
                        </div> <!-- /field -->

                        <div class="field">
                            <label for="passwd">Password:</label>
                            <input type="password" id="passwd" name="passwd" value="" placeholder="Password Anda" class="login password-field"/>
                            <div class="alert alert-danger" style="display: none;margin-top:4px;" id="error_passwd"></div>
                        </div> <!-- /password -->

                        <!--				<div class="field">
                                                                <label for="no_tlpn">Captcha / Kode Keamanan</label>
                                                                
                                                                <div style="position:relative;">
                                                                    <button type="button" class="btn btn-success" style="position:absolute;top:0;right:0;z-index: 1;" id="reloadImage"><i class="icon icon-refresh"></i></button>
                                                                    <img src="<%= approot%>/Kaptcha.jpg" id="kaptchaImage" width="100%" style="border-radius:5px;margin-bottom:4px;"/> 
                                                                    
                                                                </div>
                                                                <input type="text" id="kaptcha" name="kaptcha" value="" placeholder="Captcha / Kode Keamanan" class="login password-field"/>
                                                                                                        
                                                                <div class="alert alert-danger" style="display: none;margin-top:4px;" id="error_kaptcha"></div>
                                                        </div>  /phone -->

                    </div> <!-- /login-fields -->

                    <div class="login-actions">

                        <!--
                        <span class="login-checkbox" style>
                                <input id="Field" name="Field" type="checkbox" class="field login-checkbox" value="First Choice" tabindex="4" />
                                <label class="choice" for="Field">Keep me signed in</label>
                        </span>
                        -->

                        <button class="button btn btn-success btn-large" id="btnLogin">Masuk</button>

                    </div> <!-- .actions -->
                </form>
            </div> <!-- /content -->

        </div> <!-- /account-container -->
        <center>
            <div style="margin-top: 10px;color: #fff;font-size: 15px;font-family: inherit">
                    <%--<span>Sign in using social networks</span>
                    <br/>
                    <button class="btn bg-light-blue btn-circle"><i class="fa fa-facebook"></i></button>
                    <button class="btn bg-aqua btn-circle"><i class="fa fa-twitter"></i></button>
                    <button class="btn bg-red btn-circle"><i class="fa fa-google-plus"></i></button>--%>
<!--                    <span><font style="font-size:  15px">Copyright &copy; 2019-<%=year.getYear()+1900%> Dimata&reg; IT Solution</font><br>-->
<!--                                  Jl. Imam Bonjol, Perum Cipta Selaras no. 12, Denpasar 80119 - BALI.<br>
                                  Telp. (0361) 499029, 7869752; Fax (0361) 499029<br>
                                  Website : <a href="http://www.dimata.com" class="footerLink">www.dimata.com</a><br>
                                  Email : <a href="mailto:marketing@dimata.com" class="footerLink">marketing@dimata.com</a></span>-->

            </div>
        </center>
        <div class="login-extra">
            <div id="result" style="display:none;text-align: center;"></div>
        </div>


        <!--
        <div class="login-extra">
                <a href="#">Reset Password</a>
        </div>
        --> <!-- /login-extra -->


        <script src="../styles/wpupload/js/jquery-1.7.2.min.js"></script>
        <script src="https://unpkg.com/sweetalert/dist/sweetalert.min.js"></script>
        <script type="text/javascript">
            $(document).ready(function () {
                $('#reloadImage').click(function () {

                    $(this).attr({"disabled": true});
                    $("#kaptchaImage").hide()
                            .attr('src', '<%= request.getContextPath()%>/Kaptcha.jpg?' + Math.floor(Math.random() * 100))
                            .fadeIn();
                    $(this).removeAttr("disabled");
                });
                $("form#app_user").submit(function () {
                    var errorLogin = false;
                    var username = $("#user_id").val();
                    var password = $("#passwd").val();
                    var kaptcha = $("#kaptcha").val();

                    if (username.length == 0) {
                        errorLogin = true;
                        $("#error_user_id").html("<b><i class='icon icon-warning-sign'></i> Kesalahan : </b>Masukkan User ID Anda").fadeIn("medium");
                    } else {
                        $("#error_user_id").fadeOut();
                    }

                    if (password.length == 0) {
                        errorLogin = true;
                        $("#error_passwd").html("<b><i class='icon icon-warning-sign'></i> Kesalahan : </b>Masukkan Password Anda").fadeIn("medium");
                    } else {
                        $("#error_passwd").fadeOut();
                    }

                    //	    if (kaptcha.length == 0){
                    //		errorLogin = true;
                    //		$("#error_kaptcha").html("<b><i class='icon icon-warning-sign'></i> Kesalahan : </b>Masukkan Captcha / Kode Keamanan").fadeIn("medium");
                    //	    }else{
                    //		$("#error_kaptcha").fadeOut();
                    //	    }

                    if (errorLogin == false) {

                        $("#result").hide();
                        $("#btnLogin").html("Mohon Tunggu...").attr({"disabled": true});
                        $.ajax({
                            type: "POST",
                            url: "<%= request.getContextPath()%>/BOLoginHandler",
                            data: $(this).serialize(),
                            cache: false,
                            success: function (data) {
                                $("#btnLogin").removeAttr("disabled").html("Masuk");
                                if (data == <%= SessUserSession.DO_LOGIN_OK%>) {
                                    $("#result").html("<b><i class='icon icon-ok-sign'></i> Sukses : </b>Login Berhasil<br>Memuat Halaman Utama").removeClass("alert alert-error").addClass("alert alert-success").fadeIn("medium");
                                    window.location = "<%= request.getContextPath()%>/phrbackoffice/wp-home.jsp";
                                } else {
                                    $("#result").html("<b><i class='icon icon-warning-sign'></i> Kesalahan : </b>Login Gagal<br>User ID, Password Anda Salah").removeClass("alert alert-success").addClass("alert alert-error").fadeIn("medium");
                                }
                            },
                            error: function (data) {
                                $("#result").html("<b><i class='icon icon-warning-sign'></i> Kesalahan : </b>Login Gagal ");
                                $("#btnLogin").removeAttr("disabled").html("Masuk");
                            }
                        });
                    }
                    return false;
                });
            })
        </script>
        <script src="../styles/wpupload/js/bootstrap.js"></script>
        <script src="../styles/wpupload/js/signin.js"></script>
    </body>
</html>
