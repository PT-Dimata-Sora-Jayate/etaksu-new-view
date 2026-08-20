<ul class="mainnav">
    <li class="<%= activeHome %>"><a href="<%= approot %>/wpupload/wp-home.jsp"><i class="icon-home"></i><span>Informasi Badan</span> </a> </li>
    <li class="<%= activeNamaBadan %>"><a href="<%= approot %>/wpupload/wp-namabadan.jsp"><i class="icon-list-alt"></i><span>Pelaporan Pajak</span> </a> </li>
    <%--<li class="<%= activePembayaran %>"><a href="<%= approot %>/wpupload/wp-pembayaran.jsp"><i class="icon-upload"></i><span>Pelaporan Pembayaran Pajak</span> </a> </li>--%>
    <li class="<%= activeList %>" id="wpdaftar-drop">
        <a><i class="icon-list-ol"></i><span>Daftar Pelaporan Pajak</span></a>
        <div class="drop-wpdaftarpelapor">
            <a href="<%= approot %>/wpupload/wp-listlaporan.jsp">Belum Bayar</a>
            <a href="<%= approot %>/wpupload/wp-listsudahbayar.jsp">Sudah Bayar</a>
<!--            <a href="<%= approot %>/wpupload/wp-listpembayaran.jsp">List Pembayaran</a>-->
        </div>
    </li>
    <li class="<%= activeNamaBadanPanduan %>"><a href="<%= approot %>/wpupload/wp-namabadan-panduan.jsp"><i class="icon-question"></i><span>Panduan Pelaporan Pajak</span></a></li>
  </ul>