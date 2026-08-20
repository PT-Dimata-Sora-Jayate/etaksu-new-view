/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.webservice;

import com.dimata.qdep.db.DBHandler;
import com.dimata.qdep.db.DBResultSet;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;
import java.util.Enumeration;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;


/**
 *
 * @author IanRizky
 */
public class phrService extends HttpServlet {

	private String idCategory = "";
	private String idType = "";
	private String idKabupaten = "";
	private String tahun = "";
	
	private boolean error = true;
    private String message = "belum ada data";
	
	private JSONObject jSONObject = new JSONObject();
    private JSONArray jSONArray = new JSONArray();
    private JSONObject dataCostum = null;
	
    private int iCommand = 0;
    private int iErrCode = 0;
	
	private int KODE_PAJAK_HOTEL = 0;
	private int KODE_PAJAK_RESTO = 1;
	
	private String[] kodePajak = {
		"none","101","102"
	};
	
	private String[] kodePajakIdType = {
		"0","1","2"
	};
	
	
	protected void processRequest(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html;charset=UTF-8");
		
		this.idCategory = FRMQueryString.requestString(request, "id_category");
		this.idType = FRMQueryString.requestString(request, "id_type");
		this.idKabupaten = FRMQueryString.requestString(request, "id_kabupaten");
		this.tahun = FRMQueryString.requestString(request, "tahun");
		this.iCommand = FRMQueryString.requestCommand(request);
		this.iErrCode = 0;
		
		this.jSONObject = new JSONObject();
        this.jSONArray = new JSONArray();
        this.dataCostum = null;
		
		
		String authValue = request.getHeader("cti-auth-token");
		
		if (authValue.equals("vARIvmKf8dmTnB0TH7DVHNol0OGkOzOzxDHiNZ0FNwb5e8TfwLaiFN0p7G9GfIeVzPQ0efEyFm3QW8vYADc0rWmBNIwHfdIbj585DWtgPBpdfRnsTguM3QuIWwsbxLPIWPqpeHuZIdqy4ny5oKiZ7kohoq4PBBGGrjlw7d6mXS4khlDvfq5z5eOKQLWnK3gnLDXlV7gQ")){
			if (idCategory.equals("1")){

				if (idType.equals("")){
					for (int i = 0 ; i < kodePajak.length; i++){
						String sql = " SELECT SUM( IF( MASA_PAJAK = '01', TARGET, 0) ) AS '01',\n" +
                                                        " SUM( IF( MASA_PAJAK = '02', TARGET, 0) ) AS '02',\n" +
                                                        "SUM( IF( MASA_PAJAK = '03', TARGET, 0) ) AS '03',\n" +
                                                        "SUM( IF( MASA_PAJAK = '04', TARGET, 0) ) AS '04',\n" +
                                                        "SUM( IF( MASA_PAJAK = '05', TARGET, 0) ) AS '05',\n" +
                                                        "SUM( IF( MASA_PAJAK = '06', TARGET, 0) ) AS '06',\n" +
                                                        "SUM( IF( MASA_PAJAK = '07', TARGET, 0) ) AS '07',\n" +
                                                        "SUM( IF( MASA_PAJAK = '08', TARGET, 0) ) AS '08',\n" +
                                                        "SUM( IF( MASA_PAJAK = '09', TARGET, 0) ) AS '09',\n" +
                                                        "SUM( IF( MASA_PAJAK = '10', TARGET, 0) ) AS '10',\n" +
                                                        "SUM( IF( MASA_PAJAK = '11', TARGET, 0) ) AS '11',\n" +
                                                        "SUM( IF( MASA_PAJAK = '12', TARGET, 0) ) AS '12'"
                                                        + "FROM target WHERE TAHUN_PAJAK='"+tahun+"'";
						sql += " AND JENIS_USAHA LIKE '%"+kodePajak[i]+"%'";
						DBResultSet dbrs = null;
						try {
							dbrs = DBHandler.execQueryResult(sql);
							ResultSet rs = dbrs.getResultSet();
							message = "data tidak ditemukan";
							while (rs.next()) {
								error = false;
								message = "data berhasil";
								String target = rs.getString(1);
								if (target == null){
									target = "0";
								}
								this.dataCostum = new JSONObject();
								dataCostum.put("tahun", tahun);
								dataCostum.put("id_category", idCategory);
								dataCostum.put("id_type", kodePajakIdType[i]);
								dataCostum.put("id_kabupaten", "");
								dataCostum.put("januari", rs.getString(1));
								dataCostum.put("februari", rs.getString(2));
								dataCostum.put("maret", rs.getString(3));
								dataCostum.put("april", rs.getString(4));
								dataCostum.put("mei", rs.getString(5));
								dataCostum.put("juni", rs.getString(6));
								dataCostum.put("juli", rs.getString(7));
								dataCostum.put("agustus", rs.getString(8));
								dataCostum.put("september", rs.getString(9));
								dataCostum.put("oktober", rs.getString(10));
								dataCostum.put("november", rs.getString(11));
								dataCostum.put("desember", rs.getString(12));
								jSONArray.put(dataCostum);
							}
						} catch (Exception e) {
							message = "error saat mengambil data";
						} finally {
							DBResultSet.close(dbrs);
						}
					}
				} else {
                                        String sql = " SELECT SUM( IF( MASA_PAJAK = '01', TARGET, 0) ) AS '01',\n" +
                                                        " SUM( IF( MASA_PAJAK = '02', TARGET, 0) ) AS '02',\n" +
                                                        "SUM( IF( MASA_PAJAK = '03', TARGET, 0) ) AS '03',\n" +
                                                        "SUM( IF( MASA_PAJAK = '04', TARGET, 0) ) AS '04',\n" +
                                                        "SUM( IF( MASA_PAJAK = '05', TARGET, 0) ) AS '05',\n" +
                                                        "SUM( IF( MASA_PAJAK = '06', TARGET, 0) ) AS '06',\n" +
                                                        "SUM( IF( MASA_PAJAK = '07', TARGET, 0) ) AS '07',\n" +
                                                        "SUM( IF( MASA_PAJAK = '08', TARGET, 0) ) AS '08',\n" +
                                                        "SUM( IF( MASA_PAJAK = '09', TARGET, 0) ) AS '09',\n" +
                                                        "SUM( IF( MASA_PAJAK = '10', TARGET, 0) ) AS '10',\n" +
                                                        "SUM( IF( MASA_PAJAK = '11', TARGET, 0) ) AS '11',\n" +
                                                        "SUM( IF( MASA_PAJAK = '12', TARGET, 0) ) AS '12'"
                                                + "FROM target "
                                                + "WHERE TAHUN_PAJAK='"+tahun+"'";
						sql += " AND JENIS_USAHA LIKE '%"+kodePajak[Integer.valueOf(idType)]+"%'";
						DBResultSet dbrs = null;
						try {
							dbrs = DBHandler.execQueryResult(sql);
							ResultSet rs = dbrs.getResultSet();
							message = "data tidak ditemukan";
							while (rs.next()) {
								error = false;
								message = "data berhasil";
								String target = rs.getString(1);
								if (target == null){
									target = "0";
								}
								this.dataCostum = new JSONObject();
								dataCostum.put("tahun", tahun);
								dataCostum.put("id_category", idCategory);
								dataCostum.put("id_type", kodePajakIdType[Integer.valueOf(idType)]);
								dataCostum.put("id_kabupaten", "");
								dataCostum.put("januari", rs.getString(1));
								dataCostum.put("februari", rs.getString(2));
								dataCostum.put("maret", rs.getString(3));
								dataCostum.put("april", rs.getString(4));
								dataCostum.put("mei", rs.getString(5));
								dataCostum.put("juni", rs.getString(6));
								dataCostum.put("juli", rs.getString(7));
								dataCostum.put("agustus", rs.getString(8));
								dataCostum.put("september", rs.getString(9));
								dataCostum.put("oktober", rs.getString(10));
								dataCostum.put("november", rs.getString(11));
								dataCostum.put("desember", rs.getString(12));
								jSONArray.put(dataCostum);
							}
						} catch (Exception e) {
							message = "error saat mengambil data";
						} finally {
							DBResultSet.close(dbrs);
						}
				}
			} else if (idCategory.equals("2")){

				if (idType.equals("")){
					for (int i = 0 ; i < kodePajak.length; i++){
						String sql = "SELECT "+
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '1', JUMLAH_PAJAK, 0) ) AS '01'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '2', JUMLAH_PAJAK, 0) ) AS '02'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '3', JUMLAH_PAJAK, 0) ) AS '03'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '4', JUMLAH_PAJAK, 0) ) AS '04'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '5', JUMLAH_PAJAK, 0) ) AS '05'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '6', JUMLAH_PAJAK, 0) ) AS '06'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '7', JUMLAH_PAJAK, 0) ) AS '07'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '8', JUMLAH_PAJAK, 0) ) AS '08'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '9', JUMLAH_PAJAK, 0) ) AS '09'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '10', JUMLAH_PAJAK, 0) ) AS '10'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '11', JUMLAH_PAJAK, 0) ) AS '11'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '12', JUMLAH_PAJAK, 0) ) AS '12'" +
                                                        "FROM `pembayaran` WHERE YEAR(tanggal_pembayaran)='"+tahun+"' AND KODE_PAJAK = '"+kodePajak[i]+"'";
                                                
						DBResultSet dbrs = null;
						try {
							dbrs = DBHandler.execQueryResult(sql);
							ResultSet rs = dbrs.getResultSet();
							message = "data tidak ditemukan";
							while (rs.next()) {
								error = false;
								message = "data berhasil";
								String januari = rs.getString(1);
								if (januari == null){
									januari = "0";
								}
								String februari = rs.getString(2);
								if (februari == null){
									februari = "0";
								}
								String maret = rs.getString(3);
								if (maret == null){
									maret = "0";
								}
								String april = rs.getString(4);
								if (april == null){
									april = "0";
								}
								String mei = rs.getString(5);
								if (mei == null){
									mei = "0";
								}
								String juni = rs.getString(6);
								if (juni == null){
									juni = "0";
								}
								String juli = rs.getString(7);
								if (juli == null){
									juli = "0";
								}
								String agustus = rs.getString(8);
								if (agustus == null){
									agustus = "0";
								}
								String september = rs.getString(9);
								if (september == null){
									september = "0";
								}
								String oktober = rs.getString(10);
								if (oktober == null){
									oktober = "0";
								}
								String november = rs.getString(11);
								if (november == null){
									november = "0";
								}
								String desember = rs.getString(12);
								if (desember == null){
									desember = "0";
								}
								this.dataCostum = new JSONObject();
								dataCostum.put("tahun", tahun);
								dataCostum.put("id_category", idCategory);
								dataCostum.put("id_type", kodePajakIdType[i]);
								dataCostum.put("id_kabupaten", "");
								dataCostum.put("januari", januari);
								dataCostum.put("februari", februari);
								dataCostum.put("maret", maret);
								dataCostum.put("april", april);
								dataCostum.put("mei", mei);
								dataCostum.put("juni", juni);
								dataCostum.put("juli", juli);
								dataCostum.put("agustus", agustus);
								dataCostum.put("september", september);
								dataCostum.put("oktober", oktober);
								dataCostum.put("november", november);
								dataCostum.put("desember", desember);
								jSONArray.put(dataCostum);
							}
						} catch (Exception e) {
							message = "error saat mengambil data";
						} finally {
							DBResultSet.close(dbrs);
						}
					}
				} else {
					String sql = "SELECT "+
                                                         "SUM( IF( MONTH(tanggal_pembayaran) = '1', JUMLAH_PAJAK, 0) ) AS '01'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '2', JUMLAH_PAJAK, 0) ) AS '02'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '3', JUMLAH_PAJAK, 0) ) AS '03'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '4', JUMLAH_PAJAK, 0) ) AS '04'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '5', JUMLAH_PAJAK, 0) ) AS '05'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '6', JUMLAH_PAJAK, 0) ) AS '06'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '7', JUMLAH_PAJAK, 0) ) AS '07'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '8', JUMLAH_PAJAK, 0) ) AS '08'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '9', JUMLAH_PAJAK, 0) ) AS '09'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '10', JUMLAH_PAJAK, 0) ) AS '10'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '11', JUMLAH_PAJAK, 0) ) AS '11'," +
                                                        "SUM( IF( MONTH(tanggal_pembayaran) = '12', JUMLAH_PAJAK, 0) ) AS '12'" +
                                                        "FROM `pembayaran` WHERE YEAR(tanggal_pembayaran)='"+tahun+"' AND KODE_PAJAK = '"+kodePajak[Integer.valueOf(idType)]+"'";
                                        
						DBResultSet dbrs = null;
						try {
							dbrs = DBHandler.execQueryResult(sql);
							ResultSet rs = dbrs.getResultSet();
							message = "data tidak ditemukan";
							while (rs.next()) {
								error = false;
								message = "data berhasil";
								String januari = rs.getString(1);
								if (januari == null){
									januari = "0";
								}
								String februari = rs.getString(2);
								if (februari == null){
									februari = "0";
								}
								String maret = rs.getString(3);
								if (maret == null){
									maret = "0";
								}
								String april = rs.getString(4);
								if (april == null){
									april = "0";
								}
								String mei = rs.getString(5);
								if (mei == null){
									mei = "0";
								}
								String juni = rs.getString(6);
								if (juni == null){
									juni = "0";
								}
								String juli = rs.getString(7);
								if (juli == null){
									juli = "0";
								}
								String agustus = rs.getString(8);
								if (agustus == null){
									agustus = "0";
								}
								String september = rs.getString(9);
								if (september == null){
									september = "0";
								}
								String oktober = rs.getString(10);
								if (oktober == null){
									oktober = "0";
								}
								String november = rs.getString(11);
								if (november == null){
									november = "0";
								}
								String desember = rs.getString(12);
								if (desember == null){
									desember = "0";
								}
								this.dataCostum = new JSONObject();
								dataCostum.put("tahun", tahun);
								dataCostum.put("id_category", idCategory);
								dataCostum.put("id_type", kodePajakIdType[Integer.valueOf(idType)]);
								dataCostum.put("id_kabupaten", "5");
								dataCostum.put("januari", januari);
								dataCostum.put("februari", februari);
								dataCostum.put("maret", maret);
								dataCostum.put("april", april);
								dataCostum.put("mei", mei);
								dataCostum.put("juni", juni);
								dataCostum.put("juli", juli);
								dataCostum.put("agustus", agustus);
								dataCostum.put("september", september);
								dataCostum.put("oktober", oktober);
								dataCostum.put("november", november);
								dataCostum.put("desember", desember);
								jSONArray.put(dataCostum);
							}
						} catch (Exception e) {
							message = "error saat mengambil data";
						} finally {
							DBResultSet.close(dbrs);
						}
				}
			} else if (idCategory.equals("3")){

				if (idType.equals("")){
                                    for (int i = 0 ; i < kodePajak.length; i++){
                                        String sql = "SELECT \n" +
                                                    "SUM( IF( MASA_PAJAK = '01', `HARUS_DIBAYAR`, 0) ) AS '01',\n" +
                                                    "SUM( IF( MASA_PAJAK = '02', `HARUS_DIBAYAR`, 0) ) AS '02',\n" +
                                                    "SUM( IF( MASA_PAJAK = '03', `HARUS_DIBAYAR`, 0) ) AS '03',\n" +
                                                    "SUM( IF( MASA_PAJAK = '04', `HARUS_DIBAYAR`, 0) ) AS '04',\n" +
                                                    "SUM( IF( MASA_PAJAK = '05', `HARUS_DIBAYAR`, 0) ) AS '05',\n" +
                                                    "SUM( IF( MASA_PAJAK = '06', `HARUS_DIBAYAR`, 0) ) AS '06',\n" +
                                                    "SUM( IF( MASA_PAJAK = '07', `HARUS_DIBAYAR`, 0) ) AS '07',\n" +
                                                    "SUM( IF( MASA_PAJAK = '08', `HARUS_DIBAYAR`, 0) ) AS '08',\n" +
                                                    "SUM( IF( MASA_PAJAK = '09', `HARUS_DIBAYAR`, 0) ) AS '09',\n" +
                                                    "SUM( IF( MASA_PAJAK = '10', `HARUS_DIBAYAR`, 0) ) AS '10',\n" +
                                                    "SUM( IF( MASA_PAJAK = '11', `HARUS_DIBAYAR`, 0) ) AS '11',\n" +
                                                    "SUM( IF( MASA_PAJAK = '12', `HARUS_DIBAYAR`, 0) ) AS '12'\n" +
                                                    "FROM `view_e_sptpd` WHERE TAHUN_PAJAK='"+tahun+"' AND KODE_PAJAK = '"+kodePajak[i]+"'";
                                        
                                        DBResultSet dbrs = null;
                                        try {
                                                dbrs = DBHandler.execQueryResult(sql);
                                                ResultSet rs = dbrs.getResultSet();
                                                message = "data tidak ditemukan";
                                                while (rs.next()) {
                                                        error = false;
                                                        message = "data berhasil";
                                                        String januari = rs.getString(1);
                                                        if (januari == null){
                                                                januari = "0";
                                                        }
                                                        String februari = rs.getString(2);
                                                        if (februari == null){
                                                                februari = "0";
                                                        }
                                                        String maret = rs.getString(3);
                                                        if (maret == null){
                                                                maret = "0";
                                                        }
                                                        String april = rs.getString(4);
                                                        if (april == null){
                                                                april = "0";
                                                        }
                                                        String mei = rs.getString(5);
                                                        if (mei == null){
                                                                mei = "0";
                                                        }
                                                        String juni = rs.getString(6);
                                                        if (juni == null){
                                                                juni = "0";
                                                        }
                                                        String juli = rs.getString(7);
                                                        if (juli == null){
                                                                juli = "0";
                                                        }
                                                        String agustus = rs.getString(8);
                                                        if (agustus == null){
                                                                agustus = "0";
                                                        }
                                                        String september = rs.getString(9);
                                                        if (september == null){
                                                                september = "0";
                                                        }
                                                        String oktober = rs.getString(10);
                                                        if (oktober == null){
                                                                oktober = "0";
                                                        }
                                                        String november = rs.getString(11);
                                                        if (november == null){
                                                                november = "0";
                                                        }
                                                        String desember = rs.getString(12);
                                                        if (desember == null){
                                                                desember = "0";
                                                        }
                                                        this.dataCostum = new JSONObject();
                                                        dataCostum.put("tahun", tahun);
                                                        dataCostum.put("id_category", idCategory);
                                                        dataCostum.put("id_type", kodePajakIdType[i]);
                                                        dataCostum.put("id_kabupaten", "");
                                                        dataCostum.put("januari", januari);
                                                        dataCostum.put("februari", februari);
                                                        dataCostum.put("maret", maret);
                                                        dataCostum.put("april", april);
                                                        dataCostum.put("mei", mei);
                                                        dataCostum.put("juni", juni);
                                                        dataCostum.put("juli", juli);
                                                        dataCostum.put("agustus", agustus);
                                                        dataCostum.put("september", september);
                                                        dataCostum.put("oktober", oktober);
                                                        dataCostum.put("november", november);
                                                        dataCostum.put("desember", desember);
                                                        jSONArray.put(dataCostum);
                                                }
                                        } catch (Exception e) {
                                                message = "error saat mengambil data";
                                        } finally {
                                                DBResultSet.close(dbrs);
                                        }
                                    }
				} else {
                                        String sql = "SELECT \n" +
                                                   "SUM( IF( MASA_PAJAK = '01', `HARUS_DIBAYAR`, 0) ) AS '01',\n" +
                                                    "SUM( IF( MASA_PAJAK = '02', `HARUS_DIBAYAR`, 0) ) AS '02',\n" +
                                                    "SUM( IF( MASA_PAJAK = '03', `HARUS_DIBAYAR`, 0) ) AS '03',\n" +
                                                    "SUM( IF( MASA_PAJAK = '04', `HARUS_DIBAYAR`, 0) ) AS '04',\n" +
                                                    "SUM( IF( MASA_PAJAK = '05', `HARUS_DIBAYAR`, 0) ) AS '05',\n" +
                                                    "SUM( IF( MASA_PAJAK = '06', `HARUS_DIBAYAR`, 0) ) AS '06',\n" +
                                                    "SUM( IF( MASA_PAJAK = '07', `HARUS_DIBAYAR`, 0) ) AS '07',\n" +
                                                    "SUM( IF( MASA_PAJAK = '08', `HARUS_DIBAYAR`, 0) ) AS '08',\n" +
                                                    "SUM( IF( MASA_PAJAK = '09', `HARUS_DIBAYAR`, 0) ) AS '09',\n" +
                                                    "SUM( IF( MASA_PAJAK = '10', `HARUS_DIBAYAR`, 0) ) AS '10',\n" +
                                                    "SUM( IF( MASA_PAJAK = '11', `HARUS_DIBAYAR`, 0) ) AS '11',\n" +
                                                    "SUM( IF( MASA_PAJAK = '12', `HARUS_DIBAYAR`, 0) ) AS '12'\n" +
                                                    "FROM `view_e_sptpd` WHERE TAHUN_PAJAK='"+tahun+"' AND KODE_PAJAK = '"+kodePajak[Integer.valueOf(idType)]+"'";
                                        
                                        DBResultSet dbrs = null;
                                        try {
                                            dbrs = DBHandler.execQueryResult(sql);
                                            ResultSet rs = dbrs.getResultSet();
                                            message = "data tidak ditemukan";
                                            while (rs.next()) {
                                                    error = false;
                                                    message = "data berhasil";
                                                    String januari = rs.getString(1);
                                                    if (januari == null){
                                                            januari = "0";
                                                    }
                                                    String februari = rs.getString(2);
                                                    if (februari == null){
                                                            februari = "0";
                                                    }
                                                    String maret = rs.getString(3);
                                                    if (maret == null){
                                                            maret = "0";
                                                    }
                                                    String april = rs.getString(4);
                                                    if (april == null){
                                                            april = "0";
                                                    }
                                                    String mei = rs.getString(5);
                                                    if (mei == null){
                                                            mei = "0";
                                                    }
                                                    String juni = rs.getString(6);
                                                    if (juni == null){
                                                            juni = "0";
                                                    }
                                                    String juli = rs.getString(7);
                                                    if (juli == null){
                                                            juli = "0";
                                                    }
                                                    String agustus = rs.getString(8);
                                                    if (agustus == null){
                                                            agustus = "0";
                                                    }
                                                    String september = rs.getString(9);
                                                    if (september == null){
                                                            september = "0";
                                                    }
                                                    String oktober = rs.getString(10);
                                                    if (oktober == null){
                                                            oktober = "0";
                                                    }
                                                    String november = rs.getString(11);
                                                    if (november == null){
                                                            november = "0";
                                                    }
                                                    String desember = rs.getString(12);
                                                    if (desember == null){
                                                            desember = "0";
                                                    }
                                                    this.dataCostum = new JSONObject();
                                                    dataCostum.put("tahun", tahun);
                                                    dataCostum.put("id_category", idCategory);
                                                    dataCostum.put("id_type", kodePajakIdType[Integer.valueOf(idType)]);
                                                    dataCostum.put("id_kabupaten", "5");
                                                    dataCostum.put("januari", januari);
                                                    dataCostum.put("februari", februari);
                                                    dataCostum.put("maret", maret);
                                                    dataCostum.put("april", april);
                                                    dataCostum.put("mei", mei);
                                                    dataCostum.put("juni", juni);
                                                    dataCostum.put("juli", juli);
                                                    dataCostum.put("agustus", agustus);
                                                    dataCostum.put("september", september);
                                                    dataCostum.put("oktober", oktober);
                                                    dataCostum.put("november", november);
                                                    dataCostum.put("desember", desember);
                                                    jSONArray.put(dataCostum);
                                            }
                                    } catch (Exception e) {
                                            message = "error saat mengambil data";
                                    } finally {
                                            DBResultSet.close(dbrs);
                                    }
				}
			} else if (idCategory.equals("5")){
                            if (idType.equals("")){
                                    for (int i = 0 ; i < kodePajak.length; i++){
                                        String sql = "SELECT \n" +
                                                "COUNT( nama_badan ) AS '01',\n" +
                                                "COUNT( nama_badan ) AS '02',\n" +
                                                "COUNT( nama_badan ) AS '03',\n" +
                                                "COUNT( nama_badan ) AS '04',\n" +
                                                "COUNT( nama_badan ) AS '05',\n" +
                                                "COUNT( nama_badan ) AS '06',\n" +
                                                "COUNT( nama_badan ) AS '07',\n" +
                                                "COUNT( nama_badan ) AS '08',\n" +
                                                "COUNT( nama_badan ) AS '09',\n" +
                                                "COUNT( nama_badan ) AS '10',\n" +
                                                "COUNT( nama_badan ) AS '11',\n" +
                                                "COUNT( nama_badan ) AS '12'" +
                                                "FROM `view_nama_badan` WHERE parent_id != '0' AND JENIS_USAHA = '"+kodePajak[i]+"'";
                                                                                        
                                        DBResultSet dbrs = null;
                                        try {
                                                dbrs = DBHandler.execQueryResult(sql);
                                                ResultSet rs = dbrs.getResultSet();
                                                message = "data tidak ditemukan";
                                                while (rs.next()) {
                                                        error = false;
                                                        message = "data berhasil";
                                                        String januari = rs.getString(1);
                                                        if (januari == null){
                                                                januari = "0";
                                                        }
                                                        String februari = rs.getString(2);
                                                        if (februari == null){
                                                                februari = "0";
                                                        }
                                                        String maret = rs.getString(3);
                                                        if (maret == null){
                                                                maret = "0";
                                                        }
                                                        String april = rs.getString(4);
                                                        if (april == null){
                                                                april = "0";
                                                        }
                                                        String mei = rs.getString(5);
                                                        if (mei == null){
                                                                mei = "0";
                                                        }
                                                        String juni = rs.getString(6);
                                                        if (juni == null){
                                                                juni = "0";
                                                        }
                                                        String juli = rs.getString(7);
                                                        if (juli == null){
                                                                juli = "0";
                                                        }
                                                        String agustus = rs.getString(8);
                                                        if (agustus == null){
                                                                agustus = "0";
                                                        }
                                                        String september = rs.getString(9);
                                                        if (september == null){
                                                                september = "0";
                                                        }
                                                        String oktober = rs.getString(10);
                                                        if (oktober == null){
                                                                oktober = "0";
                                                        }
                                                        String november = rs.getString(11);
                                                        if (november == null){
                                                                november = "0";
                                                        }
                                                        String desember = rs.getString(12);
                                                        if (desember == null){
                                                                desember = "0";
                                                        }
                                                        this.dataCostum = new JSONObject();
                                                        dataCostum.put("tahun", tahun);
                                                        dataCostum.put("id_category", idCategory);
                                                        dataCostum.put("id_type", kodePajakIdType[i]);
                                                        dataCostum.put("id_kabupaten", "");
                                                        dataCostum.put("januari", januari);
                                                        dataCostum.put("februari", februari);
                                                        dataCostum.put("maret", maret);
                                                        dataCostum.put("april", april);
                                                        dataCostum.put("mei", mei);
                                                        dataCostum.put("juni", juni);
                                                        dataCostum.put("juli", juli);
                                                        dataCostum.put("agustus", agustus);
                                                        dataCostum.put("september", september);
                                                        dataCostum.put("oktober", oktober);
                                                        dataCostum.put("november", november);
                                                        dataCostum.put("desember", desember);
                                                        jSONArray.put(dataCostum);
                                                }
                                        } catch (Exception e) {
                                                message = "error saat mengambil data";
                                        } finally {
                                                DBResultSet.close(dbrs);
                                        }
                                    }
				} else {
                                     String sql = "SELECT \n" +
                                                "COUNT( nama_badan ) AS '01',\n" +
                                                "COUNT( nama_badan ) AS '02',\n" +
                                                "COUNT( nama_badan ) AS '03',\n" +
                                                "COUNT( nama_badan ) AS '04',\n" +
                                                "COUNT( nama_badan ) AS '05',\n" +
                                                "COUNT( nama_badan ) AS '06',\n" +
                                                "COUNT( nama_badan ) AS '07',\n" +
                                                "COUNT( nama_badan ) AS '08',\n" +
                                                "COUNT( nama_badan ) AS '09',\n" +
                                                "COUNT( nama_badan ) AS '10',\n" +
                                                "COUNT( nama_badan ) AS '11',\n" +
                                                "COUNT( nama_badan ) AS '12'" +
                                                "FROM `view_nama_badan` WHERE parent_id != '0' AND JENIS_USAHA = '"+kodePajak[Integer.valueOf(idType)]+"'";
                                        
                                        DBResultSet dbrs = null;
                                        try {
                                            dbrs = DBHandler.execQueryResult(sql);
                                            ResultSet rs = dbrs.getResultSet();
                                            message = "data tidak ditemukan";
                                            while (rs.next()) {
                                                    error = false;
                                                    message = "data berhasil";
                                                    String januari = rs.getString(1);
                                                    if (januari == null){
                                                            januari = "0";
                                                    }
                                                    String februari = rs.getString(2);
                                                    if (februari == null){
                                                            februari = "0";
                                                    }
                                                    String maret = rs.getString(3);
                                                    if (maret == null){
                                                            maret = "0";
                                                    }
                                                    String april = rs.getString(4);
                                                    if (april == null){
                                                            april = "0";
                                                    }
                                                    String mei = rs.getString(5);
                                                    if (mei == null){
                                                            mei = "0";
                                                    }
                                                    String juni = rs.getString(6);
                                                    if (juni == null){
                                                            juni = "0";
                                                    }
                                                    String juli = rs.getString(7);
                                                    if (juli == null){
                                                            juli = "0";
                                                    }
                                                    String agustus = rs.getString(8);
                                                    if (agustus == null){
                                                            agustus = "0";
                                                    }
                                                    String september = rs.getString(9);
                                                    if (september == null){
                                                            september = "0";
                                                    }
                                                    String oktober = rs.getString(10);
                                                    if (oktober == null){
                                                            oktober = "0";
                                                    }
                                                    String november = rs.getString(11);
                                                    if (november == null){
                                                            november = "0";
                                                    }
                                                    String desember = rs.getString(12);
                                                    if (desember == null){
                                                            desember = "0";
                                                    }
                                                    this.dataCostum = new JSONObject();
                                                    dataCostum.put("tahun", tahun);
                                                    dataCostum.put("id_category", idCategory);
                                                    dataCostum.put("id_type", kodePajakIdType[Integer.valueOf(idType)]);
                                                    dataCostum.put("id_kabupaten", "5");
                                                    dataCostum.put("januari", januari);
                                                    dataCostum.put("februari", februari);
                                                    dataCostum.put("maret", maret);
                                                    dataCostum.put("april", april);
                                                    dataCostum.put("mei", mei);
                                                    dataCostum.put("juni", juni);
                                                    dataCostum.put("juli", juli);
                                                    dataCostum.put("agustus", agustus);
                                                    dataCostum.put("september", september);
                                                    dataCostum.put("oktober", oktober);
                                                    dataCostum.put("november", november);
                                                    dataCostum.put("desember", desember);
                                                    jSONArray.put(dataCostum);
                                            }
                                    } catch (Exception e) {
                                            message = "error saat mengambil data";
                                    } finally {
                                            DBResultSet.close(dbrs);
                                    }
				}
                        
                        

                    }	
		}
        
		
		try {
            jSONObject.put("error", error);
            jSONObject.put("message", message);
            if (dataCostum != null) {
                jSONObject.put("data", jSONArray);
            }

        } catch (JSONException ex) {
            ex.printStackTrace();
        }
		response.getWriter().print(this.jSONObject);
        
	}

	// <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
	/**
	 * Handles the HTTP <code>GET</code> method.
	 *
	 * @param request servlet request
	 * @param response servlet response
	 * @throws ServletException if a servlet-specific error occurs
	 * @throws IOException if an I/O error occurs
	 */
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processRequest(request, response);
	}

	/**
	 * Handles the HTTP <code>POST</code> method.
	 *
	 * @param request servlet request
	 * @param response servlet response
	 * @throws ServletException if a servlet-specific error occurs
	 * @throws IOException if an I/O error occurs
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processRequest(request, response);
	}

	/**
	 * Returns a short description of the servlet.
	 *
	 * @return a String containing servlet description
	 */
	@Override
	public String getServletInfo() {
		return "Short description";
	}// </editor-fold>

}
