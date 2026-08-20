/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.dtaxintegration.session;

/**
 *
 * @author dimata005
 */
/**
 *
 * @author dimata005
 */
/* java package */
import com.dimata.dtaxintegration.entity.inquery.Bphtb;
import com.dimata.dtaxintegration.entity.inquery.BphtbIprotax;
import com.dimata.dtaxintegration.entity.inquery.Pbb;
import com.dimata.dtaxintegration.entity.inquery.Retribusi;
import com.dimata.dtaxintegration.entity.inquery.Simpatda;
import com.dimata.dtaxintegration.entity.loghistory.PstLogHistoryTransaksi;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtb;
import com.dimata.dtaxintegration.entity.payment.PstPaymentBphtbIprotax;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPbb;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforOpenPhr;
import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforPhrH;
import com.dimata.dtaxintegration.entity.payment.PstPaymentRetribusi;
import java.sql.*;

/* package qdep */
import com.dimata.qdep.db.*;
import com.dimata.util.Formater;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.esptpd.PstESPTPD;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdDetail;
import com.dimata.wpupload.entity.esptpd.PstReklameSkpdMain;
import com.dimata.wpupload.entity.reklame.PstReklameKategori;
import com.dimata.wpupload.entity.reklame.PstReklamepermohonan;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import java.util.HashMap;
import java.util.Vector;

public class SessSimpatda {
    
