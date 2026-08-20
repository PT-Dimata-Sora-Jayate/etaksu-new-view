<%@page import="com.dimata.saras.entity.admin.AppObjInfo"%>
<%
    String errorPage = "error_page/404.jsp";
    String rootLoc = approot+"/phrbackoffice/";
    String subColor = "style='background-color:#30353b'";
    String subColor2 = "style='background-color:#3f454d'";
%>
<div class="sb-sidenav-menu">
    <div class="nav">
        <div class="sb-sidenav-menu-heading">Menu</div>
        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_HOME,AppObjInfo.OBJ_HOMES, AppObjInfo.COMMAND_VIEW)){ %>
        <a class="nav-link" href="<%=rootLoc%>wp-home.jsp">
            <div class="sb-nav-link-icon"><i class="fas fa-home"></i></div>
            Home
        </a>
        <%}%>
        
        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_DATA_WAJIB_PAJAK,AppObjInfo.OBJ_WAJIP_PAJAK, AppObjInfo.COMMAND_VIEW)){ %>
        <a class="nav-link collapsed" href="<%=rootLoc%>wp-master.jsp">
            <div class="sb-nav-link-icon"><i class="fas fa-user"></i></div>
            Data Wajib Pajak
        </a>
        <%}%>
        
        <% if(userSession.checkPrivG1G2(AppObjInfo.G1_I_TAKSU, AppObjInfo.G2_PAJAK)){ %>
        <a class="nav-link <%=pelaporan%>" href="#" data-toggle="collapse" data-target="#collapseLayouts" aria-expanded="false" aria-controls="collapseLayouts">
            <div class="sb-nav-link-icon"><i class="fas fa-file-alt"></i></div>
            Pelaporan
            <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
        </a>
        <div class="collapse <%=pelaporanChil%>" <%=subColor%> id="collapseLayouts" aria-labelledby="headingOne" data-parent="#sidenavAccordion">
            <nav class="sb-sidenav-menu-nested nav">
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PAJAK,AppObjInfo.OBJ_PELAPORANPAJAK, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-namabadan.jsp">Pelaporan Pajak</a>
                <%}%>
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PAJAK,AppObjInfo.OBJ_DATA_BANK, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-data-bank.jsp">Data Bank</a>
                <%}%>
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PAJAK,AppObjInfo.OBJ_DATA_BANK_REKLAME, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-data-bank-reklame.jsp">Data Bank Reklame</a>
                <%}%>
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PAJAK,AppObjInfo.OBJ_BUKTI_PELAPORAN, AppObjInfo.COMMAND_VIEW)){ %>
                <!--<a class="nav-link" href="wp-bukti-lapor.jsp">Bukti Pelaporan</a>-->
                <a class="nav-link" href="<%=errorPage%>">Bukti Pelaporan</a>
                <%}%>
            </nav>
        </div>
        <%}%>
            
        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PAY_MANUAL,AppObjInfo.OBJ_PAY_MANUAL, AppObjInfo.COMMAND_VIEW)){ %>    
        <a class="nav-link collapsed" href="<%=rootLoc%>wp-pembayaran-manual.jsp">
            <div class="sb-nav-link-icon"><i class="fas fa-money-bill-wave fa-sm"></i></div> 
            Pembayar Pajak Manual
        </a>
        <%}%>
            
        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_PENGENBALIAN_JBB,AppObjInfo.OBJ_PENGENBALIAN_JBB, AppObjInfo.COMMAND_VIEW)){ %>    
        <a class="nav-link collapsed" href="<%=rootLoc%>wp-pengembalian-jbb.jsp">
            <div class="sb-nav-link-icon"><i class="fas fa-undo-alt"></i></div> 
            Pengembalian JBB
        </a>
        <%}%>
            
        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_MASTER_DATA,AppObjInfo.OBJ_MASTER_DATA, AppObjInfo.COMMAND_VIEW)){ %>
        <a class="nav-link <%=master%>" href="<%=rootLoc%>master_data/masterdata.jsp">
            <div class="sb-nav-link-icon"><i class="fas fa-database"></i></div>
            Master Data
        </a>
        <%}%>
            
        <% if(userSession.checkPrivG1G2(AppObjInfo.G1_I_TAKSU, AppObjInfo.G2_SISTEM_DATA)){ %>
        <a class="nav-link <%=psysprop%>" href="#" data-toggle="collapse" data-target="#collSysprop" aria-expanded="false" aria-controls="collSysprop">
            <div class="sb-nav-link-icon"><i class="fas fa-tools"></i></div>
            System Property
            <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
        </a>
        <div class="collapse  <%=msysprop%>" <%=subColor%> id="collSysprop" aria-labelledby="headingOne" data-parent="#sidenavAccordion">
            <nav class="sb-sidenav-menu-nested nav" id="sidenavAccordionPagesSysprop">
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_SISTEM_DATA,AppObjInfo.OBJ_USERPENGGUNA, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%><%=errorPage%>">User</a>
                <%}%>
                
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_SISTEM_DATA,AppObjInfo.OBJ_SYSTEM_PROPERT, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>sysprop/systemprop.jsp">Sistem Property</a>
                <%}%>
                
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU,AppObjInfo.G2_SISTEM_DATA,AppObjInfo.OBJ_HISTORY_USER, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%><%=errorPage%>">Log User</a>
                <%}%>
                
                <a class="nav-link <%=autodenda%>" href="#" data-toggle="collapse" data-target="#collautodenda" aria-expanded="false" aria-controls="collautodenda">
                    Auto Denda
                    <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                </a>
                <div class="collapse <%=autodenda2%>" <%=subColor2%> id="collautodenda" aria-labelledby="headingOne" data-parent="#sidenavAccordionPagesSysprop">
                    <nav class="sb-sidenav-menu-nested nav">
                        <a class="nav-link" href="<%=rootLoc%>automatic/wp-rekjbb-laporan.jsp">Auto Denda</a>
                        <a class="nav-link" href="<%=rootLoc%>automatic/wp-auto-denda-rek.jsp">Auto Reklame</a>
                    </nav>
                </div>
                <a class="nav-link" href="<%=rootLoc%>automatic/wp-auto-cancle-pay.jsp">Auto Cancel Payment</a>
            </nav>
        </div>
        <%}%>
        
        <a class="nav-link <%=master%>" href="<%=rootLoc%>help.jsp">
            <div class="sb-nav-link-icon"><i class="fas fa-info"></i></div>
            Help
        </a>
            
        <div class="sb-sidenav-menu-heading">Instansi</div>
        <% if(userSession.checkPrivG1G2(AppObjInfo.G1_I_TAKSU_INSTANSI, AppObjInfo.G2_INSTANSI_PHR)){ %>
        <!--untuk phr-->
        <a class="nav-link <%=phr%>" href="#" data-toggle="collapse" data-target="#collphr" aria-expanded="false" aria-controls="collphr">
            <div class="sb-nav-link-icon"><i class="fas fa-hotel"></i></div>
            PHR
            <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
        </a>
        <div class="collapse <%=phrChild%>" <%=subColor%> id="collphr" aria-labelledby="headingTwo" data-parent="#sidenavAccordion">
            <nav class="sb-sidenav-menu-nested nav accordion" id="sidenavAccordionPages">
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_KETETAPAN, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-phr-ketetapan.jsp">List Ketetapan</a>
                <%}%>
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_BLM, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-phr-belum-bayar.jsp">List Belum Bayar</a>
                <%}%>
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_SDH, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-phr-sudah-bayar.jsp">List Sudah Bayar</a>
                <%}%>
                
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_PIUTANG_DET, AppObjInfo.COMMAND_VIEW) == true || userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_PIUTANG_SUM, AppObjInfo.COMMAND_VIEW) == true){ %>
                <a class="nav-link <%=phr1%>" href="#" data-toggle="collapse" data-target="#pagesPiutangPhr" aria-expanded="false" aria-controls="pagesPiutangPhr">
                    Laporan Piutang
                    <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                </a>
                <div class="collapse <%=phrChild1%>"  <%=subColor2%> id="pagesPiutangPhr" aria-labelledby="headingOne" data-parent="#sidenavAccordionPages">
                    <nav class="sb-sidenav-menu-nested nav">
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_PIUTANG_SUM, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-phr-piutang-sumary.jsp">Laporan Summary</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_PIUTANG_DET, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-phr-piutang-detail.jsp">Laporan Detail</a>
                        <%}%>
                    </nav>
                </div>
                <%}%>    
                
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_DENDA_DET, AppObjInfo.COMMAND_VIEW) == true || userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_DENDA_SUM, AppObjInfo.COMMAND_VIEW) == true){ %>
                <a class="nav-link <%=phr2%>" href="#" data-toggle="collapse" data-target="#pageDendaPhr" aria-expanded="false" aria-controls="pageDendaPhr">
                    Laporan Denda
                    <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                </a>
                <div class="collapse <%=phrChild2%>" <%=subColor2%> id="pageDendaPhr" aria-labelledby="headingOne" data-parent="#sidenavAccordionPages">
                    <nav class="sb-sidenav-menu-nested nav">
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_DENDA_SUM, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-phr-denda-sumary.jsp">Laporan Summary</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PHR,AppObjInfo.OBJ_IN_PHR_DENDA_DET, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-phr-denda-detail.jsp">Laporan Detail</a>
                        <%}%>
                    </nav>
                </div>
                <%}%>
            </nav>
        </div>
        <%}%>
                    
        <!--untuk abt-->
        <% if(userSession.checkPrivG1G2(AppObjInfo.G1_I_TAKSU_INSTANSI, AppObjInfo.G2_INSTANSI_ABT)){ %>
        <a class="nav-link <%=abt%>" href="#" data-toggle="collapse" data-target="#collabt" aria-expanded="false" aria-controls="collabt">
            <div class="sb-nav-link-icon"><i class="fas fa-water"></i></div>
            ABT
            <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
        </a>
        <div class="collapse <%=abtChild%>" <%=subColor%> id="collabt" aria-labelledby="headingTwo" data-parent="#sidenavAccordion">
            <nav class="sb-sidenav-menu-nested nav accordion" id="sidenavAccordionPagesAbt">
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_KETETAPAN, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-abt-ketetapan.jsp">List Ketetapan</a>
                <%}%>
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_BLM, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-abt-belum-bayar.jsp">List Belum Bayar</a>
                <%}%>
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_SDH, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-abt-sudah-bayar.jsp">List Sudah Bayar</a>
                <%}%>
                
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_PIUTANG_SUM, AppObjInfo.COMMAND_VIEW) == true || userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_PIUTANG_SUM, AppObjInfo.COMMAND_VIEW) == true){ %>
                <a class="nav-link <%=abt1%>" href="#" data-toggle="collapse" data-target="#pagesPiutangAbt" aria-expanded="false" aria-controls="pagesPiutangAbt">
                    Laporan Piutang
                    <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                </a>
                <div class="collapse <%=abtChild1%>" <%=subColor2%> id="pagesPiutangAbt" aria-labelledby="headingOne" data-parent="#sidenavAccordionPagesAbt">
                    <nav class="sb-sidenav-menu-nested nav">
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_PIUTANG_SUM, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-abt-piutang-sumary.jsp">Laporan Summary</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_PIUTANG_DET, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-abt-piutang-detail.jsp">Laporan Detail</a>
                        <%}%>
                    </nav>
                </div>
                <%}%>
                
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_DENDA_DET, AppObjInfo.COMMAND_VIEW) == true || userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_DENDA_SUM, AppObjInfo.COMMAND_VIEW) == true){ %>
                <a class="nav-link <%=abt2%>" href="#" data-toggle="collapse" data-target="#pageDendaAbt" aria-expanded="false" aria-controls="pageDendaAbt">
                    Laporan Denda
                    <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                </a>
                <div class="collapse <%=abtChild2%>" <%=subColor2%> id="pageDendaAbt" aria-labelledby="headingOne" data-parent="#sidenavAccordionPagesAbt">
                    <nav class="sb-sidenav-menu-nested nav">
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_DENDA_SUM, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-abt-denda-sumary.jsp">Laporan Summary</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_ABT,AppObjInfo.OBJ_IN_ABT_DENDA_DET, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-abt-denda-detail.jsp">Laporan Detail</a>
                        <%}%>
                    </nav>
                </div>
                <%}%>
            </nav>
        </div>
        <%}%>
                    
        <!--untuk parkit-->
        <% if(userSession.checkPrivG1G2(AppObjInfo.G1_I_TAKSU_INSTANSI, AppObjInfo.G2_INSTANSI_PARKIR)){ %>
        <a class="nav-link <%=park%>" href="#" data-toggle="collapse" data-target="#collparkir" aria-expanded="false" aria-controls="collparkir">
            <div class="sb-nav-link-icon"><i class="fas fa-car"></i></div>
            PARKIR
            <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
        </a>
        <div class="collapse <%=parkChild%>" <%=subColor%> id="collparkir" aria-labelledby="headingTwo" data-parent="#sidenavAccordion">
            <nav class="sb-sidenav-menu-nested nav accordion" id="sidenavAccordionPagesParkir">
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PARKIR,AppObjInfo.OBJ_IN_PARKIR_KETETAPAN, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-parkir-ketetapan.jsp">List Ketetapan</a>
                <%}%>
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PARKIR,AppObjInfo.OBJ_IN_PARKIR_BLM, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-parkir-belum-bayar.jsp">List Belum Bayar</a>
                <%}%>
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PARKIR,AppObjInfo.OBJ_IN_PARKIR_SDH, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-parkir-sudah-bayar.jsp">List Sudah Bayar</a>
                <%}%>
                
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PARKIR,AppObjInfo.OBJ_IN_PARKIR_PIUTANG_SUM, AppObjInfo.COMMAND_VIEW) == true || userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PARKIR,AppObjInfo.OBJ_IN_ABT_PIUTANG_DET, AppObjInfo.COMMAND_VIEW) == true){ %>
                <a class="nav-link <%=park1%>" href="#" data-toggle="collapse" data-target="#pagesPiutangParkir" aria-expanded="false" aria-controls="pagesPiutangParkir">
                    Laporan Piutang
                    <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                </a>
                <div class="collapse <%=parkChild1%>" <%=subColor2%> id="pagesPiutangParkir" aria-labelledby="headingOne" data-parent="#sidenavAccordionPagesParkir">
                    <nav class="sb-sidenav-menu-nested nav">
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PARKIR,AppObjInfo.OBJ_IN_PARKIR_PIUTANG_SUM, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-parkir-piutang-sumary.jsp">Laporan Summary</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PARKIR,AppObjInfo.OBJ_IN_PARKIR_PIUTANG_DET, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-parkir-piutang-detail.jsp">Laporan Detail</a>
                        <%}%>
                    </nav>
                </div>
                <%}%>    
                
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PARKIR,AppObjInfo.OBJ_IN_PARKIR_DENDA_SUM, AppObjInfo.COMMAND_VIEW) == true || userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PARKIR,AppObjInfo.OBJ_IN_PARKIR_DENDA_DET, AppObjInfo.COMMAND_VIEW) == true){ %>
                <a class="nav-link <%=park2%>" href="#" data-toggle="collapse" data-target="#pageDendaParkir" aria-expanded="false" aria-controls="pageDendaParkir">
                    Laporan Denda
                    <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                </a>
                <div class="collapse <%=parkChild2%>" <%=subColor2%> id="pageDendaParkir" aria-labelledby="headingOne" data-parent="#sidenavAccordionPagesParkir">
                    <nav class="sb-sidenav-menu-nested nav">
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PARKIR,AppObjInfo.OBJ_IN_PARKIR_DENDA_SUM, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-parkir-denda-sumary.jsp">Laporan Summary</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_PARKIR,AppObjInfo.OBJ_IN_PARKIR_DENDA_DET, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-parkir-denda-detail.jsp">Laporan Detail</a>
                        <%}%>
                    </nav>
                </div>
                <%}%>
            </nav>
        </div>
        <%}%>
                    
        <!--penerang jalan-->
        <% if(userSession.checkPrivG1G2(AppObjInfo.G1_I_TAKSU_INSTANSI, AppObjInfo.G2_INSTANSI_P_JALAN)){ %>
        <a class="nav-link <%=jalan%>" href="#" data-toggle="collapse" data-target="#collPJalan" aria-expanded="false" aria-controls="collPJalan">
            <div class="sb-nav-link-icon"><i class="fas fa-traffic-light"></i></div>
            P.JALAN
            <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
        </a>
        <div class="collapse <%=jalanChild%>" <%=subColor%> id="collPJalan" aria-labelledby="headingTwo" data-parent="#sidenavAccordion">
            <nav class="sb-sidenav-menu-nested nav accordion" id="sidenavAccordionPagesJalan">
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_P_JALAN,AppObjInfo.OBJ_IN_PJALAN_KETETAPAN, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-jalan-ketetapan.jsp">List Ketetapan</a>
                <%}%>
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_P_JALAN,AppObjInfo.OBJ_IN_PJALAN_BLM, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-jalan-belum-bayar.jsp">List Belum Bayar</a>
                <%}%>
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_P_JALAN,AppObjInfo.OBJ_IN_PJALAN_SDH, AppObjInfo.COMMAND_VIEW)){ %>
                <a class="nav-link" href="<%=rootLoc%>wp-jalan-sudah-bayar.jsp">List Sudah Bayar</a>
                <%}%>
                
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_P_JALAN,AppObjInfo.OBJ_IN_PJALAN_PIUTANG_DET, AppObjInfo.COMMAND_VIEW) == true || userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_P_JALAN,AppObjInfo.OBJ_IN_PJALAN_PIUTANG_SUM, AppObjInfo.COMMAND_VIEW) == true){ %>
                <a class="nav-link <%=jalan1%>" href="#" data-toggle="collapse" data-target="#pagesPiutangPJalan" aria-expanded="false" aria-controls="pagesPiutangPJalan">
                    Laporan Piutang
                    <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                </a>
                <div class="collapse <%=jalanChild1%>" <%=subColor2%> id="pagesPiutangPJalan" aria-labelledby="headingOne" data-parent="#sidenavAccordionPagesJalan">
                    <nav class="sb-sidenav-menu-nested nav">
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_P_JALAN,AppObjInfo.OBJ_IN_PJALAN_PIUTANG_SUM, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-jalan-piutang-sumary.jsp">Laporan Summary</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_P_JALAN,AppObjInfo.OBJ_IN_PJALAN_PIUTANG_DET, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-jalan-piutang-detail.jsp">Laporan Detail</a>
                        <%}%>
                    </nav>
                </div>
                <%}%>
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_P_JALAN,AppObjInfo.OBJ_IN_PJALAN_DENDA_DET, AppObjInfo.COMMAND_VIEW) == true || userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_P_JALAN,AppObjInfo.OBJ_IN_PJALAN_DENDA_SUM, AppObjInfo.COMMAND_VIEW) == true){ %>
                <a class="nav-link <%=jalan2%>" href="#" data-toggle="collapse" data-target="#pageDendaPJalan" aria-expanded="false" aria-controls="pageDendaPJalan">
                    Laporan Denda
                    <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                </a>
                <div class="collapse <%=jalanChild2%>" <%=subColor2%> id="pageDendaPJalan" aria-labelledby="headingOne" data-parent="#sidenavAccordionPagesJalan">
                    <nav class="sb-sidenav-menu-nested nav">
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_P_JALAN,AppObjInfo.OBJ_IN_PJALAN_DENDA_SUM, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-jalan-denda-sumary.jsp">Laporan Summary</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_P_JALAN,AppObjInfo.OBJ_IN_PJALAN_DENDA_DET, AppObjInfo.COMMAND_VIEW)){ %>
                        <a class="nav-link" href="<%=rootLoc%>wp-jalan-denda-detail.jsp">Laporan Detail</a>
                        <%}%>
                    </nav>
                </div>
                <%}%>
            </nav>
        </div>
        <%}%>
                    
        <!--penerang REKLAME-->
        <% if(userSession.checkPrivG1G2(AppObjInfo.G1_I_TAKSU_INSTANSI, AppObjInfo.G2_INSTANSI_REKLAME)){ %>
        <a class="nav-link <%=rek%>" href="#" data-toggle="collapse" data-target="#collReklame" aria-expanded="false" aria-controls="collReklame">
            <div class="sb-nav-link-icon"><i class="fas fa-clipboard-list"></i></div>
            REKLAME
            <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
        </a>
        <div class="collapse <%=rekChild%>" <%=subColor%> id="collReklame" aria-labelledby="headingTwo" data-parent="#sidenavAccordion">
            <nav class="sb-sidenav-menu-nested nav accordion" id="sidenavAccordionPagesRek">
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_KETETAPAN, AppObjInfo.COMMAND_VIEW) == true || 
                        userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_BLM, AppObjInfo.COMMAND_VIEW) == true || 
                        userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_SDH, AppObjInfo.COMMAND_VIEW) == true || 
                        userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_JTH_TEMPO, AppObjInfo.COMMAND_VIEW) == true || 
                        userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_P_JALAN,AppObjInfo.OBJ_IN_REKLAME_PEN_DIMUKA, AppObjInfo.COMMAND_VIEW) == true){ %>
                <a class="nav-link <%=rek1%>" href="#" data-toggle="collapse" data-target="#pagesKetetapan" aria-expanded="false" aria-controls="pagesKetetapan">
                    Laporan Ketetapan
                    <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                </a>
                <div class="collapse <%=rekChild1%>" <%=subColor2%> id="pagesKetetapan" aria-labelledby="headingOne" data-parent="#sidenavAccordionPagesRek">
                    <nav class="sb-sidenav-menu-nested nav">
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_KETETAPAN, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-reklame-laporan.jsp">List Ketetapan</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_BLM, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-reklame-belum-bayar.jsp">List Belum Bayar</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_SDH, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-reklame-sudah-bayar.jsp">List Sudah Bayar</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_JTH_TEMPO, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-reklame-jatuh-tempo.jsp">List Jatuh Tempo</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_PEN_DIMUKA, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-reklame-pendimuka.jsp">List Pendapatan Dimuka</a>
                        <%}%>
                    </nav>
                </div>
                <%}%>
                
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_KETETAPAN, AppObjInfo.COMMAND_VIEW) == true ||
                        userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_BLM, AppObjInfo.COMMAND_VIEW) == true ||
                        userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_SDH, AppObjInfo.COMMAND_VIEW) == true ||
                        userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_BLM_PENGEM, AppObjInfo.COMMAND_VIEW) == true ||
                        userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_SDH_PENGEM, AppObjInfo.COMMAND_VIEW) == true ||
                        userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_TURUN, AppObjInfo.COMMAND_VIEW) == true
                        ){%>
                <a class="nav-link <%=rek2%>" href="#" data-toggle="collapse" data-target="#pagesJBB" aria-expanded="false" aria-controls="pagesJBB">
                    Laporan JBB
                    <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                </a>
                <div class="collapse <%=rekChild2%>" <%=subColor2%> id="pagesJBB" aria-labelledby="headingOne" data-parent="#sidenavAccordionPagesRek">
                    <nav class="sb-sidenav-menu-nested nav">
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_KETETAPAN, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-rekjbb-laporan.jsp">List Ketetapan</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_BLM, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-rekjbb-belum-bayar.jsp">List Belum Bayar</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_SDH, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-rekjbb-sudah-bayar.jsp">List Sudah Bayar</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_BLM_PENGEM, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-rekjbb-belum-pengembalian.jsp">List Belum Pengembalian</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_SDH_PENGEM, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-rekjbb-sudah-pengembalian.jsp">List Sudah Pengembalian</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_JBB_TURUN, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-rekjbb-tutun.jsp">List Turun</a>
                        <%}%>
                    </nav>
                </div>
                <%}%>
                <a class="nav-link" href="wp-history-reklame.jsp">
                    History Reklame
                </a>
                    
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_PIUTANG_SUM, AppObjInfo.COMMAND_VIEW) ||
                        userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_PIUTANG_DET, AppObjInfo.COMMAND_VIEW)){%>
                <a class="nav-link <%=rek3%>" href="#" data-toggle="collapse" data-target="#pagesPiutangRek" aria-expanded="false" aria-controls="pagesPiutangRek">
                    Laporan Piutang
                    <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                </a>
                <div class="collapse <%=rekChild3%>" <%=subColor2%> id="pagesPiutangRek" aria-labelledby="headingOne" data-parent="#sidenavAccordionPagesRek">
                    <nav class="sb-sidenav-menu-nested nav">
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_PIUTANG_SUM, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-reklame-piutang-sumary.jsp">Laporan Summary</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_PIUTANG_DET, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-reklame-piutang-detail.jsp">Laporan Detail</a>
                        <%}%>
                    </nav>
                </div>
                <%}%>    
                
                <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_DENDA_SUM, AppObjInfo.COMMAND_VIEW) ||
                        userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_DENDA_DET, AppObjInfo.COMMAND_VIEW)){%>
                <a class="nav-link <%=rek4%>" href="#" data-toggle="collapse" data-target="#pageDendaRek" aria-expanded="false" aria-controls="pageDendaRek">
                    Laporan Denda
                    <div class="sb-sidenav-collapse-arrow"><i class="fas fa-angle-down"></i></div>
                </a>
                <div class="collapse <%=rekChild4%>" <%=subColor2%> id="pageDendaRek" aria-labelledby="headingOne" data-parent="#sidenavAccordionPagesRek">
                    <nav class="sb-sidenav-menu-nested nav">
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_DENDA_SUM, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-reklame-denda-sumary.jsp">Laporan Summary</a>
                        <%}%>
                        <% if(userSession.checkPrivG1G2ObjCommand(AppObjInfo.G1_I_TAKSU_INSTANSI,AppObjInfo.G2_INSTANSI_REKLAME,AppObjInfo.OBJ_IN_REKLAME_DENDA_DET, AppObjInfo.COMMAND_VIEW)){%>
                        <a class="nav-link" href="<%=rootLoc%>wp-reklame-denda-detail.jsp">Laporan Detail</a>
                        <%}%>
                    </nav>
                </div>
                <%}%>
            </nav>
        </div>
        <%}%>
    </div>
</div>
<div class="sb-sidenav-footer">
<!--    
    Menentukan versi
    X versi Mayor (Perubahan arsitektur/fitur besar besaran)
    Y versi Minor (Penambahan beberapa fitur )
    Z versi perbaikan/patch/bugfix. (perbaikan /bugfix,security fix dsb).
    x.y.z
--> 
    <div class="small" >Version 1.4.6</div>
</div>