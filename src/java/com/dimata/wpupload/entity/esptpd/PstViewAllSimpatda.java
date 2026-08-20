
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
import java.sql.ResultSet;
import java.util.Vector;

public class PstViewAllSimpatda extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {
    public static final String TBL_VIEW_ALL_SIMPATDA = "view_all_simpatda";
    public static final int FLD_ID = 0;
    public static final int FLD_NPWPD = 1;
    public static final int FLD_MASA_PAJAK = 2;
    public static final int FLD_TAHUN_PAJAK = 3;
    public static final int FLD_NAMA = 4; 
    public static final int FLD_ALAMAT = 5; 
    public static final int FLD_POKOK = 6; 
    public static final int FLD_DENDA = 7; 
    public static final int FLD_JUMLAH = 8; 
    public static final int FLD_INSTANSI = 9; 
    public static final int FLD_ID_KEY = 10; 
    public static final int FLD_STATUS_LAPOR = 11;
    public static final int FLD_STATUS_DOC = 12;
    public static final int FLD_KODE_ID = 13;
    //tambahan FLD_HARUS_DIBAYAR
    public static final int FLD_NAMA_BADAN = 14;
    public static final int FLD_JUMLAH_PAJAK = 15;
    public static final int FLD_HARUS_DIBAYAR = 16;
    public static final int FLD_KODE_ID_ESPTPD = 17;
    public static final int FLD_SERVICE_TAX = 18;
    
    
    public static String[] fieldNames = {
        "ID",
        "NPWPD",
        "MASA_PAJAK",
        "TAHUN_PAJAK",
        "NAMA",
        "ALAMAT",
        "POKOK",
        "DENDA",
        "JUMLAH",
        "INSTANSI",
        "ID_KEY",
        "STATUS_LAPOR",
        "STATUS_DOC",
        "KODE_ID",
        //tambah
        "NAMA_BADAN",
        "JUMLAH_PAJAK",
        "HARUS_DIBAYAR",
        "KODE_ID_ESPTPD",
        "SERVICE_TAX"
        
    };
    
    public static int[] fieldTypes = {
      TYPE_STRING,
      TYPE_STRING,
      TYPE_STRING,
      TYPE_STRING,
      TYPE_STRING, 
      TYPE_STRING,
      TYPE_FLOAT,
      TYPE_FLOAT,
      TYPE_FLOAT,
      TYPE_STRING,
      TYPE_STRING,
      TYPE_INT,
      TYPE_INT,
      TYPE_STRING,
      //tambah
      TYPE_STRING,
      TYPE_FLOAT,
      TYPE_FLOAT,
      TYPE_STRING,
      TYPE_FLOAT
   };
    
    public PstViewAllSimpatda() {}

    public PstViewAllSimpatda(int i) throws DBException {
       super(new PstViewAllSimpatda());
    }

    public PstViewAllSimpatda(String sOid) throws DBException {
        super(new PstViewAllSimpatda(0));
        if(!locate(sOid))
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        else
            return;
    }

    public PstViewAllSimpatda(long lOid) throws DBException {
        super(new PstViewAllSimpatda(0));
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
        return TBL_VIEW_ALL_SIMPATDA;
    }

    @Override
    public String[] getFieldNames() {
        return fieldNames;
    }

    @Override
    public int[] getFieldTypes() {
        return fieldTypes;
    }

    @Override
    public String getPersistentName() {
        return new PstViewAllSimpatda().getClass().getName();
    }
    
