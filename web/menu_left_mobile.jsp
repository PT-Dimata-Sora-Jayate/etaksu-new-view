<%-- 
    Document   : menu_left_mobile
    Created on : Aug 8, 2014, 2:06:00 PM
    Author     : dimata005
--%>

<%@page import="com.dimata.saras.entity.admin.AppObjInfo"%>
<%@page import="com.dimata.qdep.form.FRMQueryString"%>
<aside class="left-side sidebar-offcanvas">
    <!-- sidebar: style can be found in sidebar.less -->
    <%
      int menu = FRMQueryString.requestInt(request, "menu");
      int tree = FRMQueryString.requestInt(request, "tree");
    %>
    <section class="sidebar">
        <div class="user-panel">
            <div class="pull-left image">
                <img src="<%=approot%>/styles/bootstrap3.1/img/avatar3.png" class="img-circle" alt="User Image" />
            </div>
            <div class="pull-left info">
                <p>Hello, <%=userName%></p>
            </div>
        </div>
        <ul class="sidebar-menu">
            <% if(userSession.checkPrivG1G2(AppObjInfo.G1_PROSES_INTEGRASI, AppObjInfo.G2_PHR)){ %>
                <li <%=tree==1?"class=\"treeview active\"":"class=\"treeview\""%> >
                    <a href="#">
                        <i class="fa fa-edit"></i> <span>PHR</span>
                        <i class="fa fa-angle-left pull-right"></i>
                    </a>
                    <ul class="treeview-menu">
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_FILE_PHR)){ %>
                            <li <%=menu==11?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/phr.jsp?menu=11&tree=1">
                                    <i class="fa fa-th"></i> <span>Upload File PHR</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_OTOMATIS_PHR)){ %>
                            <li <%=menu==12?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/automatic_phr.jsp?menu=12&tree=1">
                                    <i class="fa fa-th"></i> <span>Otomatis Upload PHR</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_MANUAL_PHR)){ %>
                            <li <%=menu==13?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/manual_phr.jsp?menu=13&tree=1">
                                    <i class="fa fa-th"></i> <span>Upload Manual PHR</span>
                                </a>
                            </li>
                        <%}%>
                        
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_DELETE_ALL_INSTANSI_PHR, AppObjInfo.COMMAND_VIEW)){ %>
                            <li <%=menu==14?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/delete_instansi_phr.jsp?menu=14&tree=1">
                                    <i class="fa fa-th"></i> <span>Delete Semua Tagihan PHR </span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_DOWNLOAD_PAYMENT_PHR)){ %>
                            <li <%=menu==15?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/payment/payment_phr.jsp?menu=15&tree=1">
                                    <i class="fa fa-th"></i> <span>Manual Payment PHR </span>
                                </a>
                            </li>
                        <%}%>
                    </ul>
                </li>
            <%}%>
            <!-- start ABT create by Dedy 20191116 -->
            <% if(userSession.checkPrivG1G2(AppObjInfo.G1_PROSES_INTEGRASI, AppObjInfo.G2_PHR)){ %>
                <li <%=tree==2?"class=\"treeview active\"":"class=\"treeview\""%> >
                    <a href="#">
                        <i class="fa fa-edit"></i> <span>ABT</span>
                        <i class="fa fa-angle-left pull-right"></i>
                    </a>
                    <ul class="treeview-menu">
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_FILE_PHR)){ %>
                            <li <%=menu==21?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/abt.jsp?menu=21&tree=2">
                                    <i class="fa fa-th"></i> <span>Upload File ABT</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_OTOMATIS_PHR)){ %>
                            <li <%=menu==22?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/automatic_abt.jsp?menu=22&tree=2">
                                    <i class="fa fa-th"></i> <span>Otomatis Upload ABT</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_MANUAL_PHR)){ %>
                            <li <%=menu==23?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/manual_abt.jsp?menu=23&tree=2">
                                    <i class="fa fa-th"></i> <span>Upload Manual ABT</span>
                                </a>
                            </li>
                        <%}%>
                        
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_DELETE_ALL_INSTANSI_PHR, AppObjInfo.COMMAND_VIEW)){ %>
                            <li <%=menu==24?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/delete_instansi_abt.jsp?menu=24&tree=2">
                                    <i class="fa fa-th"></i> <span>Delete Semua Tagihan ABT </span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_DOWNLOAD_PAYMENT_PHR)){ %>
                            <li <%=menu==25?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/payment/payment_abt.jsp?menu=25&tree=2">
                                    <i class="fa fa-th"></i> <span>Manual Payment ABT </span>
                                </a>
                            </li>
                        <%}%>
                    </ul>
                </li>
            <%}%>
            <!-- end ABT create by Dedy 20191116 -->
            <!-- start parkir create by Dedy 20191116 -->
            <% if(userSession.checkPrivG1G2(AppObjInfo.G1_PROSES_INTEGRASI, AppObjInfo.G2_PHR)){ %>
                <li <%=tree==3?"class=\"treeview active\"":"class=\"treeview\""%> >
                    <a href="#">
                        <i class="fa fa-edit"></i> <span>Parkir</span>
                        <i class="fa fa-angle-left pull-right"></i>
                    </a>
                    <ul class="treeview-menu">
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_FILE_PHR)){ %>
                            <li <%=menu==31?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/parkir.jsp?menu=31&tree=3">
                                    <i class="fa fa-th"></i> <span>Upload File Parkir</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_OTOMATIS_PHR)){ %>
                            <li <%=menu==32?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/automatic_parkir.jsp?menu=32&tree=3">
                                    <i class="fa fa-th"></i> <span>Otomatis Upload Parkir</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_MANUAL_PHR)){ %>
                            <li <%=menu==33?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/manual_parkir.jsp?menu=33&tree=3">
                                    <i class="fa fa-th"></i> <span>Upload Manual Parkir</span>
                                </a>
                            </li>
                        <%}%>
                        
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_DELETE_ALL_INSTANSI_PHR, AppObjInfo.COMMAND_VIEW)){ %>
                            <li <%=menu==34?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/delete_instansi_parkir.jsp?menu=34&tree=3">
                                    <i class="fa fa-th"></i> <span>Delete Semua Tagihan Parkir </span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_DOWNLOAD_PAYMENT_PHR)){ %>
                            <li <%=menu==35?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/payment/payment_parkir.jsp?menu=35&tree=3">
                                    <i class="fa fa-th"></i> <span>Manual Payment Parkir </span>
                                </a>
                            </li>
                        <%}%>
                    </ul>
                </li>
            <%}%>
            <!-- end parkir create by Dedy 20191116 -->
            <!-- start Reklame create by Dedy 20191116 -->
            <% if(userSession.checkPrivG1G2(AppObjInfo.G1_PROSES_INTEGRASI, AppObjInfo.G2_PHR)){ %>
                <li <%=tree==4?"class=\"treeview active\"":"class=\"treeview\""%> >
                    <a href="#">
                        <i class="fa fa-edit"></i> <span>Reklame</span>
                        <i class="fa fa-angle-left pull-right"></i>
                    </a>
                    <ul class="treeview-menu">
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_FILE_PHR)){ %>
                            <li <%=menu==41?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/reklame.jsp?menu=41&tree=4">
                                    <i class="fa fa-th"></i> <span>Upload File Reklame</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_OTOMATIS_PHR)){ %>
                            <li <%=menu==42?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/automatic_reklame.jsp?menu=42&tree=4">
                                    <i class="fa fa-th"></i> <span>Otomatis Upload Reklame</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_MANUAL_PHR)){ %>
                            <li <%=menu==43?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/manual_reklame.jsp?menu=43&tree=4">
                                    <i class="fa fa-th"></i> <span>Upload Manual Reklame</span>
                                </a>
                            </li>
                        <%}%>
                        
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_DELETE_ALL_INSTANSI_PHR, AppObjInfo.COMMAND_VIEW)){ %>
                            <li <%=menu==44?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/delete_instansi_reklame.jsp?menu=44&tree=4">
                                    <i class="fa fa-th"></i> <span>Delete Semua Tagihan Reklame </span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_DOWNLOAD_PAYMENT_PHR)){ %>
                            <li <%=menu==45?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/payment/payment_reklame.jsp?menu=45&tree=4">
                                    <i class="fa fa-th"></i> <span>Manual Payment Reklame </span>
                                </a>
                            </li>
                        <%}%>
                    </ul>
                </li>
            <%}%>
            <!-- end Reklame create by Dedy 20191116 -->
            <!-- start Penerangan Jalan create by Dedy 20191116 -->
            <% if(userSession.checkPrivG1G2(AppObjInfo.G1_PROSES_INTEGRASI, AppObjInfo.G2_PHR)){ %>
                <li <%=tree==5?"class=\"treeview active\"":"class=\"treeview\""%> >
                    <a href="#">
                        <i class="fa fa-edit"></i> <span>Penerangan Jalan</span>
                        <i class="fa fa-angle-left pull-right"></i>
                    </a>
                    <ul class="treeview-menu">
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_FILE_PHR)){ %>
                            <li <%=menu==51?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/jalan.jsp?menu=51&tree=5">
                                    <i class="fa fa-th"></i> <span>Upload File Penerangan Jalan</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_OTOMATIS_PHR)){ %>
                            <li <%=menu==52?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/automatic_jalan.jsp?menu=52&tree=5">
                                    <i class="fa fa-th"></i> <span>Otomatis Upload Penerangan Jalan</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_UPLOAD_MANUAL_PHR)){ %>
                            <li <%=menu==53?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/manual_jalan.jsp?menu=53&tree=5">
                                    <i class="fa fa-th"></i> <span>Upload Manual Penerangan Jalan</span>
                                </a>
                            </li>
                        <%}%>
                        
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_DELETE_ALL_INSTANSI_PHR, AppObjInfo.COMMAND_VIEW)){ %>
                            <li <%=menu==54?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/delete_instansi_jalan.jsp?menu=54&tree=5">
                                    <i class="fa fa-th"></i> <span>Delete Semua Tagihan Penerangan Jalan </span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_DOWNLOAD_PAYMENT_PHR)){ %>
                            <li <%=menu==55?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/payment/payment_jalan.jsp?menu=55&tree=5">
                                    <i class="fa fa-th"></i> <span>Manual Payment Penerangan Jalan </span>
                                </a>
                            </li>
                        <%}%>
                    </ul>
                </li>
            <%}%>
            <!-- end Penerangan Jalan create by Dedy 20191116 -->
            <!-- PBB -->
            <% /*if (true){*/
                if(userSession.checkPrivG1G2(AppObjInfo.G1_PROSES_INTEGRASI, AppObjInfo.G2_PBB)){ %>
                <li <%=tree==6?"class=\"treeview active\"":"class=\"treeview\""%> >
                    <a href="#">
                        <i class="fa fa-edit"></i> <span>PBB</span>
                        <i class="fa fa-angle-left pull-right"></i>
                    </a>
                    <ul class="treeview-menu">
                        <% /*if (true){*/
                            if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PBB,AppObjInfo.OBJ_UPLOAD_FILE_PBB)){ %>
                            <li <%=menu==61?"class=\"active\"":""%>>
                                 <a href="<%=approot%>/dtaxintegration/data/pbb.jsp?menu=61&tree=6">
                                    <i class="fa fa-th"></i> <span>Upload File PBB</span>
                                </a>
                            </li>
                        <%}%>
                        <% /*if (true){*/
                            if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PBB,AppObjInfo.OBJ_UPLOAD_MANUAL_PBB)){ %>
                            <li <%=menu==62?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/manual_pbb.jsp?menu=62&tree=6">
                                    <i class="fa fa-th"></i> <span>Upload Manual PBB</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PBB,AppObjInfo.OBJ_DELETE_ALL_INSTANSI_PBB, AppObjInfo.COMMAND_VIEW)){ %>
                            <li <%=menu==63?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/delete_instansi_pbb.jsp?menu=63&tree=6">
                                    <i class="fa fa-th"></i> <span>Delete Semua Tagihan PBB</span>
                                </a>
                            </li>
                        <%}%>
                        <%  /*if (true){*/
                            if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PBB,AppObjInfo.OBJ_DOWNLOAD_PAYMENT_PBB)){ %>
                            <li <%=menu==64?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/payment/payment_pbb.jsp?menu=64&tree=6">
                                    <i class="fa fa-th"></i> <span>Manual Payment PBB</span>
                                </a>
                            </li>
                        <%}%>
                    </ul>
                </li>
            <%}%>
            <!--BPHTB-->
            <% if(userSession.checkPrivG1G2(AppObjInfo.G1_PROSES_INTEGRASI, AppObjInfo.G2_BPHTB)){ %>
                <li <%=tree==7?"class=\"treeview active\"":"class=\"treeview\""%> >
                    <a href="#">
                        <i class="fa fa-edit"></i> <span>BPHTB</span>
                        <i class="fa fa-angle-left pull-right"></i>
                    </a>
                    <ul class="treeview-menu">
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_BPHTB,AppObjInfo.OBJ_UPLOAD_OTOMATIS_BPHTB)){ %>
                            <li <%=menu==71?"class=\"active\"":""%>>
                                 <a href="<%=approot%>/dtaxintegration/data/bphtb.jsp?menu=71&tree=7">
                                    <i class="fa fa-th"></i> <span>Upload File PBB</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_BPHTB,AppObjInfo.OBJ_UPLOAD_MANUAL_BPHTB)){ %>
                            <li <%=menu==72?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/manual_bphtb.jsp?menu=72&tree=7">
                                    <i class="fa fa-th"></i> <span>Upload Manual BPHTB</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_BPHTB,AppObjInfo.OBJ_DELETE_ALL_INSTANSI_BPHTB, AppObjInfo.COMMAND_VIEW)){ %>
                            <li <%=menu==73?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/delete_instansi_bphtb.jsp?menu=73&tree=7">
                                    <i class="fa fa-th"></i> <span>Delete Semua Tagihan BPHTB</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_BPHTB,AppObjInfo.OBJ_DOWNLOAD_PAYMENT_BPHTB)){ %>
                            <li <%=menu==74?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/payment/payment_bphtb.jsp?menu=74&tree=7">
                                    <i class="fa fa-th"></i> <span>Manual Payment BPHTB</span>
                                </a>
                            </li>
                        <%}%>
                    </ul>
                </li>
            <%}%>
            <!-- Retribusi -->
           <% if(userSession.checkPrivG1G2(AppObjInfo.G1_PROSES_INTEGRASI, AppObjInfo.G2_RETRIBUSI)){ %>
                <li <%=tree==8?"class=\"treeview active\"":"class=\"treeview\""%> >
                    <a href="#">
                        <i class="fa fa-edit"></i> <span>Retribusi</span>
                        <i class="fa fa-angle-left pull-right"></i>
                    </a>
                    <ul class="treeview-menu">
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_RETRIBUSI,AppObjInfo.OBJ_UPLOAD_OTOMATIS_RETRIBUSI)){ %>
                            <li <%=menu==81?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/automatic_retribusi.jsp?menu=81&tree=8">
                                    <i class="fa fa-th"></i> <span>Otomatis Retribusi</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_RETRIBUSI,AppObjInfo.OBJ_UPLOAD_MANUAL_RETRIBUSI)){ %>
                            <li <%=menu==82?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/manual_retribusi.jsp?menu=82&tree=8">
                                    <i class="fa fa-th"></i> <span>Upload Manual Retribusi</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_RETRIBUSI,AppObjInfo.OBJ_DELETE_ALL_INSTANSI_RETRIBUSI, AppObjInfo.COMMAND_VIEW)){ %>
                            <li <%=menu==83?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/data/delete_instansi_retribusi.jsp?menu=83&tree=8">
                                    <i class="fa fa-th"></i> <span>Delete Semua Tagihan Retribusi</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_RETRIBUSI,AppObjInfo.OBJ_DOWNLOAD_PAYMENT_RETRIBUSI)){ %>
                            <li <%=menu==84?"class=\"active\"":""%>>
                                 <a href="<%=approot%>/dtaxintegration/payment/payment_retribusi.jsp?menu=84&tree=8">
                                    <i class="fa fa-th"></i> <span>Manual Payment Retribusi</span>
                                </a>
                            </li>
                        <%}%>
                    </ul>
                </li>
            <%}%>
            
            <% if(userSession.checkPrivG1(AppObjInfo.G1_REPORT)){ %>
                <li <%=tree==21?"class=\"treeview active\"":"class=\"treeview\""%> >
                    <a href="#">
                        <i class="fa fa-edit"></i> <span>Report</span>
                        <i class="fa fa-angle-left pull-right"></i>
                    </a>
                    <ul class="treeview-menu">
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_PHR, AppObjInfo.OBJ_REPORT_DETAIL_PHR)){ %>
                            <li <%=menu==211?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_phr.jsp?menu=211&tree=21">
                                    <i class="fa fa-th"></i> <span>Report PHR </span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_PHR, AppObjInfo.OBJ_REPORT_GLOBAL_PHR)){ %>
                            <li <%=menu==212?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_phr_harian.jsp?menu=212&tree=21">
                                    <i class="fa fa-th"></i> <span>Report PHR Harian</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_PHR, AppObjInfo.OBJ_REPORT_GLOBAL_PHR)){ %>
                            <li <%=menu==213?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_global_phr.jsp?menu=213&tree=21">
                                    <i class="fa fa-th"></i> <span>Report PHR Global</span>
                                </a>
                            </li>
                        <%}%>
                       <!--REPORT ABT-->
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_ABT, AppObjInfo.OBJ_REPORT_DETAIL_ABT)){ %>
                            <li <%=menu==223?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_abt.jsp?menu=223&tree=21">
                                    <i class="fa fa-th"></i> <span>Report ABT </span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_ABT, AppObjInfo.OBJ_REPORT_GLOBAL_ABT)){ %>
                            <li <%=menu==224?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_abt_harian.jsp?menu=224&tree=21">
                                    <i class="fa fa-th"></i> <span>Report ABT Harian</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_ABT, AppObjInfo.OBJ_REPORT_GLOBAL_ABT)){ %>
                            <li <%=menu==225?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_global_abt.jsp?menu=225&tree=21">
                                    <i class="fa fa-th"></i> <span>Report ABT Global</span>
                                </a>
                            </li>
                        <%}%>
                        <!--END REPORT ABT-->
                        <!--REPORT reklame-->
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_REKLAME, AppObjInfo.OBJ_REPORT_DETAIL_REKLAME)){ %>
                            <li <%=menu==226?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_reklame.jsp?menu=226&tree=21">
                                    <i class="fa fa-th"></i> <span>Report Reklame </span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_REKLAME, AppObjInfo.OBJ_REPORT_GLOBAL_REKLAME)){ %>
                            <li <%=menu==227?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_reklame_harian.jsp?menu=227&tree=21">
                                    <i class="fa fa-th"></i> <span>Report Reklame Harian</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_REKLAME, AppObjInfo.OBJ_REPORT_GLOBAL_REKLAME)){ %>
                            <li <%=menu==228?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_global_reklame.jsp?menu=228&tree=21">
                                    <i class="fa fa-th"></i> <span>Report Reklame Global</span>
                                </a>
                            </li>
                        <%}%>
                        <!--END REPORT reklame-->
                        <!--REPORT parkir-->
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_PARKIR, AppObjInfo.OBJ_REPORT_DETAIL_PARKIR)){ %>
                            <li <%=menu==229?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_parkir.jsp?menu=229&tree=21">
                                    <i class="fa fa-th"></i> <span>Report Parkir </span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_PARKIR, AppObjInfo.OBJ_REPORT_GLOBAL_PARKIR)){ %>
                            <li <%=menu==230?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_parkir_harian.jsp?menu=230&tree=21">
                                    <i class="fa fa-th"></i> <span>Report Parkir Harian</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_PARKIR, AppObjInfo.OBJ_REPORT_GLOBAL_PARKIR)){ %>
                            <li <%=menu==231?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_global_parkir.jsp?menu=231&tree=21">
                                    <i class="fa fa-th"></i> <span>Report Parkir Global</span>
                                </a>
                            </li>
                        <%}%>
                        <!--END REPORT parkir-->
                        
                        <!--REPORT parkir-->
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_JALAN, AppObjInfo.OBJ_REPORT_DETAIL_JALAN)){ %>
                            <li <%=menu==232?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_jalan.jsp?menu=232&tree=21">
                                    <i class="fa fa-th"></i> <span>Report Penerangan Jalan </span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_JALAN, AppObjInfo.OBJ_REPORT_GLOBAL_JALAN)){ %>
                            <li <%=menu==233?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_jalan_harian.jsp?menu=233&tree=21">
                                    <i class="fa fa-th"></i> <span>Report Penerangan Jalan Harian</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_JALAN, AppObjInfo.OBJ_REPORT_GLOBAL_JALAN)){ %>
                            <li <%=menu==234?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_global_jalan.jsp?menu=234&tree=21">
                                    <i class="fa fa-th"></i> <span>Report Penerangan Jalan Global</span>
                                </a>
                            </li>
                        <%}%>
                        <!--END REPORT parkir-->
                        
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_PBB, AppObjInfo.OBJ_REPORT_DETAIL_PBB)){ %>
                            <li <%=menu==214?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_pbb.jsp?menu=214&tree=21">
                                    <i class="fa fa-th"></i> <span>Report PBB</span>
                                </a>
                            </li>
                            <li <%=menu==215?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_pbb_harian.jsp?menu=215&tree=21">
                                    <i class="fa fa-th"></i> <span>Report PBB Per Hari</span>
                                </a>
                            </li>
                            <li <%=menu==216?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_pbb_bulanan.jsp?menu=216&tree=21">
                                    <i class="fa fa-th"></i> <span>Report PBB Per Bulan</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_PBB, AppObjInfo.OBJ_REPORT_GLOBAL_PBB)){ %>
                            <li <%=menu==217?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_global_pbb.jsp?menu=217&tree=21">
                                    <i class="fa fa-th"></i> <span>Report PBB Global</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_BPHTB, AppObjInfo.OBJ_REPORT_DETAIL_BPHTB)){ %>
                            <li <%=menu==218?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_bphtb.jsp?menu=218&tree=21">
                                    <i class="fa fa-th"></i> <span>Report BPHTB</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_BPHTB, AppObjInfo.OBJ_REPORT_GLOBAL_BPHTB)){ %>
                            <li <%=menu==219?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_bphtb_harian.jsp?menu=219&tree=21">
                                    <i class="fa fa-th"></i> <span>Report BPHTB Harian</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_BPHTB, AppObjInfo.OBJ_REPORT_GLOBAL_BPHTB)){ %>
                            <li <%=menu==220?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_global_bphtb.jsp?menu=220&tree=21">
                                    <i class="fa fa-th"></i> <span>Report BPHTB Global</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_RETRIBUSI, AppObjInfo.OBJ_REPORT_DETAIL_RETRIBUSI)){ %>
                            <li <%=menu==221?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_retribusi.jsp?menu=221&tree=21">
                                    <i class="fa fa-th"></i> <span>Report Retribusi</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_REPORT,AppObjInfo.G2_REPORT_RETRIBUSI, AppObjInfo.OBJ_REPORT_GLOBAL_RETRIBUSI)){ %>
                            <li <%=menu==222?"class=\"active\"":""%> >
                                <a href="<%=approot%>/dtaxintegration/report/report_global_retribusi.jsp?menu=222&tree=21">
                                    <i class="fa fa-th"></i> <span>Report Global Retribusi</span>
                                </a>
                            </li>
                        <%}%>
                        <%if(userSession.checkPrivG1G2(AppObjInfo.G1_REPORT,AppObjInfo.G2_CETAK)){ %>
                              <li <%=menu==223?"class=\"active\"":""%>>
                                  <a href="<%=approot%>/dtaxintegration/report/print_payment_bank.jsp?menu=223&tree=21">
                                      <i class="fa fa-th"></i> <span>Cetak Pembayaran</span>
                                  </a>
                              </li>
                          <%}%>
                    </ul>
                </li>
            <%}%>
            
            
            
            <li <%=tree==41?"class=\"treeview active\"":"class=\"treeview\""%> >
                    <a href="#">
                        <i class="fa fa-edit"></i> <span>Otomatis Proses</span>
                        <i class="fa fa-angle-left pull-right"></i>
                    </a>
                    <ul class="treeview-menu">
                        <%if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PHR,AppObjInfo.OBJ_DOWNLOAD_ALL_PAYMENT)){ %>
                              <li <%=menu==411?"class=\"active\"":""%>>
                                  <a href="<%=approot%>/dtaxintegration/payment/automatic_payment.jsp?menu=411&tree=41">
                                      <i class="fa fa-th"></i> <span>Otomatis Payment PHR,ABt,Parkit,Reklame & Penerangan Jalan </span>
                                  </a>
                              </li>
                          <%}%>
                          <%if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PBB,AppObjInfo.OBJ_DOWNLOAD_PAYMENT_PBB)){ %>
                              <li <%=menu==412?"class=\"active\"":""%>>
                                  <a href="<%=approot%>/dtaxintegration/payment/automatic_payment_pbb.jsp?menu=412&tree=41">
                                      <i class="fa fa-th"></i> <span>Otomatis Payment PBB</span>
                                  </a>
                              </li>
                          <%}%>
                          <%if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PBB,AppObjInfo.OBJ_DOWNLOAD_PAYMENT_BPHTB)){ %>
                              <li <%=menu==413?"class=\"active\"":""%>>
                                  <a href="<%=approot%>/dtaxintegration/payment/automatic_payment_bphtb.jsp?menu=413&tree=41">
                                      <i class="fa fa-th"></i> <span>Otomatis Payment BPHTB</span>
                                  </a>
                              </li>
                          <%}%>
                           <%if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_PROSES_INTEGRASI,AppObjInfo.G2_PBB,AppObjInfo.OBJ_DOWNLOAD_PAYMENT_RETRIBUSI)){ %>
                              <li <%=menu==414?"class=\"active\"":""%>>
                                  <a href="<%=approot%>/dtaxintegration/payment/automatic_payment_retribusi.jsp?menu=414&tree=41">
                                      <i class="fa fa-th"></i> <span>Otomatis Payment Retribusi</span>
                                  </a>
                              </li>
                          <%}%>  
                    </ul>
            </li>
            
            <% if(true){%>
                <li <%=tree==61?"class=\"treeview active\"":"class=\"treeview\""%> >
                        <a href="#">
                            <i class="fa fa-edit"></i> <span>Sistem</span>
                            <i class="fa fa-angle-left pull-right"></i>
                        </a>
                        <ul class="treeview-menu">
                            <% if(true){ %>
                                <li <%=menu==611?"class=\"active\"":""%>>
                                    <a href="<%=approot%>/system/userlist.jsp?menu=612&tree=61">
                                        <i class="fa fa-th"></i> <span>User</span>
                                    </a>
                                </li>
                            <%}%>

                            <% if(true){ %>
                                <li <%=menu==613?"class=\"active\"":""%>>
                                    <a href="<%=approot%>/system/grouplist_new.jsp?menu=613&tree=61">
                                        <i class="fa fa-th"></i> <span>Group Privilage</span>
                                    </a>
                                </li>
                            <%}%>

                            <% if(true){ %>
                                <li <%=menu==614?"class=\"active\"":""%>>
                                    <a href="<%=approot%>/system/privilagelist_new.jsp?menu=614&tree=61">
                                        <i class="fa fa-th"></i> <span>Privilage</span>
                                    </a>
                                </li>
                            <%}%>
                        </ul>
                </li>
            <%}%>
            <%if(true){%>
                <li <%=tree==71?"class=\"treeview active\"":"class=\"treeview\""%> >
                    <a href="#">
                        <i class="fa fa-edit"></i> <span>Online</span>
                        <i class="fa fa-angle-left pull-right"></i>
                    </a>
                    <ul class="treeview-menu">
                     <% if(true){ %>
                            <li <%=menu==711?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/report/report_wp.jsp?menu=711&tree=71">
                                    <i class="fa fa-th"></i> <span>Report Online WP</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_ADMIN,AppObjInfo.G2_ADMIN_USER,AppObjInfo.OBJ_ADMIN_USER_PRIVILEGE)){ %>
                            <li <%=menu==712?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/masterdata/user-online.jsp?menu=712&tree=71">
                                    <i class="fa fa-th"></i> <span>User Online</span>
                                </a>
                            </li>
                        <%}%>
                        <% if(userSession.checkPrivG1G2Obj(AppObjInfo.G1_ADMIN,AppObjInfo.G2_ADMIN_USER,AppObjInfo.OBJ_ADMIN_USER_PRIVILEGE)){ %>
                            <li <%=menu==713?"class=\"active\"":""%>>
                                <a href="<%=approot%>/dtaxintegration/masterdata/setting-email.jsp?menu=713&tree=71">
                                    <i class="fa fa-th"></i> <span>Setting Email</span>
                                </a>
                            </li>
                        <%}%>
                    </ul>
                </li> 
            <%}%>
            <li>
                <a href="<%=approot%>/logout.jsp">
                   <span>Logout</span>
                </a>
            </li>
        </ul>
    </section>
    <!-- /.sidebar -->
</aside>