    /**
     * get tagihan belum bayar
     * @param where
     * @return 
     */
    public static Vector getListSimpatda(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            //sql = "SELECT ID, replace(NAMA, '''', '') AS NAMA, JUMLAH, INSTANSI, MASA_PAJAK, TAHUN_PAJAK, ALAMAT, POKOK, DENDA, ID_KEY, NO_SPTPD FROM VIEW_SIMPATDA ";
            sql = "SELECT*FROM `view_simpatda_belum_bayar_abt`";
            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("no_tagihan"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("kd_instansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("pokok"));
                simpatda.setDenda(rs.getString("denda"));
                //simpatda.setNoSspdSimpatda(rs.getString("NO_SPTPD"));
                simpatda.setKeterangan(rs.getString("keterangan"));
                simpatda.setNamaPemilik(rs.getString("nama_pemilik"));
                simpatda.setJenisUsaha(rs.getString("pajak_usaha"));

                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    /**
     * mengambil data tagihan perkir yang belum bayar
     * @param where
     * @return 
     */
    public static Vector getListParkir(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            //sql = "SELECT ID, replace(NAMA, '''', '') AS NAMA, JUMLAH, INSTANSI, MASA_PAJAK, TAHUN_PAJAK, ALAMAT, POKOK, DENDA, ID_KEY, NO_SPTPD FROM VIEW_SIMPATDA ";
            sql = "SELECT*FROM `view_simpatda_belum_bayar_parkir`";
            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("no_tagihan"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("kode_instansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                //simpatda.setNoSspdSimpatda(rs.getString("NO_SPTPD"));
                simpatda.setKeterangan(rs.getString("keterangan"));
                simpatda.setNamaPemilik(rs.getString("nama_pemilik"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(rs.getString("jatuh_tempo"));
                simpatda.setWaktu(rs.getString("waktu"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));

                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
     //add 220120 2017132 parkir get tagihan on local
    public static Vector getListReklame(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            //sql = "SELECT ID, replace(NAMA, '''', '') AS NAMA, JUMLAH, INSTANSI, MASA_PAJAK, TAHUN_PAJAK, ALAMAT, POKOK, DENDA, ID_KEY, NO_SPTPD FROM VIEW_SIMPATDA ";
            sql = "SELECT*FROM `view_simpatda_belum_bayar_reklame`";
            if (!where.equals("")) {
                sql = sql + "where no_tagihan='"+where+"'";
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();
                
                HashMap<String,String> dataViewsimpatdata = PstESPTPD.listFromViewSipatdata(where);

                simpatda.setId(rs.getString("no_tagihan"));
                simpatda.setNpwpd(dataViewsimpatdata.get("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah_tagihan"));
                simpatda.setInstansi(rs.getString("kode_instansi"));
                simpatda.setAlamat(rs.getString("lokasi_rek"));
                simpatda.setBulanSimpatda(dataViewsimpatdata.get("bulan"));
                simpatda.setTahunSimpatda(dataViewsimpatdata.get("tahun"));
                simpatda.setPokok(rs.getString("pokok"));
                simpatda.setDenda(rs.getString("denda"));
                //simpatda.setNoSspdSimpatda(rs.getString("NO_SPTPD"));
                simpatda.setKeterangan(rs.getString("keterangan"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJenisUsaha(rs.getString("jenis_reklame"));

                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    /**
     * get tagihan penerangn jlan yang belum bayar
     * @param where
     * @return 
     */
    public static Vector getListJalan(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            //sql = "SELECT ID, replace(NAMA, '''', '') AS NAMA, JUMLAH, INSTANSI, MASA_PAJAK, TAHUN_PAJAK, ALAMAT, POKOK, DENDA, ID_KEY, NO_SPTPD FROM VIEW_SIMPATDA ";
            sql = "SELECT*FROM `view_simpatda_belum_bayar_penjalan`";
            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_pembayaran"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah_tagihan"));
                simpatda.setInstansi(rs.getString("kode_instansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                //simpatda.setNoSspdSimpatda(rs.getString("NO_SPTPD"));
                simpatda.setKeterangan(rs.getString("keterangan"));
                simpatda.setNamaPemilik(rs.getString("nama_pemilik"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(rs.getString("jatuh_tempo"));
                simpatda.setWaktu(rs.getString("waktu"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));

                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    public synchronized static Vector getListSimpatdaOpenPhr(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " sNoId," + //id
                    " sNama," + //nama
                    " jum_tagihan," + //jumlah
                    " sKet_1," + //alamat
                    " sKet_2," + //bulan
                    " sKet_3," + //tahun
                    " sKet_4," + //pokok
                    " sKet_5," + //denda
                    " sKet_6," + //keterangan
                    " sKet_7," + //npwpd
                    " sKet_8," + //tanggal awal
                    " sKet_9," + // tanggal akhir
                    " npwpd "
                    + " FROM view_simpatda ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("sNoId"));
                simpatda.setNpwpd(rs.getString("sKet_7"));
                simpatda.setNamaSimpatda(rs.getString("sNama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("sKet_1"));
                simpatda.setBulanSimpatda(rs.getString("sKet_2"));
                simpatda.setTahunSimpatda(rs.getString("sKet_3"));
                simpatda.setPokok(rs.getString("sKet_4"));
                simpatda.setDenda(rs.getString("sKet_5"));
                simpatda.setKeterangan(rs.getString("sKet_6"));
                simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
                simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //28-11-2019 2017132
    public synchronized static Vector getListSimpatdaOpenAbt(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " sNoId," + //id
                    " sNama," + //nama
                    " jum_tagihan," + //jumlah
                    " sKet_1," + //alamat
                    " sKet_2," + //bulan
                    " sKet_3," + //tahun
                    " sKet_4," + //pokok
                    " sKet_5," + //denda
                    " sKet_6," + //keterangan
                    " sKet_7," + //npwpd
                    " sKet_8," + //tanggal awal
                    " sKet_9," + // tanggal akhir
                    " npwpd "
                    + " FROM view_simpatda ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("sNoId"));
                simpatda.setNpwpd(rs.getString("sKet_7"));
                simpatda.setNamaSimpatda(rs.getString("sNama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("sKet_1"));
                simpatda.setBulanSimpatda(rs.getString("sKet_2"));
                simpatda.setTahunSimpatda(rs.getString("sKet_3"));
                simpatda.setPokok(rs.getString("sKet_4"));
                simpatda.setDenda(rs.getString("sKet_5"));
                simpatda.setKeterangan(rs.getString("sKet_6"));
                simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
                simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //28-11-2019 2017132
    public synchronized static Vector getListSimpatdaOpenParkir(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " sNoId," + //id
                    " sNama," + //nama
                    " jum_tagihan," + //jumlah
                    " sKet_1," + //alamat
                    " sKet_2," + //bulan
                    " sKet_3," + //tahun
                    " sKet_4," + //pokok
                    " sKet_5," + //denda
                    " sKet_6," + //keterangan
                    " sKet_7," + //npwpd
                    " sKet_8," + //tanggal awal
                    " sKet_9," + // tanggal akhir
                    " npwpd "
                    + " FROM view_simpatda ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("sNoId"));
                simpatda.setNpwpd(rs.getString("sKet_7"));
                simpatda.setNamaSimpatda(rs.getString("sNama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("sKet_1"));
                simpatda.setBulanSimpatda(rs.getString("sKet_2"));
                simpatda.setTahunSimpatda(rs.getString("sKet_3"));
                simpatda.setPokok(rs.getString("sKet_4"));
                simpatda.setDenda(rs.getString("sKet_5"));
                simpatda.setKeterangan(rs.getString("sKet_6"));
                simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
                simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //28-11-2019 2017132
    public synchronized static Vector getListSimpatdaOpenReklame(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " sNoId," + //id
                    " sNama," + //nama
                    " jum_tagihan," + //jumlah
                    " sKet_1," + //alamat
                    " sKet_2," + //bulan
                    " sKet_3," + //tahun
                    " sKet_4," + //pokok
                    " sKet_5," + //denda
                    " sKet_6," + //keterangan
                    " sKet_7," + //npwpd
                    " sKet_8," + //tanggal awal
                    " sKet_9," + // tanggal akhir
                    " npwpd "
                    + " FROM view_simpatda ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("sNoId"));
                simpatda.setNpwpd(rs.getString("sKet_7"));
                simpatda.setNamaSimpatda(rs.getString("sNama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("sKet_1"));
                simpatda.setBulanSimpatda(rs.getString("sKet_2"));
                simpatda.setTahunSimpatda(rs.getString("sKet_3"));
                simpatda.setPokok(rs.getString("sKet_4"));
                simpatda.setDenda(rs.getString("sKet_5"));
                simpatda.setKeterangan(rs.getString("sKet_6"));
                simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
                simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //28-11-2019 2017132
    public synchronized static Vector getListSimpatdaOpenJalan(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " sNoId," + //id
                    " sNama," + //nama
                    " jum_tagihan," + //jumlah
                    " sKet_1," + //alamat
                    " sKet_2," + //bulan
                    " sKet_3," + //tahun
                    " sKet_4," + //pokok
                    " sKet_5," + //denda
                    " sKet_6," + //keterangan
                    " sKet_7," + //npwpd
                    " sKet_8," + //tanggal awal
                    " sKet_9," + // tanggal akhir
                    " npwpd "
                    + " FROM view_simpatda ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("sNoId"));
                simpatda.setNpwpd(rs.getString("sKet_7"));
                simpatda.setNamaSimpatda(rs.getString("sNama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("sKet_1"));
                simpatda.setBulanSimpatda(rs.getString("sKet_2"));
                simpatda.setTahunSimpatda(rs.getString("sKet_3"));
                simpatda.setPokok(rs.getString("sKet_4"));
                simpatda.setDenda(rs.getString("sKet_5"));
                simpatda.setKeterangan(rs.getString("sKet_6"));
                simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
                simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    
    
    public static Vector getListSimpatdaPhrH(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    //+ " FROM view_simpatda ";
                    // -- start -- edited by dedy 20190528 - arahkan ke table view list belum bayar
                     +" FROM view_simpatda_belum_bayar ";
             // -- end --

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //27-11-2019 2017132
    public static Vector getListSimpatdaAbtH(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    //+ " FROM view_simpatda ";
                    // -- start -- edited by dedy 20190528 - arahkan ke table view list belum bayar
                     +" FROM view_simpatda_belum_bayar ";
             // -- end --

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //27-11-2019 2017132
    public static Vector getListSimpatdaParkirH(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    //+ " FROM view_simpatda ";
                    // -- start -- edited by dedy 20190528 - arahkan ke table view list belum bayar
                     +" FROM view_simpatda_belum_bayar ";
             // -- end --

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //27-11-2019 2017132
    public static Vector getListSimpatdaReklameH(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    //+ " FROM view_simpatda ";
                    // -- start -- edited by dedy 20190528 - arahkan ke table view list belum bayar
                     +" FROM view_simpatda_belum_bayar ";
             // -- end --

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //28-11-2019 2017132
    public static Vector getListSimpatdaJalanH(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    //+ " FROM view_simpatda ";
                    // -- start -- edited by dedy 20190528 - arahkan ke table view list belum bayar
                     +" FROM view_simpatda_belum_bayar ";
             // -- end --

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    public static Vector getListSimpatdaPhrHLengkap(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    + " FROM view_simpatda_lengkap ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //28-11-2019 2017132
    public static Vector getListSimpatdaAbtHLengkap(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    + " FROM view_simpatda_lengkap ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //28-11-2019 2017132
    public static Vector getListSimpatdaParkirHLengkap(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    + " FROM view_simpatda_lengkap ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //28-11-2019 2017132
    public static Vector getListSimpatdaReklameHLengkap(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    + " FROM view_simpatda_lengkap ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //28-11-2019 2017132
    public static Vector getListSimpatdaJalanHLengkap(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    + " FROM view_simpatda_lengkap ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    public static Vector getListSimpatdaOpenPhrAuto(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " sNoId," + //id
                    " sNama," + //nama
                    " jum_tagihan," + //jumlah
                    " sKet_1," + //alamat
                    " sKet_2," + //bulan
                    " sKet_3," + //tahun
                    " sKet_4," + //pokok
                    " sKet_5," + //denda
                    " sKet_6," + //keterangan
                    " sKet_7," + //npwpd
                    " sKet_8," + //tanggal awal
                    " sKet_9," + // tanggal akhir
                    " npwpd "
                    + " FROM view_simpatda_compare ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("sNoId"));
                simpatda.setNpwpd(rs.getString("sKet_7"));
                simpatda.setNamaSimpatda(rs.getString("sNama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("sKet_1"));
                simpatda.setBulanSimpatda(rs.getString("sKet_2"));
                simpatda.setTahunSimpatda(rs.getString("sKet_3"));
                simpatda.setPokok(rs.getString("sKet_4"));
                simpatda.setDenda(rs.getString("sKet_5"));
                simpatda.setKeterangan(rs.getString("sKet_6"));
                simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
                simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    //28-11-2019 => 2017132
    public static Vector getListSimpatdaOpenAbtAuto(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " sNoId," + //id
                    " sNama," + //nama
                    " jum_tagihan," + //jumlah
                    " sKet_1," + //alamat
                    " sKet_2," + //bulan
                    " sKet_3," + //tahun
                    " sKet_4," + //pokok
                    " sKet_5," + //denda
                    " sKet_6," + //keterangan
                    " sKet_7," + //npwpd
                    " sKet_8," + //tanggal awal
                    " sKet_9," + // tanggal akhir
                    " npwpd "
                    + " FROM view_simpatda_compare ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("sNoId"));
                simpatda.setNpwpd(rs.getString("sKet_7"));
                simpatda.setNamaSimpatda(rs.getString("sNama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("sKet_1"));
                simpatda.setBulanSimpatda(rs.getString("sKet_2"));
                simpatda.setTahunSimpatda(rs.getString("sKet_3"));
                simpatda.setPokok(rs.getString("sKet_4"));
                simpatda.setDenda(rs.getString("sKet_5"));
                simpatda.setKeterangan(rs.getString("sKet_6"));
                simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
                simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    //28-11-2019 => 2017132
    public static Vector getListSimpatdaOpenParkirAuto(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " sNoId," + //id
                    " sNama," + //nama
                    " jum_tagihan," + //jumlah
                    " sKet_1," + //alamat
                    " sKet_2," + //bulan
                    " sKet_3," + //tahun
                    " sKet_4," + //pokok
                    " sKet_5," + //denda
                    " sKet_6," + //keterangan
                    " sKet_7," + //npwpd
                    " sKet_8," + //tanggal awal
                    " sKet_9," + // tanggal akhir
                    " npwpd "
                    + " FROM view_simpatda_compare ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("sNoId"));
                simpatda.setNpwpd(rs.getString("sKet_7"));
                simpatda.setNamaSimpatda(rs.getString("sNama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("sKet_1"));
                simpatda.setBulanSimpatda(rs.getString("sKet_2"));
                simpatda.setTahunSimpatda(rs.getString("sKet_3"));
                simpatda.setPokok(rs.getString("sKet_4"));
                simpatda.setDenda(rs.getString("sKet_5"));
                simpatda.setKeterangan(rs.getString("sKet_6"));
                simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
                simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //28-11-2019 => 2017132
    public static Vector getListSimpatdaOpenReklameAuto(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " sNoId," + //id
                    " sNama," + //nama
                    " jum_tagihan," + //jumlah
                    " sKet_1," + //alamat
                    " sKet_2," + //bulan
                    " sKet_3," + //tahun
                    " sKet_4," + //pokok
                    " sKet_5," + //denda
                    " sKet_6," + //keterangan
                    " sKet_7," + //npwpd
                    " sKet_8," + //tanggal awal
                    " sKet_9," + // tanggal akhir
                    " npwpd "
                    + " FROM view_simpatda_compare ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("sNoId"));
                simpatda.setNpwpd(rs.getString("sKet_7"));
                simpatda.setNamaSimpatda(rs.getString("sNama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("sKet_1"));
                simpatda.setBulanSimpatda(rs.getString("sKet_2"));
                simpatda.setTahunSimpatda(rs.getString("sKet_3"));
                simpatda.setPokok(rs.getString("sKet_4"));
                simpatda.setDenda(rs.getString("sKet_5"));
                simpatda.setKeterangan(rs.getString("sKet_6"));
                simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
                simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //28-11-2019 => 2017132
    public static Vector getListSimpatdaOpenJalanAuto(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " sNoId," + //id
                    " sNama," + //nama
                    " jum_tagihan," + //jumlah
                    " sKet_1," + //alamat
                    " sKet_2," + //bulan
                    " sKet_3," + //tahun
                    " sKet_4," + //pokok
                    " sKet_5," + //denda
                    " sKet_6," + //keterangan
                    " sKet_7," + //npwpd
                    " sKet_8," + //tanggal awal
                    " sKet_9," + // tanggal akhir
                    " npwpd "
                    + " FROM view_simpatda_compare ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("sNoId"));
                simpatda.setNpwpd(rs.getString("sKet_7"));
                simpatda.setNamaSimpatda(rs.getString("sNama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("sKet_1"));
                simpatda.setBulanSimpatda(rs.getString("sKet_2"));
                simpatda.setTahunSimpatda(rs.getString("sKet_3"));
                simpatda.setPokok(rs.getString("sKet_4"));
                simpatda.setDenda(rs.getString("sKet_5"));
                simpatda.setKeterangan(rs.getString("sKet_6"));
                simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
                simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    public static Vector getListSimpatdaPhrHAuto(String where) {
        if(DTaxIntegrationManager.running){
            return new Vector();
        }
        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    + " FROM view_simpatda_compare ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //27-11-2019 => 2017132
    public static Vector getListSimpatdaAbtHAuto(String where) {
        if(DTaxIntegrationManager.running){
            return new Vector();
        }
        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    + " FROM view_simpatda_compare ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    //28-11-2019 => 2017132
    public static Vector getListSimpatdaParkirHAuto(String where) {
        if(DTaxIntegrationManager.running){
            return new Vector();
        }
        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    + " FROM view_simpatda_compare ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //28-11-2019 => 2017132
    public static Vector getListSimpatdaReklameHAuto(String where) {
        if(DTaxIntegrationManager.running){
            return new Vector();
        }
        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    + " FROM view_simpatda_compare ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //28-11-2019 => 2017132
    public static Vector getListSimpatdaJalanHAuto(String where) {
        if(DTaxIntegrationManager.running){
            return new Vector();
        }
        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    + " FROM view_simpatda_compare ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static Vector getListSimpatdaAuto(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT ID, replace(NAMA, '''', '') AS NAMA, JUMLAH, INSTANSI, MASA_PAJAK, TAHUN_PAJAK, ALAMAT, POKOK, DENDA, ID_KEY, NO_SPTPD  FROM VIEW_SIMPATDA_COMPARE ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                try {
                    simpatda.setId(rs.getString("ID"));
                    simpatda.setNpwpd(rs.getString("ID"));
                    simpatda.setNamaSimpatda(rs.getString("NAMA"));
                    simpatda.setJumlahPajakSimpatda(rs.getString("JUMLAH"));
                    simpatda.setInstansi(rs.getString("INSTANSI"));
                    simpatda.setAlamat(rs.getString("ALAMAT"));
                    simpatda.setBulanSimpatda(rs.getString("MASA_PAJAK"));
                    simpatda.setTahunSimpatda(rs.getString("TAHUN_PAJAK"));
                    simpatda.setPokok(rs.getString("POKOK"));
                    simpatda.setDenda(rs.getString("DENDA"));
                    simpatda.setNoSspdSimpatda("NO_SPTPD");
                    simpatda.setKeterangan(rs.getString("ID_KEY"));

                    result.add(simpatda);
                } catch (Exception ex) {

                }

            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    //GET TAGIHAN ABT 200120 2017321
    public static Vector getTagihanAbt(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT*FROM `view_simpatda_belum_bayar_abt`";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String,String> simpatda = new HashMap<String,String>();
                try {
                    simpatda.put("no_tagihan",rs.getString("no_tagihan"));
                    simpatda.put("nama",rs.getString("nama"));
                    simpatda.put("jum_tagihan",rs.getString("jum_tagihan"));
                    simpatda.put("kd_instansi",rs.getString("kd_instansi"));
                    simpatda.put("npwpd",rs.getString("npwpd"));
                    simpatda.put("pajak_usaha",rs.getString("pajak_usaha"));
                    simpatda.put("tahun",rs.getString("tahun"));
                    simpatda.put("bulan",rs.getString("bulan"));
                    simpatda.put("nama_pemilik",rs.getString("nama_pemilik"));
                    simpatda.put("alamat",rs.getString("alamat"));
                    simpatda.put("pokok",rs.getString("pokok"));
                    simpatda.put("denda",rs.getString("denda"));
                    simpatda.put("keterangan",rs.getString("keterangan"));
                    
                    result.add(simpatda);
                } catch (Exception ex) {

                }
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    //GET TAGIHAN Parkir 200120 2017321
    public static Vector getTagihanParkir(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT*FROM `view_simpatda_belum_bayar_parkir`";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String,String> simpatda = new HashMap<String,String>();
                try {
                    simpatda.put("no_tagihan",rs.getString("no_tagihan"));
                    simpatda.put("nama",rs.getString("nama"));
                    simpatda.put("jum_tagihan",rs.getString("jum_tagihan"));
                    simpatda.put("kode_instansi",rs.getString("kode_instansi"));
                    simpatda.put("npwpd",rs.getString("npwpd"));
                    simpatda.put("jenis_usaha",rs.getString("jenis_usaha"));
                    simpatda.put("alamat",rs.getString("alamat"));
                    simpatda.put("tahun",rs.getString("tahun"));
                    simpatda.put("bulan",rs.getString("bulan"));
                    simpatda.put("jatuh_tempo",rs.getString("jatuh_tempo"));
                    simpatda.put("tagihan_pajak",rs.getString("tagihan_pajak"));
                    simpatda.put("tagihan_admin",rs.getString("tagihan_admin"));
                    simpatda.put("tagihan_denda",rs.getString("tagihan_denda"));
                    simpatda.put("waktu",rs.getString("waktu"));
                    simpatda.put("keterangan",rs.getString("keterangan"));
                    result.add(simpatda);
                } catch (Exception ex) {

                }
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    //GET TAGIHAN Parkir 200120 2017321
    public static Vector getTagihanReklameOld(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT*FROM `view_simpatda_belum_bayar_reklame`";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String,String> simpatda = new HashMap<String,String>();
                try {
                    simpatda.put("no_tagihan",rs.getString("no_tagihan"));
                    simpatda.put("nama",rs.getString("nama"));
                    simpatda.put("npwpd",rs.getString("npwpd"));
                    simpatda.put("jumlah_tagihan",rs.getString("jumlah_tagihan"));
                    simpatda.put("kode_instansi",rs.getString("kode_instansi"));
                    simpatda.put("lokasi_rek",rs.getString("lokasi_rek"));
                    simpatda.put("jenis_reklame",rs.getString("jenis_reklame"));
                    simpatda.put("luas_reklame",rs.getString("luas_reklame"));
                    simpatda.put("sisi",rs.getString("sisi"));
                    simpatda.put("jumlah",rs.getString("jumlah"));
                    simpatda.put("tanggal_mulai",rs.getString("tanggal_mulai"));
                    simpatda.put("tanggal_selesai",rs.getString("tanggal_selesai"));
                    simpatda.put("namaPemohon",rs.getString("namaPemohon"));
                    simpatda.put("alamatPemohon",rs.getString("alamatPemohon"));
                    simpatda.put("tanggalDaftar",rs.getString("tanggalDaftar"));
                    simpatda.put("tanggalPenetapan",rs.getString("tanggalPenetapan"));
                    simpatda.put("jenis_permohonan",rs.getString("jenis_permohonan"));
                    simpatda.put("pokok",rs.getString("pokok"));
                    simpatda.put("denda",rs.getString("denda"));
                    simpatda.put("keterangan",rs.getString("keterangan"));
                    result.add(simpatda);
                } catch (Exception ex) {

                }
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    /**
     * get tagihan reklame
     * @param where
     * @return 
     */
    public static Vector getTagihanReklame(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql =   "SELECT\n" +
                    "no_tagihan,\n" +
                    "nama,\n" +
                    "npwpd,\n" +
                    "jumlah_tagihan,\n" +
                    "kode_instansi,\n" +
                    "lokasi_rek,\n" +
                    "jenis_reklame,\n" +
                    "luas_reklame,\n" +
                    "sisi,\n" +
                    "jumlah,\n" +
                    "tanggal_mulai,\n" +
                    "tanggal_selesai,\n" +
                    "namaPemohon,\n" +
                    "alamatPemohon,\n" +
                    "tanggalDaftar,\n" +
                    "tanggalPenetapan,\n" +
                    "tanggal_input,\n" +
                    "jenis_permohonan,\n" +
                    "pokok,\n" +
                    "denda,\n" +
                    "keterangan,\n" +
                    "tahun,\n" +
                    "bulan,\n" +
                    "tglubah\n"+
                    "FROM\n" +
                    "(\n" +
                    "SELECT\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` AS no_tagihan,\n" +
                    "nb.`NAMA_BADAN` AS nama,\n" +
                    "nb.`NPWPD` AS npwpd,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` AS jumlah_tagihan,\n" +
                    "'REKLAME_TABANAN' AS kode_instansi,\n" +
                    "detail.`LOKASI_PEMASANGAN` AS lokasi_rek,\n" +
                    "rekkat.`NAMA` AS jenis_reklame,\n" +
                    "CONCAT(detail.`PANJANG`,'x',detail.`LEBAR`) AS luas_reklame,\n" +
                    "detail.`SISI` AS sisi,\n" +
                    "SUM(detail.`JUMLAH`) AS jumlah,\n" +
                    "main.`TANGGAL_MULAI_IJIN` AS tanggal_mulai,\n" +
                    "main.`TANGGAL_SELESAI_IJIN` AS tanggal_selesai,\n" +
                    "main.`NAMA_PEMOHON` AS namaPemohon,\n" +
                    "main.`ALAMAT_PEMOHON`  AS alamatPemohon,\n" +
                    "main.`REG_DATE` AS tanggalDaftar,\n" +
                    "main.`REG_DATE` AS tanggalPenetapan,\n" +
                    "main.`REG_DATE` AS tanggal_input,\n" +
                    "permo.`JENIS_PERMOHONAN` AS jenis_permohonan,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` AS pokok,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"` AS denda,\n" +
                    "IF((tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"` = ''),'-',`tgh`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"`) AS keterangan,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` AS tahun,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` AS bulan,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_UBAH]+"` AS tglubah\n" +
                    "FROM\n" +
                    "`"+PstESPTPD.TBL_ESPTPD+"` tgh\n" +
                    " INNER JOIN `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"` main\n" +
                    "  ON main.`KODE_SKPD` = tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n" +
                    " INNER JOIN `"+PstReklameSkpdDetail.TBL_REKLAME_SKPD_DETAIL+"` detail\n" +
                    "  ON main.`SKPD_MAIN_ID` = `detail`.`SKPD_MAIN_ID`\n" +
                    " INNER JOIN `"+PstNamaBadan.TBL_NAMABADAN+"` nb\n" +
                    "  ON nb.`BADAN_ID` = `main`.`BADAN_ID`\n" +
                    " INNER JOIN `"+PstReklameKategori.TBL_REKLAME_KATEGORI+"` rekkat\n" +
                    "  ON `rekkat`.`ID_KATEGORI` = `main`.`ID_KATEGORI`\n" +
                    " INNER JOIN "+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+" permo\n" +
                    "  ON permo.`ID_PERMOHONAN` = main.`JENIS_PERMOHONAN`\n" +
                    " GROUP BY tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n" +
                    " \n" +
                    "UNION\n" +
                    "\n" +
                    "SELECT\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` AS no_tagihan,\n" +
                    "nb.`NAMA_BADAN` AS nama,\n" +
                    "nb.`NPWPD` AS npwpd,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` AS jumlah_tagihan,\n" +
                    "'REKLAME_TABANAN' AS kode_instansi,\n" +
                    "detail.`LOKASI_PEMASANGAN` AS lokasi_rek,\n" +
                    "rekkat.`NAMA` AS jenis_reklame,\n" +
                    "CONCAT(detail.`PANJANG`,'x',detail.`LEBAR`) AS luas_reklame,\n" +
                    "detail.`SISI` AS sisi,\n" +
                    "SUM(detail.`JUMLAH`) AS jumlah,\n" +
                    "main.`TANGGAL_MULAI_IJIN` AS tanggal_mulai,\n" +
                    "main.`TANGGAL_SELESAI_IJIN` AS tanggal_selesai,\n" +
                    "main.`NAMA_PEMOHON` AS namaPemohon,\n" +
                    "main.`ALAMAT_PEMOHON`  AS alamatPemohon,\n" +
                    "main.`REG_DATE` AS tanggalDaftar,\n" +
                    "main.`REG_DATE` AS tanggalPenetapan,\n" +
                    "main.`REG_DATE` AS tanggal_input,\n" +
                    "permo.`JENIS_PERMOHONAN` AS jenis_permohonan,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` AS pokok,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"` AS denda,\n" +
                    "IF((tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"` = ''),'-',`tgh`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"`) AS keterangan,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` AS tahun,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` AS bulan,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_UBAH]+"` AS tglubah\n" +
                    "FROM\n" +
                    "`"+PstESPTPD.TBL_ESPTPD+"` tgh\n" +
                    " INNER JOIN `reklame_denda` denda\n" +
                    "  ON denda.`KODE_SKPD_DENDA` = tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n" +
                    " INNER JOIN `reklame_skpd_main` main\n" +
                    "  ON main.`SKPD_MAIN_ID` = denda.`SKPD_MAIN_ID`\n" +
                    " INNER JOIN `reklame_skpd_detail` detail\n" +
                    "  ON main.`SKPD_MAIN_ID` = `detail`.`SKPD_MAIN_ID`\n" +
                    " INNER JOIN `view_nama_badan` nb\n" +
                    "  ON nb.`BADAN_ID` = `main`.`BADAN_ID`\n" +
                    " INNER JOIN `reklame_kategori` rekkat\n" +
                    "  ON `rekkat`.`ID_KATEGORI` = `main`.`ID_KATEGORI`\n" +
                    " INNER JOIN reklame_permohonan permo\n" +
                    "  ON permo.`ID_PERMOHONAN` = main.`JENIS_PERMOHONAN`\n" +
                    " GROUP BY tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n" +
                    " \n" +
                    " UNION\n" +
                    " \n" +
                    " SELECT\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"` AS no_tagihan,\n" +
                    "nb.`NAMA_BADAN` AS nama,\n" +
                    "nb.`NPWPD` AS npwpd,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` AS jumlah_tagihan,\n" +
                    "'REKLAME_TABANAN' AS kode_instansi,\n" +
                    "detail.`LOKASI_PEMASANGAN` AS lokasi_rek,\n" +
                    "rekkat.`NAMA` AS jenis_reklame,\n" +
                    "CONCAT(detail.`PANJANG`,'x',detail.`LEBAR`) AS luas_reklame,\n" +
                    "detail.`SISI` AS sisi,\n" +
                    "SUM(detail.`JUMLAH`) AS jumlah,\n" +
                    "main.`TANGGAL_MULAI_IJIN` AS tanggal_mulai,\n" +
                    "main.`TANGGAL_SELESAI_IJIN` AS tanggal_selesai,\n" +
                    "main.`NAMA_PEMOHON` AS namaPemohon,\n" +
                    "main.`ALAMAT_PEMOHON`  AS alamatPemohon,\n" +
                    "main.`REG_DATE` AS tanggalDaftar,\n" +
                    "main.`REG_DATE` AS tanggalPenetapan,\n" +
                    "main.`REG_DATE` AS tanggal_input,\n" +
                    "permo.`JENIS_PERMOHONAN` AS jenis_permohonan,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_HARUS_DIBAYAR]+"` AS pokok,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_DENDA]+"` AS denda,\n" +
                    "IF((tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"` = ''),'-',`tgh`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KETERANGAN]+"`) AS keterangan,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"` AS tahun,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"` AS bulan,\n" +
                    "tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TGL_UBAH]+"` AS tglubah\n" +
                    "FROM\n" +
                    "`"+PstESPTPD.TBL_ESPTPD+"` tgh\n" +
                    " INNER JOIN `reklame_jbb` jbb\n" +
                    "  ON jbb.`KODE_SKPD` = tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n" +
                    " INNER JOIN `reklame_skpd_main` main\n" +
                    "  ON main.`SKPD_MAIN_ID` = jbb.`SKPD_MAIN_ID`\n" +
                    " INNER JOIN `reklame_skpd_detail` detail\n" +
                    "  ON main.`SKPD_MAIN_ID` = `detail`.`SKPD_MAIN_ID`\n" +
                    " INNER JOIN `view_nama_badan` nb\n" +
                    "  ON nb.`BADAN_ID` = `main`.`BADAN_ID`\n" +
                    " INNER JOIN `reklame_kategori` rekkat\n" +
                    "  ON `rekkat`.`ID_KATEGORI` = `main`.`ID_KATEGORI`\n" +
                    " INNER JOIN reklame_permohonan permo\n" +
                    "  ON permo.`ID_PERMOHONAN` = main.`JENIS_PERMOHONAN`\n" +
                    " GROUP BY tgh.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n" +
                    " ) AS view_e_sptpd WHERE pokok != 0";

            if (!where.equals("")) {
                sql = sql + where;
            }
            
            //add by 2017-132 agar tagihan terbaru duluan
            sql += " ORDER BY no_tagihan DESC";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String,String> simpatda = new HashMap<String,String>();
                try {
                    simpatda.put("no_tagihan",rs.getString("no_tagihan"));
                    simpatda.put("nama",rs.getString("nama"));
                    simpatda.put("npwpd",rs.getString("npwpd"));
                    simpatda.put("jumlah_tagihan",rs.getString("jumlah_tagihan"));
                    simpatda.put("kode_instansi",rs.getString("kode_instansi"));
                    simpatda.put("lokasi_rek",rs.getString("lokasi_rek"));
                    simpatda.put("jenis_reklame",rs.getString("jenis_reklame"));
                    simpatda.put("luas_reklame",rs.getString("luas_reklame"));
                    simpatda.put("sisi",rs.getString("sisi"));
                    simpatda.put("jumlah",rs.getString("jumlah"));
                    simpatda.put("tanggal_mulai",rs.getString("tanggal_mulai"));
                    simpatda.put("tanggal_selesai",rs.getString("tanggal_selesai"));
                    simpatda.put("namaPemohon",rs.getString("namaPemohon"));
                    simpatda.put("alamatPemohon",rs.getString("alamatPemohon"));
                    simpatda.put("tanggalDaftar",rs.getString("tanggalDaftar"));
                    simpatda.put("tanggalPenetapan",rs.getString("tanggalPenetapan"));
                    simpatda.put("jenis_permohonan",rs.getString("jenis_permohonan"));
                    simpatda.put("pokok",rs.getString("pokok"));
                    simpatda.put("denda",rs.getString("denda"));
                    simpatda.put("keterangan",rs.getString("keterangan"));
                    result.add(simpatda);
                } catch (Exception ex) {

                }
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    //GET TAGIHAN Jalan 200120 2017321
    public static Vector getTagihanJalan(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT*FROM `view_simpatda_belum_bayar_penjalan`";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String,String> simpatda = new HashMap<String,String>();
                try {
                    simpatda.put("kode_pembayaran",rs.getString("kode_pembayaran"));
                    simpatda.put("nama",rs.getString("nama"));
                    simpatda.put("jumlah_tagihan",rs.getString("jumlah_tagihan"));
                    simpatda.put("kode_instansi",rs.getString("kode_instansi"));
                    simpatda.put("npwpd",rs.getString("npwpd"));
                    simpatda.put("jenis_usaha",rs.getString("jenis_usaha"));
                    simpatda.put("tahun",rs.getString("tahun"));
                    simpatda.put("bulan",rs.getString("bulan"));
                    simpatda.put("jatuh_tempo",rs.getString("jatuh_tempo"));
                    simpatda.put("alamat",rs.getString("alamat"));
                    simpatda.put("tagihan_pajak",rs.getString("tagihan_pajak"));
                    simpatda.put("tagihan_denda",rs.getString("tagihan_denda"));
                    simpatda.put("tagihan_admin",rs.getString("tagihan_admin"));
                    simpatda.put("keterangan",rs.getString("keterangan"));
                    simpatda.put("waktu",rs.getString("waktu"));
                    
                    result.add(simpatda);
                } catch (Exception ex) {

                }
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static Vector getListSimpatdaThread(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT ID, replace(NAMA, '''', '') AS NAMA, JUMLAH, INSTANSI, MASA_PAJAK, TAHUN_PAJAK, ALAMAT, POKOK, DENDA, ID_KEY, NO_SPTPD FROM VIEW_SIMPATDA ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();
                if (!DTaxManagerPhr.running) {
                    return new Vector();
                }
                simpatda.setId(rs.getString("ID"));
                simpatda.setNpwpd(rs.getString("ID"));
                simpatda.setNamaSimpatda(rs.getString("NAMA"));
                simpatda.setJumlahPajakSimpatda(rs.getString("JUMLAH"));
                simpatda.setInstansi(rs.getString("INSTANSI"));
                simpatda.setAlamat(rs.getString("ALAMAT"));
                simpatda.setBulanSimpatda(rs.getString("MASA_PAJAK"));
                simpatda.setTahunSimpatda(rs.getString("TAHUN_PAJAK"));
                simpatda.setPokok(rs.getString("POKOK"));
                simpatda.setDenda(rs.getString("DENDA"));
                simpatda.setNoSspdSimpatda("NO_SPTPD");
                simpatda.setKeterangan(rs.getString("ID_KEY"));

                result.add(simpatda);
                DTaxManagerPhr.countQuery = DTaxManagerPhr.countQuery + 1;
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    public static Vector getListSimpatdaThreadOpenPhr(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " sNoId," + //id
                    " sNama," + //nama
                    " jum_tagihan," + //jumlah
                    " sKet_1," + //alamat
                    " sKet_2," + //bulan
                    " sKet_3," + //tahun
                    " sKet_4," + //pokok
                    " sKet_5," + //denda
                    " sKet_6," + //keterangan
                    " sKet_7," + //npwpd
                    " sKet_8," + //tanggal awal
                    " sKet_9," + // tanggal akhir
                    " npwpd "
                    + " FROM view_simpatda";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();

                simpatda.setId(rs.getString("sNoId"));
                simpatda.setNpwpd(rs.getString("sKet_7"));
                simpatda.setNamaSimpatda(rs.getString("sNama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("sKet_1"));
                simpatda.setBulanSimpatda(rs.getString("sKet_2"));
                simpatda.setTahunSimpatda(rs.getString("sKet_3"));
                simpatda.setPokok(rs.getString("sKet_4"));
                simpatda.setDenda(rs.getString("sKet_5"));
                simpatda.setKeterangan(rs.getString("sKet_6"));
                simpatda.setTanggalAwal(Formater.formatDate(rs.getDate("sKet_8"), "yyyy-MM-dd"));
                simpatda.setTanggalAkhir(Formater.formatDate(rs.getDate("sKet_9"), "yyyy-MM-dd"));
                result.add(simpatda);
                DTaxManagerPhr.countQuery = DTaxManagerPhr.countQuery + 1;
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    public static Vector getListSimpatdaThreadPhrH(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {
             sql = "SELECT sUser," +
                    " sPassword," +
                    " sInstansi," +
                    " kode_id," + //id
                    " nama," + //nama
                    " jumlah," + //jumlah
                    " alamat," + //alamat
                    " bulan," + //bulan
                    " tahun," + //tahun
                    " tagihan_pajak," + //pokok
                    " tagihan_denda," + //denda
                    " tagihan_admin, "+//tagihan admin
                    " npwpd_search," + //npwpd
                    " waktu," + //tanggal awal
                    " jenis_usaha," + // tanggal akhir
                    " npwpd, jatuh_tempo "
                    //+ " FROM view_simpatda ";
                     // -- start -- edited by dedy 20190528 - arahkan ke table view list belum bayar
                     +" FROM view_simpatda_belum_bayar ";
             // -- end --

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();
                simpatda.setId(rs.getString("kode_id"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah"));
                simpatda.setInstansi(rs.getString("sInstansi"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setKeterangan("-");
                result.add(simpatda);
                DTaxManagerPhr.countQuery = DTaxManagerPhr.countQuery + 1;
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
	
    public static Vector getListSimpatdaThreadABT(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {
            //edit by 20171321
             sql = "SELECT * FROM view_simpatda_belum_bayar_abt ";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();
                simpatda.setId(rs.getString("no_tagihan"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("kd_instansi"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setJenisUsaha(rs.getString("pajak_usaha"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setNamaPemilik(rs.getString("nama_pemilik"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setPokok(rs.getString("pokok"));
                simpatda.setDenda(rs.getString("denda"));
                simpatda.setKeterangan(rs.getString("keterangan"));
                result.add(simpatda);
                DTaxManagerAbt.countQuery = DTaxManagerAbt.countQuery + 1;
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    public static Vector getListSimpatdaThreadParkir(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {
             sql = "SELECT * FROM view_simpatda_belum_bayar_parkir ";
             // -- end --

            if (!where.equals("")) {
                sql = sql + " where "+where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();
                simpatda.setId(rs.getString("no_tagihan"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jum_tagihan"));
                simpatda.setInstansi(rs.getString("kode_instansi"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setKeterangan(rs.getString("keterangan"));
                result.add(simpatda);
                DTaxManagerParkir.countQuery = DTaxManagerParkir.countQuery + 1;
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    public static Vector getListSimpatdaThreadReklame(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {
             sql = "SELECT * FROM view_simpatda_belum_bayar_reklame ";
             // -- end --

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();
                simpatda.setId(rs.getString("no_tagihan"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah_tagihan"));
                simpatda.setInstansi(rs.getString("kode_instansi"));
                simpatda.setLokasiReklame(rs.getString("lokasi_rek"));
                simpatda.setJenisUsaha(rs.getString("jenis_reklame"));
                simpatda.setLuasReklame(rs.getString("luas_reklame"));
                simpatda.setSisiReklame(rs.getString("sisi"));
                simpatda.setJumlahReklame(rs.getString("jumlah"));
                simpatda.setTanggalMulai(rs.getString("tanggal_mulai"));
                simpatda.setTanggalSelesai(rs.getString("tanggal_selesai"));
                simpatda.setNamaPemilik(rs.getString("namaPemohon"));
                simpatda.setAlamat(rs.getString("alamatPemohon"));
                simpatda.setTanggalDaftar(rs.getString("tanggalDaftar"));
                simpatda.setTanggalPenetapan(rs.getString("tanggalPenetapan"));
                simpatda.setStatsuReklame(rs.getString("jenis_permohonan"));
                simpatda.setPokok(rs.getString("pokok"));
                simpatda.setDenda(rs.getString("denda"));
                simpatda.setKeterangan(rs.getString("keterangan"));
                result.add(simpatda);
                DTaxManagerReklame.countQuery = DTaxManagerReklame.countQuery + 1;
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    public static Vector getListSimpatdaThreadJalan(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {
             sql = "SELECT*FROM view_simpatda_belum_bayar_penjalan ";
             // -- end --

            if (!where.equals("")) {
                sql = sql + " where "+where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Simpatda simpatda = new Simpatda();
                simpatda.setId(rs.getString("kode_pembayaran"));
                simpatda.setNamaSimpatda(rs.getString("nama"));
                simpatda.setJumlahPajakSimpatda(rs.getString("jumlah_tagihan"));
                simpatda.setInstansi(rs.getString("kode_instansi"));
                simpatda.setNpwpd(rs.getString("npwpd"));
                simpatda.setJenisUsaha(rs.getString("jenis_usaha"));
                simpatda.setAlamat(rs.getString("alamat"));
                simpatda.setTahunSimpatda(rs.getString("tahun"));
                simpatda.setBulanSimpatda(rs.getString("bulan"));
                simpatda.setJatuhTempo(Formater.formatDate(rs.getDate("jatuh_tempo"), "yyyy-MM-dd"));
                simpatda.setPokok(rs.getString("tagihan_pajak"));
                simpatda.setTagihanAdmin(rs.getString("tagihan_admin"));
                simpatda.setDenda(rs.getString("tagihan_denda"));
                simpatda.setWaktu(Formater.formatDate(rs.getDate("waktu"), "yyyy-MM-dd hh:mm:ss"));
                simpatda.setKeterangan(rs.getString("keterangan"));
                result.add(simpatda);
                DTaxManagerJalan.countQuery = DTaxManagerJalan.countQuery + 1;
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
	
	public static Vector getListBphtbThread(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT * FROM VIEW_BPHTB";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                BphtbIprotax bphtbIprotax = new BphtbIprotax();
                if (!DTaxManagerBphtb.running) {
                    return new Vector();
                }
                bphtbIprotax.setNoId(rs.getString("NO_ID"));
                bphtbIprotax.setNama(rs.getString("NAMA"));
                bphtbIprotax.setJumTagihan(rs.getString("JUM_TAGIHAN"));
                bphtbIprotax.setsNoId(rs.getString("SNOID"));
                bphtbIprotax.setPpat(rs.getString("PPAT"));

                result.add(bphtbIprotax);
                DTaxManagerBphtb.countQuery = DTaxManagerBphtb.countQuery + 1;
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
    
    

    public static Vector getListPBB(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT * FROM VIEW_PBB";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {

                Pbb pbb = new Pbb();

                pbb.setId(rs.getString("NOP"));
                pbb.setNpwpd(rs.getString("NPWPD"));//3//sNoId
                pbb.setNama(rs.getString("NAMA"));//4//sNama
                pbb.setInstansi(rs.getString("INSTANSI"));
                pbb.setJumlahTagihan(rs.getString("JUMLAH_TAGIHAN"));//5 jum_tagihan
                pbb.setAlamat(rs.getString("ALAMAT_WP"));//sKet_2//Alamat
                pbb.setLetakObjectPajak(rs.getString("LETAK"));//Letak Objek Pajak
                pbb.setTahun(rs.getString("TAHUN"));//tahun//10
                pbb.setTglJatuhTempo(rs.getString("JATUH_TEMPO"));//11//jatuh tempo

                String sLuasBumiSppt = rs.getString("LUAS_BUMI_SPPT");
                double luasBumiSppt = Double.valueOf(sLuasBumiSppt);
                pbb.setLuasBumi(Formater.formatNumber(luasBumiSppt, "#,###,##0"));//12//luas bangunan

                String sLuasBgnSppt = rs.getString("LUAS_BNG_SPPT");
                double luasBgnSppt = Double.valueOf(sLuasBgnSppt);
                pbb.setLuasBangunan(Formater.formatNumber(luasBgnSppt, "#,###,##0"));//13

                String sNjopBumi = rs.getString("NJOP_BUMI_SPPT");
                double NjopBumi = Double.valueOf(sNjopBumi);
                pbb.setnJOPBumi(Formater.formatNumber(NjopBumi, "#,###,##0"));//14

                String sNjopBgn = rs.getString("NJOP_BNG_SPPT");
                double NjopBgn = Double.valueOf(sNjopBgn);
                pbb.setnJOPBangunan(Formater.formatNumber(NjopBgn, "#,###,##0"));

                String snJOPTKP = rs.getString("NJOPTKP_SPPT");
                double nJOPTKP = Double.valueOf(snJOPTKP);
                pbb.setnJOPTKP(Formater.formatNumber(nJOPTKP, "#,###,##0"));//NJOPTKP_SPPT

                pbb.setDenda(rs.getString("DENDA"));
                pbb.setPokok(rs.getString("POKOK"));
                if (AppSetting.USERNAME_PBB.equals("PBB_BANGLI")) {
                    pbb.setNjkpSppt(rs.getDouble("NJKP_SPPT"));
                    pbb.setTarifSppt(rs.getDouble("TARIF_SPPT"));
                } else {
                    pbb.setFormula("(NJOP Bumi + NJOP Bangunan - NJOPTKP) X 0,1 Persen + Denda");
                }

                pbb.setTerbilang("");

                result.add(pbb);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static Vector getListPBBIprotax(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT * FROM VIEW_PBB";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {

                Pbb pbb = new Pbb();

                pbb.setId(rs.getString("NOP"));
                pbb.setNpwpd(rs.getString("NPWPD"));//3//sNoId
                pbb.setNama(rs.getString("NAMA"));//4//sNama
                pbb.setInstansi(rs.getString("INSTANSI"));
                pbb.setJumlahTagihan(rs.getString("JUMLAH_TAGIHAN"));//5 jum_tagihan
                pbb.setAlamat(rs.getString("ALAMAT_WP"));//sKet_2//Alamat
                pbb.setLetakObjectPajak(rs.getString("LETAK"));//Letak Objek Pajak
                pbb.setTahun(rs.getString("TAHUN"));//tahun//10
                pbb.setTglJatuhTempo(rs.getString("JATUH_TEMPO"));//11//jatuh tempo

                String sLuasBumiSppt = rs.getString("LUAS_BUMI_SPPT");
                double luasBumiSppt = Double.valueOf(sLuasBumiSppt);
                pbb.setLuasBumi(Formater.formatNumber(luasBumiSppt, "#,###,##0"));//12//luas bangunan
                pbb.setDluasBumi(luasBumiSppt);

                String sLuasBgnSppt = rs.getString("LUAS_BNG_SPPT");
                double luasBgnSppt = Double.valueOf(sLuasBgnSppt);
                pbb.setLuasBangunan(Formater.formatNumber(luasBgnSppt, "#,###,##0"));//13
                pbb.setDluasBangunan(luasBgnSppt);

                String sNjopBumi = rs.getString("NJOP_BUMI_SPPT");
                double NjopBumi = Double.valueOf(sNjopBumi);
                pbb.setnJOPBumi(Formater.formatNumber(NjopBumi, "#,###,##0"));//14
                pbb.setDnJOPBumi(NjopBumi);

                String sNjopBgn = rs.getString("NJOP_BNG_SPPT");
                double NjopBgn = Double.valueOf(sNjopBgn);
                pbb.setnJOPBangunan(Formater.formatNumber(NjopBgn, "#,###,##0"));
                pbb.setDnJOPBangunan(NjopBgn);

                String snJOPTKP = rs.getString("NJOPTKP_SPPT");
                double nJOPTKP = Double.valueOf(snJOPTKP);
                pbb.setnJOPTKP(Formater.formatNumber(nJOPTKP, "#,###,##0"));//NJOPTKP_SPPT
                pbb.setDnJOPTKP(nJOPTKP);

                pbb.setDenda(rs.getString("DENDA"));
                pbb.setPokok(rs.getString("POKOK"));
                if (AppSetting.USERNAME_PBB.equals("PBB_JEMBRANA")) {
                    pbb.setNjkpSppt(rs.getDouble("NJKP_SPPT"));
                    pbb.setTarifSppt(rs.getDouble("TARIF_SPPT"));
                } else {
                    pbb.setFormula("(NJOP Bumi + NJOP Bangunan - NJOPTKP) X 0,1 Persen + Denda");
                }

                pbb.setTerbilang("");

                result.add(pbb);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static Vector getListPBBThread(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT * FROM VIEW_PBB";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);

            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {

                Pbb pbb = new Pbb();

                if (!DTaxManagerPbb.running) {
                    return new Vector();
                }

                pbb.setId(rs.getString("NOP"));
                pbb.setNpwpd(rs.getString("NPWPD"));//3//sNoId
                pbb.setNama(rs.getString("NAMA"));//4//sNama
                pbb.setInstansi(rs.getString("INSTANSI"));
                pbb.setJumlahTagihan(rs.getString("JUMLAH_TAGIHAN"));//5 jum_tagihan
                pbb.setAlamat(rs.getString("ALAMAT_WP"));//sKet_2//Alamat
                pbb.setLetakObjectPajak(rs.getString("LETAK"));//Letak Objek Pajak
                pbb.setTahun(rs.getString("TAHUN"));//tahun//10
                pbb.setTglJatuhTempo(rs.getString("JATUH_TEMPO"));//11//jatuh tempo
                pbb.setLuasBumi(rs.getString("LUAS_BUMI_SPPT"));//12//luas bangunan
                pbb.setLuasBangunan(rs.getString("LUAS_BNG_SPPT"));//13
                pbb.setnJOPBumi(rs.getString("NJOP_BUMI_SPPT"));//14
                pbb.setnJOPBangunan(rs.getString("NJOP_BNG_SPPT"));
                pbb.setnJOPTKP(rs.getString("NJOPTKP_SPPT"));//NJOPTKP_SPPT
                pbb.setDenda(rs.getString("DENDA"));
                pbb.setPokok(rs.getString("POKOK"));
                pbb.setFormula("(NJOP Bumi + NJOP Bangunan - NJOPTKP) X 0,1 Persen + Denda");

                pbb.setTerbilang("");

                result.add(pbb);

                DTaxManagerPbb.countQuery = DTaxManagerPbb.countQuery + 1;
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static Vector getListPBBThreadIProtax(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT * FROM VIEW_PBB";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);

            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {

                Pbb pbb = new Pbb();

                if (!DTaxManagerPbb.running) {
                    return new Vector();
                }

                pbb.setId(rs.getString("NOP"));
                pbb.setNpwpd(rs.getString("NPWPD"));//3//sNoId
                pbb.setNama(rs.getString("NAMA"));//4//sNama
                pbb.setInstansi(rs.getString("INSTANSI"));
                pbb.setJumlahTagihan(rs.getString("JUMLAH_TAGIHAN"));//5 jum_tagihan
                pbb.setAlamat(rs.getString("ALAMAT_WP"));//sKet_2//Alamat
                pbb.setLetakObjectPajak(rs.getString("LETAK"));//Letak Objek Pajak
                pbb.setTahun(rs.getString("TAHUN"));//tahun//10
                pbb.setTglJatuhTempo(rs.getString("JATUH_TEMPO"));//11//jatuh tempo

//                pbb.setLuasBumi(rs.getString("LUAS_BUMI_SPPT"));//12//luas bangunan
//                pbb.setLuasBangunan(rs.getString("LUAS_BNG_SPPT"));//13
//                pbb.setnJOPBumi(rs.getString("NJOP_BUMI_SPPT"));//14
//                pbb.setnJOPBangunan(rs.getString("NJOP_BNG_SPPT"));
//                pbb.setnJOPTKP(rs.getString("NJOPTKP_SPPT"));//NJOPTKP_SPPT
                String sLuasBumiSppt = rs.getString("LUAS_BUMI_SPPT");
                double luasBumiSppt = Double.valueOf(sLuasBumiSppt);
                pbb.setLuasBumi(Formater.formatNumber(luasBumiSppt, "#,###,##0"));//12//luas bangunan

                String sLuasBgnSppt = rs.getString("LUAS_BNG_SPPT");
                double luasBgnSppt = Double.valueOf(sLuasBgnSppt);
                pbb.setLuasBangunan(Formater.formatNumber(luasBgnSppt, "#,###,##0"));//13

                String sNjopBumi = rs.getString("NJOP_BUMI_SPPT");
                double NjopBumi = Double.valueOf(sNjopBumi);
                pbb.setnJOPBumi(Formater.formatNumber(NjopBumi, "#,###,##0"));//14

                String sNjopBgn = rs.getString("NJOP_BNG_SPPT");
                double NjopBgn = Double.valueOf(sNjopBgn);
                pbb.setnJOPBangunan(Formater.formatNumber(NjopBgn, "#,###,##0"));

                String snJOPTKP = rs.getString("NJOPTKP_SPPT");
                double nJOPTKP = Double.valueOf(snJOPTKP);
                pbb.setnJOPTKP(Formater.formatNumber(nJOPTKP, "#,###,##0"));//NJOPTKP_SPPT

                pbb.setDenda(rs.getString("DENDA"));
                pbb.setPokok(rs.getString("POKOK"));
                pbb.setFormula("(NJOP Bumi + NJOP Bangunan - NJOPTKP) X 0,1 Persen + Denda");
                pbb.setTerbilang("");

                //proses perhitungan jumlah tagihan dan denda
                double totPambayaran = SessPbbIprotax.PerhitunganPbbYangHarusDibayar(pbb.getId(), pbb.getTahun(), pbb.getJumlahTagihan());
                /*count denda adm sppt*/
                double denda = SessPbbIprotax.PerhitunganDenda(pbb.getId(), pbb.getTahun(), pbb.getTglJatuhTempo(), pbb.getJumlahTagihan(),totPambayaran);
                /*total yang harus dibayarkan*/
                double ygHarusDibayar = totPambayaran + denda;
                try {
                    pbb.setJumlahTagihan(String.valueOf(ygHarusDibayar));
                } catch (Exception ex) {
                }
                try {
                    // pbb.setDenda(String.valueOf(denda));
                    pbb.setDenda(Formater.formatNumber(denda, "#,###,##0"));
                } catch (Exception ex) {
                }

                pbb.setFormula("(" + pbb.getnJOPBumi() + " + " + pbb.getnJOPBangunan() + " - " + pbb.getnJOPTKP() + ") X " + (pbb.getTarifSppt() * (pbb.getNjkpSppt() / 100)) + " % + " + pbb.getDenda());

                result.add(pbb);

                DTaxManagerPbb.countQuery = DTaxManagerPbb.countQuery + 1;
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static int countPBB(String where) {
        int checkHistory = 0;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT COUNT(NAMA) FROM VIEW_PBB";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = rs.getInt(1);
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static void deleteExc(String whereClause) throws DBException {
        DBResultSet dbrs = null;
        int iResult = 0;
        try {
            String sql = "DELETE FROM " + PstLogHistoryTransaksi.TBL_LOGHISTORYTRANSAKSI;
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            try {
                iResult = DBHandler.execUpdate(sql);
            } catch (DBException e) {
                e.printStackTrace();
            } finally {
                DBResultSet.close(dbrs);
            }

            //dbrs = DBHandler.execQueryResult(sql);
            //ResultSet rs = dbrs.getResultSet();
            //rs.close();
        } catch (Exception e) {
            System.out.println("Err: delete item " + e.toString());
        }
    }
	
	public static int countBPHTB(String where) {
        int checkHistory = 0;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT COUNT(NO_ID) FROM VIEW_BPHTB";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = rs.getInt(1);
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static int countPHR(String where) {
        int checkHistory = 0;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT COUNT(ID) FROM VIEW_SIMPATDA";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = rs.getInt(1);
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
    
     public static int countPHROpenPHR(String where) {
        int checkHistory = 0;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT COUNT(sNoId) FROM view_simpatda";

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = rs.getInt(1);
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
     
     public static int countPHRPHRH(String where) {
        int checkHistory = 0;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT COUNT(kode_id)"
                    //" FROM view_simpatda";
            // -- start -- edited by dedy 20190528 - arahkan ke table view list belum bayar
                     +" FROM view_simpatda_belum_bayar ";
             // -- end --
            

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = rs.getInt(1);
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    } 
    
    public static int countABT(String where) {
        int checkHistory = 0;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT COUNT(no_tagihan)"
                    //" FROM view_simpatda";
            // -- start -- edited by dedy 20190528 - arahkan ke table view list belum bayar
                     +" FROM view_simpatda_belum_bayar_abt ";
             // -- end --
            

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = rs.getInt(1);
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    } 
    
    public static int countParkir(String where) {
        int checkHistory = 0;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT COUNT(no_tagihan)"
                    //" FROM view_simpatda";
            // -- start -- edited by dedy 20190528 - arahkan ke table view list belum bayar
                     +" FROM view_simpatda_belum_bayar_parkir ";
             // -- end --
            

            if (!where.equals("")) {
                sql = sql + " where "+where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = rs.getInt(1);
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    } 
    public static int countReklame(String where) {
        int checkHistory = 0;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT COUNT(no_tagihan)"
                    //" FROM view_simpatda";
            // -- start -- edited by dedy 20190528 - arahkan ke table view list belum bayar
                     +" FROM view_simpatda_belum_bayar_reklame ";
             // -- end --
            

            if (!where.equals("")) {
                sql = sql + where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = rs.getInt(1);
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    } 
    public static int countJalan(String where) {
        int checkHistory = 0;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT COUNT(kode_pembayaran)"
                    //" FROM view_simpatda";
            // -- start -- edited by dedy 20190528 - arahkan ke table view list belum bayar
                     +" FROM view_simpatda_belum_bayar_penjalan ";
             // -- end --
            

            if (!where.equals("")) {
                sql = sql + " where "+where;
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = rs.getInt(1);
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    } 
    
    public static Vector getListBphtb(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT * FROM VIEW_BPHTB";
            if (!where.equals("")) {
                sql = sql + where;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Bphtb bphtb = new Bphtb();
                bphtb.setId(rs.getString("ID"));
                bphtb.setNama(rs.getString("NAMA"));
                bphtb.setJumlahTagihan(rs.getString("JUMLAH"));
                bphtb.setNop(rs.getString("NOP"));
                bphtb.setInstansi(rs.getString("INSTANSI"));
                bphtb.setPokok(rs.getString("POKOK"));
                bphtb.setDenda(rs.getString("DENDA"));
                bphtb.setLetakObjectPajak(rs.getString("ALAMAT"));
                result.add(bphtb);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }
	
	public static Vector getListBphtbIprotax(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT * FROM VIEW_BPHTB";
            if (!where.equals("")) {
                sql = sql + where;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                BphtbIprotax bphtbIprotax = new BphtbIprotax();
                bphtbIprotax.setNoId(rs.getString("NO_ID"));
                bphtbIprotax.setNama(rs.getString("NAMA"));
                bphtbIprotax.setJumTagihan(rs.getString("JUM_TAGIHAN"));
                bphtbIprotax.setsNoId(rs.getString("SNOID"));
                bphtbIprotax.setPpat(rs.getString("PPAT"));
                result.add(bphtbIprotax);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static Vector getListAutoBphtb(String where) {

        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        String whereClause = "";
        try {

            sql = "SELECT * FROM VIEW_BPHTB_COMPARE";

            if (!where.equals("")) {
                sql = sql + where;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Bphtb bphtb = new Bphtb();
                bphtb.setId(rs.getString("ID"));
                bphtb.setNama(rs.getString("NAMA"));
                bphtb.setJumlahTagihan(rs.getString("JUMLAH"));
                bphtb.setNop(rs.getString("NOP"));
                bphtb.setInstansi(rs.getString("INSTANSI"));
                bphtb.setPokok(rs.getString("POKOK"));
                bphtb.setDenda(rs.getString("DENDA"));
                bphtb.setLetakObjectPajak(rs.getString("ALAMAT"));
                result.add(bphtb);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static Vector getListRetribusi(String where) {
        Vector result = new Vector(1, 1);
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT * FROM VIEW_RETRIBUSI";
            if (!where.equals("")) {
                sql = sql + where;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {

                Retribusi retribusi = new Retribusi();
                retribusi.setNoRekening(rs.getString("ID"));
                retribusi.setNama(rs.getString("NAMA"));
                retribusi.setJumlahTagihan(rs.getString("JUMLAH"));
                retribusi.setTanggalPenerimaan(rs.getString("TGL_RETRIBUSI"));
                retribusi.setInstansi(rs.getString("INSTANSI"));
                retribusi.setTahun(rs.getString("TAHUN"));
                retribusi.setBulan(rs.getString("BULAN"));
                retribusi.setTanggal(rs.getString("TANGGAL"));
                retribusi.setPokok(rs.getString("POKOK"));
                retribusi.setDenda(rs.getString("DENDA"));
                retribusi.setIdKey(rs.getString("ID_KEY"));

                result.add(retribusi);
            }
            rs.close();
            return result;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return new Vector();
    }

    public static boolean check(String npwd, String tahun, String tagihan, String bulan, String instansi) {
        boolean checkHistory = false;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT * FROM " + PstLogHistoryTransaksi.TBL_LOGHISTORYTRANSAKSI
                    + " WHERE "
                    + "" + PstLogHistoryTransaksi.fieldNames[PstLogHistoryTransaksi.FLD_ID] + "='" + npwd + "'"
                    + " AND " + PstLogHistoryTransaksi.fieldNames[PstLogHistoryTransaksi.FLD_INSTANSI] + "='" + instansi + "'"
                    + " AND " + PstLogHistoryTransaksi.fieldNames[PstLogHistoryTransaksi.FLD_JUMLAHPAJAK] + "!=" + tagihan;

            if (tahun.equals("")) {
                sql = sql + " AND " + PstLogHistoryTransaksi.fieldNames[PstLogHistoryTransaksi.FLD_TAHUN] + "='" + tahun + "'";
            }

            if (bulan.equals("")) {
                sql = sql + " AND " + PstLogHistoryTransaksi.fieldNames[PstLogHistoryTransaksi.FLD_BULAN] + "='" + bulan + "'";
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = true;
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static boolean checkHistoryRetribusi(String npwd, String tahun, String bulan, String tanggal) {
        boolean checkHistory = false;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT * FROM " + PstLogHistoryTransaksi.TBL_LOGHISTORYTRANSAKSI
                    + " WHERE "
                    + "" + PstLogHistoryTransaksi.fieldNames[PstLogHistoryTransaksi.FLD_ID] + "='" + npwd + "'"
                    + " AND " + PstLogHistoryTransaksi.fieldNames[PstLogHistoryTransaksi.FLD_TANGGAL] + "='" + tanggal + "'";

            if (tahun.equals("")) {
                sql = sql + " AND " + PstLogHistoryTransaksi.fieldNames[PstLogHistoryTransaksi.FLD_TAHUN] + "='" + tahun + "'";
            }

            if (bulan.equals("")) {
                sql = sql + " AND " + PstLogHistoryTransaksi.fieldNames[PstLogHistoryTransaksi.FLD_BULAN] + "='" + bulan + "'";
            }

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = true;
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static boolean checkPaymentPhr(String idPayment) {
        boolean checkHistory = true;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT * FROM " + PstPaymentPhr.TBL_PAYMENTPHR
                    + " WHERE "
                    + PstPaymentPhr.fieldNames[PstPaymentPhr.FLD_IDPAYMENT] + "='" + idPayment + "'";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = false;
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
    
    
    public static boolean checkPaymentPhrOpenPhr(String idPayment) {
        boolean checkHistory = true;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT * FROM " + PstPaymentPhrforOpenPhr.TBL_PAYMENTPHRFOROPENPHR
                    + " WHERE "
                    + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_IDBANK] + "='" + idPayment + "'";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = false;
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
    
    
    public synchronized static boolean checkPaymentPhrForPhrH(String idPayment) {
        boolean checkHistory = true;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT * FROM " + PstPaymentPhrforPhrH.TBL_PAYMENTPHRFORPHRH
                    + " WHERE "
                    + PstPaymentPhrforOpenPhr.fieldNames[PstPaymentPhrforOpenPhr.FLD_IDBANK] + "='" + idPayment + "'";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = false;
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static String checkKeyId(String kode_id, String tahun, String masaPajak, double tagihan) {
        String checkHistory = "AAAaO4AAFAACmClAAJ";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT ID_KEY FROM view_simpatda"
                    + " WHERE kode_id='" + kode_id + "' AND bulan='" + masaPajak + "' AND tahun='" + tahun + "' AND jumlah='" + tagihan + "'";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = rs.getString(1);
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static String checkKeyIdBphtb(String Npwpd, String tahun, String masaPajak, double tagihan) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "1";
        try {

            sql = "SELECT ID_KEY FROM VIEW_BPHTB"
                    + " WHERE ID='" + Npwpd + "'";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = rs.getString(1);
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static String checkKeyIdPbb(String Npwpd, String tahun, String masaPajak, double tagihan) {
        String checkHistory = "1";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT ID_KEY FROM VIEW_PBB"
                    + " WHERE NOP='" + Npwpd + "' AND TAHUN='" + tahun + "'";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = rs.getString(1);
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static String checkKeyIdRetribusi(String Npwpd, String tahun, String bulan, String tanggal) {
        String checkHistory = "AAAaO4AAFAACmClAAJ";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT ID_KEY FROM log_history_transaksi"
                    + " WHERE ID='" + Npwpd + "' AND TAHUN='" + tahun + "' AND BULAN='" + bulan + "' AND TANGGAL='" + tanggal + "'";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = rs.getString(1);
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static String updateStatusRaversal(String Npwpd, String tahun, String masaPajak, double tagihan) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE PEMBAYARAN_SIMPATDA_BANK SET STATUS_REVERSAL='1'"
                    + " WHERE NPWPD='" + Npwpd + "' AND MASA_PAJAK='" + masaPajak + "' AND TAHUN_PAJAK='" + tahun + "' AND JUMLAH='" + tagihan + "'";
            try {
                DBHandler.execUpdate(sql);
            } catch (Exception e) {
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return checkHistory;
    }
    
     public static String updateStatusRaversalPhrAll(String Npwpd, String tahun, String masaPajak, double tagihan) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {
            sql = " UPDATE PEMBAYARAN_SIMPATDA_BANK_ALL SET STATUS_REVERSAL='1'"
                    + " WHERE NPWPD='" + Npwpd + "' AND MASA_PAJAK='" + masaPajak + "' AND TAHUN_PAJAK='" + tahun + "' AND JUMLAH='" + tagihan + "'";
            try {
                DBHandler.execUpdate(sql);
            } catch (Exception e) {
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return checkHistory;
    }
     
     //27-11-2019 => 2017132
    public static String updateStatusRaversalAbtAll(String Npwpd, String tahun, String masaPajak, double tagihan) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {
            sql = " UPDATE PEMBAYARAN_SIMPATDA_BANK_ALL SET STATUS_REVERSAL='1'"
                    + " WHERE NPWPD='" + Npwpd + "' AND MASA_PAJAK='" + masaPajak + "' AND TAHUN_PAJAK='" + tahun + "' AND JUMLAH='" + tagihan + "'";
            try {
                DBHandler.execUpdate(sql);
            } catch (Exception e) {
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return checkHistory;
    }
    //27-11-2019 => 2017132
    public static String updateStatusRaversalParkirAll(String Npwpd, String tahun, String masaPajak, double tagihan) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {
            sql = " UPDATE PEMBAYARAN_SIMPATDA_BANK_ALL SET STATUS_REVERSAL='1'"
                    + " WHERE NPWPD='" + Npwpd + "' AND MASA_PAJAK='" + masaPajak + "' AND TAHUN_PAJAK='" + tahun + "' AND JUMLAH='" + tagihan + "'";
            try {
                DBHandler.execUpdate(sql);
            } catch (Exception e) {
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return checkHistory;
    }
    //27-11-2019 => 2017132
    public static String updateStatusRaversalReklameAll(String Npwpd, String tahun, String masaPajak, double tagihan) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {
            sql = " UPDATE PEMBAYARAN_SIMPATDA_BANK_ALL SET STATUS_REVERSAL='1'"
                    + " WHERE NPWPD='" + Npwpd + "' AND MASA_PAJAK='" + masaPajak + "' AND TAHUN_PAJAK='" + tahun + "' AND JUMLAH='" + tagihan + "'";
            try {
                DBHandler.execUpdate(sql);
            } catch (Exception e) {
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return checkHistory;
    }
    //27-11-2019 => 2017132
    public static String updateStatusRaversalJalanAll(String Npwpd, String tahun, String masaPajak, double tagihan) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {
            sql = " UPDATE PEMBAYARAN_SIMPATDA_BANK_ALL SET STATUS_REVERSAL='1'"
                    + " WHERE NPWPD='" + Npwpd + "' AND MASA_PAJAK='" + masaPajak + "' AND TAHUN_PAJAK='" + tahun + "' AND JUMLAH='" + tagihan + "'";
            try {
                DBHandler.execUpdate(sql);
            } catch (Exception e) {
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return checkHistory;
    }
    
    public static String updateStatusRaversalOpenPhr(String noId) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE integrasi_pembayaran_phr_bank SET STS_REVERSAL='1'"
                    + " WHERE NO_ID='" + noId + "'";

            try {

                DBHandler.execUpdate(sql);

            } catch (Exception e) {

                //oidNew = 0;
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
    
    //27-11-2019 => 2017132
    public static String updateStatusRaversalOpenAbt(String noId) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE integrasi_pembayaran_phr_bank SET STS_REVERSAL='1'"
                    + " WHERE NO_ID='" + noId + "'";

            try {

                DBHandler.execUpdate(sql);

            } catch (Exception e) {

                //oidNew = 0;
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
    //27-11-2019 => 2017132
    public static String updateStatusRaversalOpenParkir(String noId) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE integrasi_pembayaran_phr_bank SET STS_REVERSAL='1'"
                    + " WHERE NO_ID='" + noId + "'";

            try {

                DBHandler.execUpdate(sql);

            } catch (Exception e) {

                //oidNew = 0;
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
    //27-11-2019 => 2017132
    public static String updateStatusRaversalOpenReklame(String noId) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE integrasi_pembayaran_phr_bank SET STS_REVERSAL='1'"
                    + " WHERE NO_ID='" + noId + "'";

            try {

                DBHandler.execUpdate(sql);

            } catch (Exception e) {

                //oidNew = 0;
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
    //27-11-2019 => 2017132
    public static String updateStatusRaversalOpenJalan(String noId) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE integrasi_pembayaran_phr_bank SET STS_REVERSAL='1'"
                    + " WHERE NO_ID='" + noId + "'";

            try {

                DBHandler.execUpdate(sql);

            } catch (Exception e) {

                //oidNew = 0;
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
    
    public static String updateStatusRaversalPhrH(String noId) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE integrasi_pembayaran_phr_bank SET STS_REVERSAL='1'"
                    + " WHERE NO_ID='" + noId + "'";

            try {

                DBHandler.execUpdate(sql);

            } catch (Exception e) {

                //oidNew = 0;
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
    
    //27-11-2019 => 2017132
    public static String updateStatusRaversalAbtH(String noId) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE integrasi_pembayaran_phr_bank SET STS_REVERSAL='1'"
                    + " WHERE NO_ID='" + noId + "'";

            try {

                DBHandler.execUpdate(sql);

            } catch (Exception e) {

                //oidNew = 0;
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
    //28-11-2019 => 2017132
    public static String updateStatusRaversalParkirH(String noId) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE integrasi_pembayaran_phr_bank SET STS_REVERSAL='1'"
                    + " WHERE NO_ID='" + noId + "'";

            try {

                DBHandler.execUpdate(sql);

            } catch (Exception e) {

                //oidNew = 0;
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
    //28-11-2019 => 2017132
    public static String updateStatusRaversalReklameH(String noId) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE integrasi_pembayaran_phr_bank SET STS_REVERSAL='1'"
                    + " WHERE NO_ID='" + noId + "'";

            try {

                DBHandler.execUpdate(sql);

            } catch (Exception e) {

                //oidNew = 0;
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
    //28-11-2019 => 2017132
    public static String updateStatusRaversalJalanH(String noId) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE integrasi_pembayaran_phr_bank SET STS_REVERSAL='1'"
                    + " WHERE NO_ID='" + noId + "'";

            try {

                DBHandler.execUpdate(sql);

            } catch (Exception e) {

                //oidNew = 0;
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static String updateStatusRaversalBphtb(String Npwpd, String tahun, String masaPajak, double tagihan) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE PEMBAYARAN_BPHTB_BANK SET STATUS='1'"
                    + " WHERE NO_TIB='" + Npwpd + "'";

            try {

                DBHandler.execUpdate(sql);

            } catch (Exception e) {

            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static String updateStatusRaversalPbb(String Npwpd, String tahun, String masaPajak, double tagihan) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE PEMBAYARAN_SPPT_BANK SET STATUS='1'"
                    + " WHERE NOP='" + Npwpd + "' AND THN_PAJAK_SPPT='" + tahun + "'";

            try {

                DBHandler.execUpdate(sql);

            } catch (Exception e) {

            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static String updateStatusRaversalRetribusi(String Npwpd, String tahun, String masaPajak, double tagihan) {
        String checkHistory = "";
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = " UPDATE PEMBAYARAN_RETRIBUSI_BANK SET STATUS_REVERSAL='1'"
                    + " WHERE NPWRD='" + Npwpd + "' AND TGL_SSPD='" + tahun + "' AND JUMLAH='"+tagihan+"'";

            try {

                DBHandler.execUpdate(sql);

            } catch (Exception e) {

            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static boolean checkPaymentPBB(String idPayment) {
        boolean checkHistory = true;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT * FROM " + PstPaymentPbb.TBL_PAYMENTPBB
                    + " WHERE "
                    + PstPaymentPbb.fieldNames[PstPaymentPbb.FLD_ID_PAYMENT_BANK] + "='" + idPayment + "'";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = false;
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static boolean checkPaymentBphtb(String idPayment) {
        boolean checkHistory = true;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT * FROM " + PstPaymentBphtbIprotax.TBL_PAYMENTBPHTBIPROTAX
                    + " WHERE "
                    + PstPaymentBphtbIprotax.fieldNames[PstPaymentBphtbIprotax.FLD_NOTRANSAKSIBYRBANK] + "='" + idPayment + "'";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = false;
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }
	
	public static boolean checkPaymentBphtbIprotax(String idPayment) {
        boolean checkHistory = true;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT * FROM " + PstPaymentBphtb.TBL_PAYMENTBPHTB_IPROTAX
                    + " WHERE "
                    + PstPaymentBphtb.fieldNames[PstPaymentBphtb.FLD_ID_PAYMENT_BANK] + "='" + idPayment + "'";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = false;
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

    public static boolean checkPaymentRetribusi(String idPayment) {
        boolean checkHistory = true;
        DBResultSet dbrs = null;
        String sql = "";
        try {

            sql = "SELECT * FROM " + PstPaymentRetribusi.TBL_PAYMENTRETRIBUSI
                    + " WHERE "
                    + PstPaymentRetribusi.fieldNames[PstPaymentRetribusi.FLD_IDPAYMENTBANK] + "='" + idPayment + "'";

            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();

            while (rs.next()) {
                checkHistory = false;
            }

            rs.close();
            return checkHistory;
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }

        return checkHistory;
    }

}