    public static void resultToObjectJoin(ResultSet rs, ViewAllSimpatda entViewAllSimpatda) {
    try {
//        entViewAllSimpatda.setId(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_ID]));
//        entViewAllSimpatda.setNpwpd(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_NPWPD]));
//        entViewAllSimpatda.setMasaPajak(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_MASA_PAJAK]));
//        entViewAllSimpatda.setTahunPajak(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_TAHUN_PAJAK]));
//        entViewAllSimpatda.setNama(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_NAMA]));
//        entViewAllSimpatda.setAlamat(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_ALAMAT]));
//        entViewAllSimpatda.setPokok(rs.getDouble(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_POKOK]));
//        entViewAllSimpatda.setDenda(rs.getDouble(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_DENDA]));
//        entViewAllSimpatda.setJumlah(rs.getDouble(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_JUMLAH]));
//        entViewAllSimpatda.setInstansi(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_INSTANSI]));
//        entViewAllSimpatda.setIdKey(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_ID_KEY]));
//        entViewAllSimpatda.setStatusLapor(rs.getInt(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_STATUS_LAPOR]));
//        entViewAllSimpatda.setStatusDoc(rs.getInt(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_STATUS_DOC]));
//        entViewAllSimpatda.setKodeId(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_KODE_ID]));
        
        entViewAllSimpatda.setId(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_KODE_ID_ESPTPD]));
        entViewAllSimpatda.setNpwpd(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_NPWPD]));
        entViewAllSimpatda.setNama(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_NAMA_BADAN]));
        entViewAllSimpatda.setMasaPajak(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_MASA_PAJAK]));
        entViewAllSimpatda.setTahunPajak(rs.getString(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_TAHUN_PAJAK]));
        entViewAllSimpatda.setJumlah(rs.getDouble(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_JUMLAH_PAJAK]));
        entViewAllSimpatda.setService(rs.getDouble(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_SERVICE_TAX]));
        entViewAllSimpatda.setDenda(rs.getDouble(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_DENDA]));
        entViewAllSimpatda.setJumlahbayar(rs.getDouble(PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_HARUS_DIBAYAR]));
        
   } catch (Exception e) {
   
   }
   }
    
    public static Vector listJoin(int limitStart, int recordToGet, String whereClause, String order,String user,String kategori,String tglawal,String tglakhir,String massap,String tahunp,String typecari) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        String searchwhere = "";
        try {
        if(typecari.equals("1324")){
            searchwhere = " AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' ";
        }else if(typecari.equals("1325")){
            searchwhere = " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' ";
        }else if (typecari.equals("1326")) {
            searchwhere = " AND `MASA_PAJAK` = '"+massap+"' AND `TAHUN_PAJAK` = '"+tahunp+"' AND view_e_sptpd.`TGL_INPUT` BETWEEN '"+tglawal+"' AND '"+tglakhir+"' ";    
        }
              String sql ="SELECT " +
                        "view_e_sptpd.`NPWPD`,view_e_sptpd.KODE_ID_ESPTPD,`view_e_sptpd`.`SERVICE_TAX`,`view_nama_badan`.`NAMA_BADAN`,`MASA_PAJAK`,`TAHUN_PAJAK`,`JUMLAH_PAJAK`,`DENDA`,`HARUS_DIBAYAR`,`TYPE_LAPORAN` " +
                        "FROM `view_e_sptpd` INNER JOIN `view_nama_badan` ON .view_e_sptpd.`NPWPD`=`view_nama_badan`.`NPWPD` AND `KODE_PAJAK`=`JENIS_USAHA` " +
                        "WHERE NOT EXISTS(SELECT*FROM `view_simpatda_belum_bayar` WHERE kode_id = `KODE_ID_ESPTPD`) " +
                        "AND `TYPE_LAPORAN` = "+kategori+" " +
                        "AND `view_e_sptpd`.NPWPD='"+user+"' "
                      + "AND `view_e_sptpd`.`STATUS_DOC` <> 2 "+
                      searchwhere;
            //}
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " AND " + whereClause;
            }
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            //20150930 opie-eyek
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
                ViewAllSimpatda entViewAllSimpatda = new ViewAllSimpatda();
                resultToObjectJoin(rs, entViewAllSimpatda);
                lists.add(entViewAllSimpatda);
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
    
    public static int getCount(String whereClause) {
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT COUNT(" + PstViewAllSimpatda.fieldNames[PstViewAllSimpatda.FLD_ID] + ") FROM " + TBL_VIEW_ALL_SIMPATDA;
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            int count = 0;
            while (rs.next()) {
                count = rs.getInt(1);
            }
                rs.close();
            return count;
        } catch (Exception e) {
            return 0;
        } finally {
            DBResultSet.close(dbrs);
        }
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