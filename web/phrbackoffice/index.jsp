<%-- 
    Document   : index.jsp
    Created on : Dec 22, 2020, 5:20:29 PM
    Author     : Asus
--%>
<%@ include file = "../main/javainit.jsp" %>
<%@ include file = "../main/checkuser.jsp" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="<%=approot%>/imgcompany/tabanan.png" rel="shortcut icon" />
        <title>JSP Page</title>
    </head>
    <body>
        <center>
            <img width="20%" style="margin-top: 15%" src="../images/loading01.gif"/>
            <script type="text/javascript">
                location.href = "wp-login.jsp";
            </script>
        </center>
    </body>
</html>
