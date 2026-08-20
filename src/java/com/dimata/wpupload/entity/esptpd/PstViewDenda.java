

package com.dimata.wpupload.entity.esptpd;

import com.dimata.qdep.db.DBException;
import com.dimata.qdep.db.DBHandler;
import com.dimata.qdep.db.DBResultSet;
import com.dimata.qdep.db.I_DBInterface;
import com.dimata.qdep.db.I_DBType;
import com.dimata.qdep.entity.Entity;
import com.dimata.qdep.entity.I_PersintentExc;
import com.dimata.util.lang.I_Language;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.wpuser.PstAppUserWP;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Vector;

public class PstViewDenda 
extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language{
    public static final String TBL_VIEW_SIMPATDA_BELUM_BAYAR = "view_simpatda_belum_bayar";
    public static final int FLD_NPWPD = 0;
    public static final int FLD_bulan = 1;
    public static final int FLD_tahun = 2;
    public static final int FLD_TAGIHAN_PAJAK = 3;
    public static final int FLD_TAGIHAN_DENDA = 12;
    public static final int FLD_jumlah = 11;
    public static final int FLD_KODE_ID = 13;
    //update denda
    public static final int FLD_KODE_ID_ESPTPD = 4;
    public static final int FLD_MASA_PAJAK = 5;
    public static final int FLD_TAHUN_PAJAK = 6;
    public static final int FLD_JUMLAH_PAJAK = 7;
    public static final int FLD_SERVICE_TAX = 8;
    public static final int FLD_DENDA = 9;
    public static final int FLD_HARUS_DIBAYAR = 10;
    
    
    public static String[] fieldNames = {
        "NPWPD",
        "bulan",
        "tahun",
        "tagihan_pajak",
        //undate dendaSERVICE_TAX
        "KODE_ID_ESPTPD",
        "MASA_PAJAK",
        "TAHUN_PAJAK",
        "JUMLAH_PAJAK",
        "SERVICE_TAX",
        "DENDA",
        "HARUS_DIBAYAR",
        "jumlah",
        "tagihan_denda",
        "kode_id"
    };
    
    public static int[] fieldTypes = {
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_FLOAT,
        
        TYPE_INT,
        TYPE_INT,
        TYPE_INT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_LONG
     };
    
    public PstViewDenda() {}

    public PstViewDenda(int i) throws DBException {
       super(new PstViewDenda());
    }

    public PstViewDenda(String sOid) throws DBException {
        super(new PstViewDenda(0));
        if(!locate(sOid))
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        else
            return;
    }

    public PstViewDenda(long lOid) throws DBException {
        super(new PstViewDenda(0));
        String sOid = "0";
        try {
            sOid = String.valueOf(lOid);
        }catch(Exception e) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        if(!locate(sOid))
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        else
            return;
    }

    @Override
    public int getFieldSize() {
        return fieldNames.length;
    }

    @Override
    public String getTableName() {
        return TBL_VIEW_SIMPATDA_BELUM_BAYAR;
    }

    @Override
    public String[] getFieldNames() {
        return fieldNames;
    }

    @Override
    public int[] getFieldTypes() {
        return fieldTypes;
    }
    
    public static void resultToObjectJoin(ResultSet rs, ViewDenda entViewDenda) {
    try {
        entViewDenda.setNpwpd(rs.getString(PstViewDenda.fieldNames[PstViewDenda.FLD_NPWPD]));
        entViewDenda.setBulan(rs.getInt(PstViewDenda.fieldNames[PstViewDenda.FLD_bulan]));
        entViewDenda.setTahun(rs.getString(PstViewDenda.fieldNames[PstViewDenda.FLD_tahun]));
        entViewDenda.setTagihan_pajak(Double.parseDouble(rs.getString(PstViewDenda.fieldNames[PstViewDenda.FLD_TAGIHAN_PAJAK])));
        entViewDenda.setTagihan_denda(Double.parseDouble(rs.getString(PstViewDenda.fieldNames[PstViewDenda.FLD_TAGIHAN_DENDA])));
        entViewDenda.setJumlah(Double.parseDouble(rs.getString(PstViewDenda.fieldNames[PstViewDenda.FLD_jumlah])));
        entViewDenda.setKode_id(rs.getLong(PstViewDenda.fieldNames[PstViewDenda.FLD_KODE_ID]));
        
   } catch (Exception e) {
   
   }
   }
    
   public static void resultToObjectJoinUpd(ResultSet rs, hitungDenda enthitungDenda) {
    try {
        enthitungDenda.setNPWPD(rs.getString(PstViewDenda.fieldNames[PstViewDenda.FLD_NPWPD]));
        enthitungDenda.setKODE_ID_ESPTPD(rs.getLong(PstViewDenda.fieldNames[PstViewDenda.FLD_KODE_ID_ESPTPD]));
        enthitungDenda.setMASA_PAJAK(Integer.valueOf(rs.getString(PstViewDenda.fieldNames[PstViewDenda.FLD_MASA_PAJAK])));
        enthitungDenda.setTAHUN_PAJAK(Integer.valueOf(rs.getString(PstViewDenda.fieldNames[PstViewDenda.FLD_TAHUN_PAJAK])));
        enthitungDenda.setJUMLAH_PAJAK(Double.parseDouble(rs.getString(PstViewDenda.fieldNames[PstViewDenda.FLD_JUMLAH_PAJAK])));
        enthitungDenda.setSERVICES(Double.parseDouble(rs.getString(PstViewDenda.fieldNames[PstViewDenda.FLD_SERVICE_TAX])));
        enthitungDenda.setDENDA(Double.parseDouble(rs.getString(PstViewDenda.fieldNames[PstViewDenda.FLD_DENDA])));
        enthitungDenda.setHARUS_DIBAYAR(Double.parseDouble(rs.getString(PstViewDenda.fieldNames[PstViewDenda.FLD_HARUS_DIBAYAR])));
   } catch (Exception e) {
   
   }
   }
   
   public static Vector listJoin(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql ="SELECT " +
                        " `NPWPD`,`bulan`,`tahun`,`tagihan_pajak`,`tagihan_denda`,`jumlah`,`kode_id`" +
                        " FROM " +
                        " "+TBL_VIEW_SIMPATDA_BELUM_BAYAR+" ";// +
                        //" INNER JOIN "+PstAppUserWP.TBL_APPUSERWP+" ON "+TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+fieldNames[FLD_NPWPD]+" = "+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_NPWPD]+"";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            
            //20150930 disable sementara sampai nemu cara limit di oracle
            if(AppSetting.SQL_VERSION==AppSetting.DBSVR_ORACLE){
                 sql = sql + "";
            }else{
                if (limitStart == 0 && recordToGet == 0) {
                    sql = sql + "";
                } else {
                    sql = sql + " LIMIT " + limitStart + "," + recordToGet;
                }
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                ViewDenda ViewDenda = new ViewDenda();
                resultToObjectJoin(rs, ViewDenda);
                lists.add(ViewDenda);
            }
            rs.close();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
            return new Vector();
    }
   
    public static Vector selectupdate(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            
            String sql ="SELECT " +
                        "`view_e_sptpd`.`NPWPD`,`KODE_ID_ESPTPD`,`MASA_PAJAK`,`TAHUN_PAJAK`,`JUMLAH_PAJAK`,`SERVICE_TAX`,`DENDA`,`HARUS_DIBAYAR`" +
                        "FROM `view_e_sptpd` "
                        +"INNER JOIN `view_simpatda_belum_bayar` " +
                        "ON `KODE_ID_ESPTPD` = kode_id ";
                        //" INNER JOIN "+PstAppUserWP.TBL_APPUSERWP+" ON "+TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+fieldNames[FLD_NPWPD]+" = "+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_NPWPD]+"";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            
            //20150930 disable sementara sampai nemu cara limit di oracle
            if(AppSetting.SQL_VERSION==AppSetting.DBSVR_ORACLE){
                 sql = sql + "";
            }else{
                if (limitStart == 0 && recordToGet == 0) {
                    sql = sql + "";
                } else {
                    sql = sql + " LIMIT " + limitStart + "," + recordToGet;
                }
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                hitungDenda hitungdenda = new hitungDenda();
                resultToObjectJoinUpd(rs, hitungdenda);
                lists.add(hitungdenda);
            }
            rs.close();
            dbrs.closeStatement();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
            return new Vector();
    }
    
    public static Vector cekupdate(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql ="SELECT " +
                        "`view_e_sptpd`.`NPWPD`,`KODE_ID_ESPTPD`,`MASA_PAJAK`,`TAHUN_PAJAK`,`JUMLAH_PAJAK`,`SERVICE_TAX`,`DENDA`,`HARUS_DIBAYAR`" +
                        "FROM `view_e_sptpd` "
                        +"INNER JOIN `view_simpatda_belum_bayar` " +
                        "ON `KODE_ID_ESPTPD` = kode_id ";
                        //" INNER JOIN "+PstAppUserWP.TBL_APPUSERWP+" ON "+TBL_VIEW_PEMBAYARAN_SIMPATDA+"."+fieldNames[FLD_NPWPD]+" = "+PstAppUserWP.TBL_APPUSERWP+"."+PstAppUserWP.fieldNames[PstAppUserWP.FLD_NPWPD]+"";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            
            //20150930 disable sementara sampai nemu cara limit di oracle
            if(AppSetting.SQL_VERSION==AppSetting.DBSVR_ORACLE){
                 sql = sql + "";
            }else{
                if (limitStart == 0 && recordToGet == 0) {
                    sql = sql + "";
                } else {
                    sql = sql + " LIMIT " + limitStart + "," + recordToGet;
                }
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                hitungDenda hitungdenda = new hitungDenda();
                resultToObjectJoinUpd(rs, hitungdenda);
                lists.add(hitungdenda);
            }
            rs.close();
            return lists;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
            return new Vector();
    }

    @Override
    public String getPersistentName() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public long fetchExc(Entity ent) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public long updateExc(Entity ent) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public long deleteExc(Entity ent) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public long insertExc(Entity ent) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}




