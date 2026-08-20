package com.dimata.wpupload.entity.esptpd;


import com.dimata.dtaxintegration.entity.payment.PstPaymentPhrforPhrH;
import com.dimata.harisma.entity.masterdata.PstKecamatan;
import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.qdep.form.FRMQueryString;
import com.dimata.util.Command;
import com.dimata.wpupload.entity.reklame.PstReklameKategori;
import com.dimata.wpupload.entity.reklame.PstReklamepermohonan;
import com.dimata.wpupload.entity.wpnamabadan.PstNamaBadan;
import com.dimata.wpupload.entity.wpnamabadan.PstSubjenisusaha;
import com.dimata.wpupload.form.esptpd.FrmReklameSkpdMain;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Vector;
import javax.servlet.http.HttpServletRequest;
import org.apache.http.HttpRequest;

public class PstReklame_jbb extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_REKLAME_JBB = "reklame_jbb";
    public static final int FLD_JBB_ID = 0;
    public static final int FLD_SKPD_MAIN_ID = 1;
    public static final int FLD_JBB_SETOR = 2;
    public static final int FLD_JBB_TARIK = 3;
    public static final int FLD_JBB_TGL_TARIK = 4;
    public static final int FLD_JBB_TGL_SETOR = 5;
    public static final int FLD_KODE_SKPD = 6;

    public static String[] fieldNames = {
        "JBB_ID",
        "SKPD_MAIN_ID",
        "JBB_SETOR",
        "JBB_TARIK",
        "JBB_TGL_TARIK",
        "JBB_TGL_SETOR",
        "KODE_SKPD"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_LONG
    };

    public PstReklame_jbb() {
    }

    public PstReklame_jbb(int i) throws DBException {
        super(new PstReklame_jbb());
    }

    public PstReklame_jbb(String sOid) throws DBException {
        super(new PstReklame_jbb(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstReklame_jbb(long lOid) throws DBException {
        super(new PstReklame_jbb(0));
        String sOid = "0";
        try {
            sOid = String.valueOf(lOid);
        } catch (Exception e) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public int getFieldSize() {
        return fieldNames.length;
    }

    public String getTableName() {
        return TBL_REKLAME_JBB;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstReklame_jbb().getClass().getName();
    }

    public static Reklame_jbb fetchExc(long oid) throws DBException {
        try {
            Reklame_jbb entReklame_jbb = new Reklame_jbb();
            PstReklame_jbb pstReklame_jbb = new PstReklame_jbb(oid);
            entReklame_jbb.setOID(oid);
            entReklame_jbb.setSkpd_main_id(pstReklame_jbb.getlong(FLD_SKPD_MAIN_ID));
            entReklame_jbb.setJbb_setor(pstReklame_jbb.getdouble(FLD_JBB_SETOR));
            entReklame_jbb.setJbb_tarik(pstReklame_jbb.getdouble(FLD_JBB_TARIK));
            entReklame_jbb.setJbb_tgl_tarik(pstReklame_jbb.getDate(FLD_JBB_TGL_TARIK));
            entReklame_jbb.setJbb_tgl_setor(pstReklame_jbb.getDate(FLD_JBB_TGL_SETOR));
            return entReklame_jbb;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklame_jbb(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        Reklame_jbb entReklame_jbb = fetchExc(entity.getOID());
        entity = (Entity) entReklame_jbb;
        return entReklame_jbb.getOID();
    }

    public static synchronized long updateExc(Reklame_jbb entReklame_jbb) throws DBException {
        try {
            if (entReklame_jbb.getOID() != 0) {
                PstReklame_jbb pstReklame_jbb = new PstReklame_jbb(entReklame_jbb.getOID());
                pstReklame_jbb.setLong(FLD_SKPD_MAIN_ID, entReklame_jbb.getSkpd_main_id());
                pstReklame_jbb.setDouble(FLD_JBB_SETOR, entReklame_jbb.getJbb_setor());
                pstReklame_jbb.setDouble(FLD_JBB_TARIK, entReklame_jbb.getJbb_tarik());
                pstReklame_jbb.setDate(FLD_JBB_TGL_TARIK, entReklame_jbb.getJbb_tgl_tarik());
                pstReklame_jbb.setDate(FLD_JBB_TGL_SETOR, entReklame_jbb.getJbb_tgl_setor());
                pstReklame_jbb.update();
                return entReklame_jbb.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklame_jbb(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((Reklame_jbb) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstReklame_jbb pstReklame_jbb = new PstReklame_jbb(oid);
            pstReklame_jbb.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklame_jbb(0), DBException.UNKNOWN);
        }
        return oid;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(Reklame_jbb entReklame_jbb) throws DBException {
        try {
            PstReklame_jbb pstReklame_jbb = new PstReklame_jbb(0);
            pstReklame_jbb.setLong(FLD_SKPD_MAIN_ID, entReklame_jbb.getSkpd_main_id());
            pstReklame_jbb.setDouble(FLD_JBB_SETOR, entReklame_jbb.getJbb_setor());
            pstReklame_jbb.setDouble(FLD_JBB_TARIK, entReklame_jbb.getJbb_tarik());
            pstReklame_jbb.setDate(FLD_JBB_TGL_TARIK, entReklame_jbb.getJbb_tgl_tarik());
            pstReklame_jbb.setDate(FLD_JBB_TGL_SETOR, entReklame_jbb.getJbb_tgl_setor());
            pstReklame_jbb.setLong(FLD_KODE_SKPD, entReklame_jbb.getKode_skpd());
            pstReklame_jbb.insert();
            entReklame_jbb.setOID(pstReklame_jbb.getlong(FLD_JBB_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstReklame_jbb(0), DBException.UNKNOWN);
        }
        return entReklame_jbb.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((Reklame_jbb) entity);
    }

    public static void resultToObject(ResultSet rs, Reklame_jbb entReklame_jbb) {
        try {
            entReklame_jbb.setOID(rs.getLong(PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_ID]));
            entReklame_jbb.setSkpd_main_id(rs.getLong(PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID]));
            entReklame_jbb.setJbb_setor(rs.getDouble(PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_SETOR]));
            entReklame_jbb.setJbb_tarik(rs.getDouble(PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]));
            entReklame_jbb.setJbb_tgl_tarik(rs.getDate(PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_TARIK]));
            entReklame_jbb.setJbb_tgl_setor(rs.getDate(PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_SETOR]));
            entReklame_jbb.setKode_skpd(rs.getLong(PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]));
        } catch (Exception e) {
        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    /**
     * list jbb
     * @param limitStart
     * @param recordToGet
     * @param whereClause
     * @param order
     * @return 
     */
    public static Vector list(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_REKLAME_JBB;
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                Reklame_jbb entReklame_jbb = new Reklame_jbb();
                resultToObject(rs, entReklame_jbb);
                lists.add(entReklame_jbb);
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
    
    /**
     * update no skpd pada tagihan jbb
     * @param dataTarget
     * @param NoSkpd
     * @param request
     * @return
     * @throws DBException 
     */
    public static synchronized long updateSkpd(long dataTarget,long NoSkpd, HttpServletRequest request) throws DBException {
        DBResultSet dbrs = null;
        try {
            if (NoSkpd != 0) {
                String SqlUpdate = "";
                try {
                 Connection connection = null;
                Statement statement = null;

                connection = getConnection();
                statement = getStatement(connection);
                String TanggalInput = FRMQueryString.requestString(request, FrmReklameSkpdMain.fieldNames[FrmReklameSkpdMain.FRM_FIELD_TGL_PASANG_REK]);
                
                SqlUpdate = "update\n" +
                                "`"+TBL_REKLAME_JBB+"`\n" +
                                "set `"+fieldNames[FLD_KODE_SKPD]+"` = "+NoSkpd+"\n" +
                                ",`"+fieldNames[FLD_JBB_TGL_SETOR]+"`='"+TanggalInput+"'\n"+
                                "where `"+fieldNames[FLD_JBB_ID]+"` = "+dataTarget+"";
                    DBHandler.execUpdate(SqlUpdate);

                } catch (Exception e) {

                }
            }
        } catch (Exception e) {
            System.out.println("Exc in getListAP >>> " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
        }
        return 0;
    }
    
    public static double listBySkpdMain(String skpdMainId) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        double jbb = 0.0;
        try {
            String sql = "SELECT\n" +
                        "SUM(`"+fieldNames[FLD_JBB_SETOR]+"`)\n" +
                        "FROM `"+TBL_REKLAME_JBB+"`\n" +
                        "INNER JOIN \n" +
                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`\n" +
                        "ON\n" +
                        "`"+TBL_REKLAME_JBB+"`.`"+fieldNames[FLD_SKPD_MAIN_ID]+"`  = "
                            + "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"`\n" +
                        "WHERE \n" +
                        "`"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"` = "+skpdMainId+"";
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                jbb = rs.getDouble(1);
            }
            rs.close();
            return jbb;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return jbb;
    }

    public static boolean checkOID(long entReklame_jbbId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_REKLAME_JBB + " WHERE "
                    + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_ID] + " = " + entReklame_jbbId;
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                result = true;
            }
            rs.close();
        } catch (Exception e) {
            System.out.println("err : " + e.toString());
        } finally {
            DBResultSet.close(dbrs);
            return result;
        }
    }

    public static int getCount(String whereClause) {
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT COUNT(" + PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_ID] + ") FROM " + TBL_REKLAME_JBB;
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

    public static int findLimitStart(long oid, int recordToGet, String whereClause, String orderClause) {
        int size = getCount(whereClause);
        int start = 0;
        boolean found = false;
        for (int i = 0; (i < size) && !found; i = i + recordToGet) {
            Vector list = list(i, recordToGet, whereClause, orderClause);
            start = i;
            if (list.size() > 0) {
                for (int ls = 0; ls < list.size(); ls++) {
                    Reklame_jbb entReklame_jbb = (Reklame_jbb) list.get(ls);
                    if (oid == entReklame_jbb.getOID()) {
                        found = true;
                    }
                }
            }
        }
        if ((start >= size) && (size > 0)) {
            start = start - recordToGet;
        }
        return start;
    }

    public static int findLimitCommand(int start, int recordToGet, int vectSize) {
        int cmd = Command.LIST;
        int mdl = vectSize % recordToGet;
        vectSize = vectSize + (recordToGet - mdl);
        if (start == 0) {
            cmd = Command.FIRST;
        } else {
            if (start == (vectSize - recordToGet)) {
                cmd = Command.LAST;
            } else {
                start = start + recordToGet;
                if (start <= (vectSize - recordToGet)) {
                    cmd = Command.NEXT;
                    System.out.println("next.......................");
                } else {
                    start = start - recordToGet;
                    if (start > 0) {
                        cmd = Command.PREV;
                        System.out.println("prev.......................");
                    }
                }
            }
        }
        return cmd;
    }
    
    /**
     * mengambil data jbb
     * @param limitStart
     * @param recordToGet
     * @param whereClause
     * @param order
     * @return 
     */
    public static ArrayList listJbbJoin(int limitStart, int recordToGet, String whereClause, String order){
        ArrayList <HashMap> data =  new ArrayList<HashMap>();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                        "SELECT \n" +
                        " namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`,\n" +
                        " ifnull(DATE(payment.`"+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TGLTRANSAKSI]+"`),''),\n" +
                        " namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`,\n" +
                        " tb_ush.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`,\n" +
                        " tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`,\n" +
                        " tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`,\n" +
                        " tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_SETOR]+"`,\n" +
                        " ifnull(date(tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_SETOR]+"`),'-'),\n" +
                        " tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"`,\n" +
                        " IFNULL(date(tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_TARIK]+"`),'') AS TGLTARIK,\n" +
                    
                        " tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_ID]+"`,\n"+
                        " ifnull(payment.`"+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_NOID]+"`,'0'),\n"+
                        " (tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_SETOR]+"` - tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"`),\n"+
                        " tagihan.`TYPE_LAPORAN`,\n" +
                        " rekMain.`NOMER_PAJAK`,\n" +
                        " IFNULL(`rekPermo`.`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+"`,'') AS JENISPERMOHONAN,\n"+
                        " ketetapan.`"+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"`,\n"+
                        " IFNULL(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"`,'') AS STATUSREK,\n"+
                        " namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"`,\n" +
                        " tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"`,\n" +
                    
                        " tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`,\n" +
                        " rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_REGISTER]+"`,\n"+
                        " namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_ALAMAT_USAHA]+"`,\n" +
                        " rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+"`,\n"+
                        " rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_LOKASI]+"`,\n" +
                        "  kec.`NAMA_KECAM`,\n" +
                        "  kel.`NAMA_KELURAHAN`,\n"+
                        " DATE(rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_MULAI_IJIN]+"`),\n" +
                        " DATE(rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_TANGGAL_SELESAI_IJIN]+"`),\n" +
                        " tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NO_SKPD]+"`,\n" +
                    
                        " rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"`,\n"+
                        " rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+"`,\n"+
                        " rekkat."+PstReklameKategori.fieldNames[PstReklameKategori.FLD_NAMA]+",\n"+
                        " rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"`,\n" +
                        " rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_ID_SKPD_PARENT]+"`,\n" +
                        " tagihanPjk.`HARUS_DIBAYAR`,\n"+
                        " DATE(rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REG_DATE]+"`),\n" +
                        " rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NAMA_PEMOHON]+"`\n"+
                    
                        "FROM\n" +
                        "`"+PstReklame_jbb.TBL_REKLAME_JBB+"` tb_jbb\n" +
                        "INNER JOIN `"+PstESPTPD.TBL_ESPTPD+"` tagihan\n" +
                        " ON tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` "+
                        "= tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n" +
                        "INNER JOIN `"+PstNamaBadan.TBL_NAMABADAN+"` namabadan\n" +
                        " ON tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"` = namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"`\n" +
                        "INNER JOIN `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"` tb_ush\n" +
                        " ON namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` "+
                        "= tb_ush.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"`\n" +
                        "LEFT JOIN `"+PstPaymentPhrforPhrH.TBL_PAYMENTPHRFORPHRH+"` payment\n" +
                        "  ON payment.`"+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_NOID]+"` "+
                        "= tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`";
                sql +=  "  INNER JOIN `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"` rekMain\n" +
                        "    ON `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"` "
                        + "= tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID]+"`\n" +
                        "  LEFT JOIN `"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"` rekPermo\n" +
                        "    ON `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"` "
                        + "= `rekPermo`.`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN]+"`";
                sql +=  "  INNER JOIN `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"` ketetapan\n" +
                        "    ON `ketetapan`.`"+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"`"
                        + "= `tagihan`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`";
                sql += "INNER JOIN `reklame_skpd_detail` rekdetail\n" +
                    "	on `rekdetail`.`SKPD_MAIN_ID` = rekMain.`SKPD_MAIN_ID`\n";
                sql +=  "inner join  `hr_kecamatan` kec\n" +
                        "	on kec.`ID_KECAM` = rekdetail.`ID_KEC`\n";
                sql +=  "inner join `hr_kelurahan` kel\n" +
                        "	on kel.`ID_KELURAHAN` = rekdetail.`ID_KEL`\n";
                sql +=  "INNER JOIN `reklame_kategori` rekkat\n"+
                        "   ON `rekkat`.`ID_KATEGORI` = rekMain.`ID_KATEGORI`\n";
                sql +=  "INNER JOIN `view_e_sptpd` tagihanPjk\n" +
                        "    ON rekMain.`KODE_SKPD` = tagihanPjk.`KODE_ID_ESPTPD`";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            sql += " GROUP BY tb_jbb.`JBB_ID`\n";
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String,String> dataJbb = new HashMap<>();
                dataJbb.put("NPWPD", rs.getString(1));
                dataJbb.put("TGLTRANS", rs.getString(2));
                dataJbb.put("NAMAUSAHA", rs.getString(3));
                dataJbb.put("JENISUSAHA", rs.getString(4));
                dataJbb.put("MASSAPAJAK", rs.getString(5));
                dataJbb.put("TAHUNPAJAK", rs.getString(6));
                dataJbb.put("SETOR", rs.getString(7));
                dataJbb.put("TGLSETOR", rs.getString(8));
                dataJbb.put("TARIK", rs.getString(9));
                dataJbb.put("TGLTARIK", rs.getString(10));
                
                dataJbb.put("JBBID", rs.getString(11));
                dataJbb.put("KODEBAYAR", rs.getString(12));
                dataJbb.put("SALDO", rs.getString(13));
                dataJbb.put("TYPELAPORAN", rs.getString(14));
                dataJbb.put("NOPAJAK", rs.getString(15));
                dataJbb.put("PERMOHONAN", rs.getString(16));
                dataJbb.put("TYPELAPORANNAME", rs.getString(17));
                dataJbb.put("STATUSREK", rs.getString(18));
                dataJbb.put("BADANID", rs.getString(19));
                dataJbb.put("TYPEPAJAK", rs.getString(20));
                
                dataJbb.put("KODESKPD", rs.getString(21));
                dataJbb.put("NOREGISTER", rs.getString(22));
                dataJbb.put("ALAMATUSAHA", rs.getString(23));
                dataJbb.put("REKISI", rs.getString(24));
                dataJbb.put("REKLOKASI", rs.getString(25));
                dataJbb.put("KEC", rs.getString(26));
                dataJbb.put("KEL", rs.getString(27));
                dataJbb.put("AKHIRIJIN", rs.getString(28));
                dataJbb.put("SELESAIIJIN", rs.getString(29));
                dataJbb.put("NOSKPD", rs.getString(30));
                
                dataJbb.put("SKPDMAINID", rs.getString(31));
                dataJbb.put("REKISI", rs.getString(32));
                dataJbb.put("KATREK", rs.getString(33));
                dataJbb.put("JNSPERMO", rs.getString(34));
                dataJbb.put("SKPDPARENT", rs.getString(35));
                dataJbb.put("JMLHPJK", rs.getString(36));
                dataJbb.put("REGDATE", rs.getString(37));
                dataJbb.put("NAMAPEMOHON", rs.getString(38));
                data.add(dataJbb);
            }
            rs.close();
            return data;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return data;
    }
    public static ArrayList listJbbJoinSdhBayar(int limitStart, int recordToGet, String whereClause, String order){
        ArrayList <HashMap> data =  new ArrayList<HashMap>();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                        "SELECT \n" +
                        " namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NPWPD]+"`,\n" +
                        " ifnull(DATE(payment.`"+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_TGLTRANSAKSI]+"`),''),\n" +
                        " namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_NAMA_BADAN]+"`,\n" +
                        " tb_ush.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NAMA]+"`,\n" +
                        " tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`,\n" +
                        " tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`,\n" +
                        " tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_SETOR]+"`,\n" +
                        " ifnull(date(tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_SETOR]+"`),'-'),\n" +
                        " tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"`,\n" +
                        " date(tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TGL_TARIK]+"`),\n" +
                    
                        " tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_ID]+"`,"+
                        " ifnull(payment.`"+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_NOID]+"`,'0'),"+
                        " (tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_SETOR]+"` - tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_JBB_TARIK]+"`),"+
                        " tagihan.`TYPE_LAPORAN`,\n" +
                        " rekMain.`NOMER_PAJAK`,\n" +
                        " IFNULL(`rekPermo`.`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_JENIS_PERMOHONAN]+"`,'') AS JENISPERMOHONAN,\n"+
                        " ketetapan.`"+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN]+"`,\n"+
                        " IFNULL(`rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_STATUS]+"`,'') AS STATUSREK,\n"+
                        " namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"`,\n" +
                        " tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_PAJAK]+"`,\n" +
                    
                        " tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`,\n" +
                        " rekMain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_REKLAME_ISI]+"`\n" +
                    
                        "FROM\n" +
                        "`"+PstReklame_jbb.TBL_REKLAME_JBB+"` tb_jbb\n" +
                        "INNER JOIN `"+PstESPTPD.TBL_ESPTPD+"` tagihan\n" +
                        " ON tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_KODE_SKPD]+"` "
                    + "= tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n" +
                        "INNER JOIN `"+PstNamaBadan.TBL_NAMABADAN+"` namabadan\n" +
                        " ON tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_ID_NAMA_BADAN]+"` = namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_BADAN_ID]+"`\n" +
                        "INNER JOIN `"+PstSubjenisusaha.TBL_SUBJENISUSAHA+"` tb_ush\n" +
                        " ON namabadan.`"+PstNamaBadan.fieldNames[PstNamaBadan.FLD_KODE_JENIS_USAHA]+"` "
                    + "= tb_ush.`"+PstSubjenisusaha.fieldNames[PstSubjenisusaha.FLD_NOMOR]+"`\n" +
                        "INNER JOIN `"+PstPaymentPhrforPhrH.TBL_PAYMENTPHRFORPHRH+"` payment\n" +
                        "  ON payment.`"+PstPaymentPhrforPhrH.fieldNames[PstPaymentPhrforPhrH.FLD_NOID]+"` "
                    + "= tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`";
                sql +=  "  INNER JOIN `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"` rekMain\n" +
                        "    ON `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"` "
                        + "= tb_jbb.`"+PstReklame_jbb.fieldNames[PstReklame_jbb.FLD_SKPD_MAIN_ID]+"`\n" +
                        "  INNER JOIN `"+PstReklamepermohonan.TBL_REKLAMEPERMOHONAN+"` rekPermo\n" +
                        "    ON `rekMain`.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_JENIS_PERMOHONAN]+"` "
                        + "= `rekPermo`.`"+PstReklamepermohonan.fieldNames[PstReklamepermohonan.FLD_ID_PERMOHONAN]+"`";
                sql +=  "  INNER JOIN `"+PstViewJenisKetetapan.TBL_JENIS_KETETAPAN+"` ketetapan\n" +
                        "    ON `ketetapan`.`"+PstViewJenisKetetapan.fieldNames[PstViewJenisKetetapan.FLD_JENIS_KETETAPAN_ID]+"`"
                        + "= `tagihan`.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TYPE_LAPORAN]+"`";
                sql += "INNER JOIN `reklame_skpd_detail` rekdetail\n" +
                    "	on `rekdetail`.`SKPD_MAIN_ID` = rekMain.`SKPD_MAIN_ID`\n";
                sql +=  "inner join  `hr_kecamatan` kec\n" +
                        "	on kec.`ID_KECAM` = rekdetail.`ID_KEC`\n";
                sql +=  "inner join `hr_kelurahan` kel\n" +
                        "	on kel.`ID_KELURAHAN` = rekdetail.`ID_KEL`\n";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            sql = sql + " GROUP BY tb_jbb.`JBB_ID`";
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String,String> dataJbb = new HashMap<>();
                dataJbb.put("NPWPD", rs.getString(1));
                dataJbb.put("TGLTRANS", rs.getString(2));
                dataJbb.put("NAMAUSAHA", rs.getString(3));
                dataJbb.put("JENISUSAHA", rs.getString(4));
                dataJbb.put("MASSAPAJAK", rs.getString(5));
                dataJbb.put("TAHUNPAJAK", rs.getString(6));
                dataJbb.put("SETOR", rs.getString(7));
                dataJbb.put("TGLSETOR", rs.getString(8));
                dataJbb.put("TARIK", rs.getString(9));
                dataJbb.put("TGLTARIK", rs.getString(10));
                dataJbb.put("JBBID", rs.getString(11));
                dataJbb.put("KODEBAYAR", rs.getString(12));
                dataJbb.put("SALDO", rs.getString(13));
                dataJbb.put("TYPELAPORAN", rs.getString(14));
                dataJbb.put("NOPAJAK", rs.getString(15));
                dataJbb.put("PERMOHONAN", rs.getString(16));
                dataJbb.put("TYPELAPORANNAME", rs.getString(17));
                dataJbb.put("STATUSREK", rs.getString(18));
                dataJbb.put("BADANID", rs.getString(19));
                dataJbb.put("TYPEPAJAK", rs.getString(20));
                dataJbb.put("KODESKPD", rs.getString(21));
                dataJbb.put("REKISI", rs.getString(22));
                data.add(dataJbb);
            }
            rs.close();
            return data;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return data;
    }
    
    //find tagihan jbb base tagihan skpd
    public static ArrayList listFindJbb(int limitStart, int recordToGet, String whereClause, String order){
        ArrayList <HashMap> data =  new ArrayList<HashMap>();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                    "SELECT\n"+
                    "tb_rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_KODE_SKPD]+"`,\n"+
                    "tb_tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`,\n" +
                    "tb_tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_NPWPD]+"`,\n" +
                    "tb_tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_MASA_PAJAK]+"`,\n" +
                    "tb_tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_TAHUN_PAJAK]+"`,\n" +
                    "tb_rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_NOMER_PAJAK]+"`,\n"+
                    "bdn.NAMA,\n"+
                    "ketetapan.JENIS_KETETAPAN_NAME,\n"+
                    "pajak.NAMA\n"+
                    "FROM \n" +
                    "`"+TBL_REKLAME_JBB+"` tb_jbb\n" +
                    "INNER JOIN `"+PstReklameSkpdMain.TBL_REKLAME_SKPD_MAIN+"` tb_rekmain\n" +
                    " ON tb_rekmain.`"+PstReklameSkpdMain.fieldNames[PstReklameSkpdMain.FLD_SKPD_MAIN_ID]+"` "
                    + "= tb_jbb.`"+fieldNames[FLD_SKPD_MAIN_ID]+"`\n" +
                    "INNER JOIN `"+PstESPTPD.TBL_ESPTPD+"` tb_tagihan\n" +
                    " ON tb_jbb.`"+fieldNames[FLD_KODE_SKPD]+"` "+
                    " = tb_tagihan.`"+PstESPTPD.fieldNames[PstESPTPD.FLD_KODE_ID_ESPTPD]+"`\n"+
                    "INNER JOIN jenis_ketetapan ketetapan"+
                    " ON ketetapan.JENIS_KETETAPAN_ID = tb_tagihan.TYPE_LAPORAN\n"+
                    "INNER JOIN jenis_pajak pajak"+
                    " ON pajak.OID_JENIS = tb_tagihan.TYPE_PAJAK\n"+
                    "INNER JOIN view_nama_badan bdn"+
                    " ON bdn.BADAN_ID = tb_rekmain.BADAN_ID\n";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String,String> dataJbb = new HashMap<>();
                dataJbb.put("NOSKPDMAIN", rs.getString(1));
                dataJbb.put("NOSKPD", rs.getString(2));
                dataJbb.put("NPWPD", rs.getString(3));
                dataJbb.put("MASSAPAJAK", rs.getString(4));
                dataJbb.put("TAHUNPAJAK", rs.getString(5));
                dataJbb.put("NOWP", rs.getString(6));
                dataJbb.put("NAMA", rs.getString(7));
                dataJbb.put("KETETAPAN", rs.getString(8));
                dataJbb.put("PAJAK", rs.getString(9));
                data.add(dataJbb);
            }
            rs.close();
            return data;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return data;
    }
    
    public static boolean checkRekTurun(String wrClause){
        boolean turun = false;
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT\n" +
                            "*\n" +
                            "FROM\n" +
                            "`reklame_jbb` rekJbb\n" +
                            "INNER JOIN `reklame_skpd_main` rekMain\n" +
                            " ON rekJbb.`SKPD_MAIN_ID` = rekMain.`SKPD_MAIN_ID`\n";
            if (wrClause != null && wrClause.length() > 0) {
                sql = sql + " WHERE " + wrClause;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                turun = true;
            }
            rs.close();
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return turun;
    }
    
    /**
     * list jbb berstatus turun
     * @param limitStart
     * @param recordToGet
     * @param whereClause
     * @param order
     * @return 
     */
    public static ArrayList listJbbJoinPengembalian(int limitStart, int recordToGet, String whereClause, String order){
        ArrayList <HashMap> data =  new ArrayList<HashMap>();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                    "SELECT\n" +
                    "  namabadan.`NPWPD`,\n" +
                    "  namabadan.`NAMA_BADAN`,\n" +
                    "  rekMain.`NOMER_PAJAK`,\n" +
                    "  rekMain.`NOMER_REGISTER`,\n" +
                    "  ketetapan.`JENIS_KETETAPAN_NAME`,\n" +
                    "  namabadan.`ALAMAT_USAHA`,\n" +
                    "  rekMain.`REKLAME_ISI`,\n" +
                    "  rekMain.`LOKASI`,\n" +
                    "  kec.`NAMA_KECAM`,\n" +
                    "  kel.`NAMA_KELURAHAN`,\n" +
                    
                    "  rekkat.`NAMA`,\n" +
                    "  DATE(rekMain.`TANGGAL_MULAI_IJIN`),\n" +
                    "  DATE(rekMain.`TANGGAL_SELESAI_IJIN`),\n" +
                    "  tagihan.`HARUS_DIBAYAR`,\n" +
                    "  IFNULL(DATE(tb_jbb.`JBB_TGL_SETOR`), ''),\n" +
                    "  tb_jbb.`JBB_SETOR`,\n" +
                    "  IFNULL(DATE(tb_jbb.`JBB_TGL_TARIK`), ''),\n" +
                    "  tb_jbb.`JBB_TARIK`,\n" +
                    "  rekMain.`SKPD_MAIN_ID`,\n" +
                    "  DATE(rekMain.`REG_DATE`)," +
                    
                    "  rekMain.`KODE_SKPD`,\n" +
                    "  tagihan.MASA_PAJAK,\n"+
                    "  tagihan.TAHUN_PAJAK,\n"+
                    "  tb_jbb.`JBB_ID`,\n" +
                    "  namabadan.`BADAN_ID`,\n" +
                    "  rekMain.ID_MAIN_SKPD_PARENT\n"+
                    
                    "FROM\n" +
                    "  `reklame_skpd_main` rekMain\n" +
                    "  INNER JOIN `reklame_jbb` tb_jbb\n" +
                    "    ON `rekMain`.`SKPD_MAIN_ID` = tb_jbb.`SKPD_MAIN_ID`\n" +
                    "  INNER JOIN `view_e_sptpd` tagihan\n" +
                    "    ON rekMain.`KODE_SKPD` = tagihan.`KODE_ID_ESPTPD`\n" +
                    "  INNER JOIN `view_nama_badan` namabadan\n" +
                    "    ON tagihan.`ID_NAMA_BADAN` = namabadan.`BADAN_ID`\n" +
                    "  INNER JOIN `tb_usaha` tb_ush\n" +
                    "    ON namabadan.`KODE_JENIS_USAHA` = tb_ush.`NOMOR`\n" +
                    "  INNER JOIN `reklame_permohonan` rekPermo\n" +
                    "    ON `rekMain`.`JENIS_PERMOHONAN` = `rekPermo`.`ID_PERMOHONAN`\n" +
                    "  INNER JOIN `jenis_ketetapan` ketetapan\n" +
                    "    ON `ketetapan`.`JENIS_KETETAPAN_ID` = `tagihan`.`TYPE_LAPORAN`\n" +
                    "  INNER JOIN `reklame_kategori` rekkat\n" +
                    "    ON `rekkat`.`ID_KATEGORI` = rekMain.`ID_KATEGORI`\n";
//                    "  INNER JOIN `reklame_skpd_main` rekmain2\n" +
//                    "    ON rekMain.`SKPD_MAIN_ID` = rekmain2.`ID_MAIN_SKPD_PARENT`\n";
            sql += "INNER JOIN `reklame_skpd_detail` rekdetail\n" +
                    "	on `rekdetail`.`SKPD_MAIN_ID` = rekMain.`SKPD_MAIN_ID`\n";
            sql +=  "inner join  `hr_kecamatan` kec\n" +
                    "	on kec.`ID_KECAM` = rekdetail.`ID_KEC`\n";
            sql +=  "inner join `hr_kelurahan` kel\n" +
                    "	on kel.`ID_KELURAHAN` = rekdetail.`ID_KEL`\n";
//            sql +=  "INNER JOIN `reklame_jbb_return` jbbreturn\n" +
//                    "    ON `jbbreturn`.`ID_SKPD_TURUN` = rekMain.`SKPD_MAIN_ID`";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            sql += " GROUP BY rekMain.SKPD_MAIN_ID";
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String,String> dataJbb = new HashMap<>();
                dataJbb.put("NPWPD", rs.getString(1));
                dataJbb.put("NAMAUSAHA", rs.getString(2));
                dataJbb.put("NOPAJAK", rs.getString(3));
                dataJbb.put("NOREGISTER", rs.getString(4));
                dataJbb.put("KETETAPANNAME", rs.getString(5));
                dataJbb.put("ALAMATUSAHA", rs.getString(6));
                dataJbb.put("REKLMAEISI", rs.getString(7));
                dataJbb.put("LOKASIREK", rs.getString(8));
                dataJbb.put("KEC", rs.getString(9));
                dataJbb.put("KEL", rs.getString(10));
                
                dataJbb.put("KATEGORIREK", rs.getString(11));
                dataJbb.put("MULAIIJIN", rs.getString(12));
                dataJbb.put("AKHIRIJIN", rs.getString(13));
                dataJbb.put("PAJAK", rs.getString(14));
                dataJbb.put("TGLSETOR", rs.getString(15));
                dataJbb.put("JBB", rs.getString(16));
                dataJbb.put("TGLTARIK", rs.getString(17));
                dataJbb.put("JUMLHTARIK", rs.getString(18));
                dataJbb.put("SKPDMAINID", rs.getString(19));
                dataJbb.put("TGLPROSES", rs.getString(20));
                
                dataJbb.put("KODESKPD", rs.getString(21));
                dataJbb.put("MASSAPAJAK", rs.getString(22));
                dataJbb.put("TAHUNPAJAK", rs.getString(23));
                dataJbb.put("JBBID", rs.getString(24));
                dataJbb.put("BADANID", rs.getString(25));
                dataJbb.put("SKPDPARENT", rs.getString(26));
                data.add(dataJbb);
            }
            rs.close();
            return data;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return data;
    }
    
    //inne rjoin view_sptpd,nama_badan,jns usaha,integrasi_pembayaran_phr_bank
    public static ArrayList listJbbSdhPengenbalian(int limitStart, int recordToGet, String whereClause, String order){
        ArrayList <HashMap> data =  new ArrayList<HashMap>();
        DBResultSet dbrs = null;
        try {
            String sql = ""+
                    "SELECT\n" +
                    "  namabadan.`NPWPD`,\n" +
                    "  namabadan.`NAMA_BADAN`,\n" +
                    "  rekMain.`NOMER_PAJAK`,\n" +
                    "  rekMain.`NOMER_REGISTER`,\n" +
                    "  ketetapan.`JENIS_KETETAPAN_NAME`,\n" +
                    "  namabadan.`ALAMAT_USAHA`,\n" +
                    "  rekMain.`REKLAME_ISI`,\n" +
                    "  rekMain.`LOKASI`,\n" +
                    "  kec.`NAMA_KECAM`,\n" +
                    "  kel.`NAMA_KELURAHAN`,\n" +
                    
                    "  rekkat.`NAMA`,\n" +
                    "  DATE(rekMain.`TANGGAL_MULAI_IJIN`),\n" +
                    "  DATE(rekMain.`TANGGAL_SELESAI_IJIN`),\n" +
                    "  tagihan.`HARUS_DIBAYAR`,\n" +
                    "  IFNULL(DATE(tb_jbb.`JBB_TGL_SETOR`), ''),\n" +
                    "  tb_jbb.`JBB_SETOR`,\n" +
                    "  IFNULL(DATE(tb_jbb.`JBB_TGL_TARIK`), ''),\n" +
                    "  tb_jbb.`JBB_TARIK`,\n" +
                    "  rekMain.`SKPD_MAIN_ID`,\n" +
                    "  DATE(rekMain.`REG_DATE`)," +
                    
                    "  rekMain.`KODE_SKPD`,\n" +
                    "  tagihan.MASA_PAJAK,\n"+
                    "  tagihan.TAHUN_PAJAK,\n"+
                    "  tb_jbb.`JBB_ID`,\n" +
                    "  namabadan.`BADAN_ID`,\n" +
                    "  rekMain.ID_MAIN_SKPD_PARENT,\n"+
                    "  jbbreturn.TGL_TARIK,\n"+
                    "  jbbreturn.JMLH_TARIK\n"+
                    
                    "FROM\n" +
                    "  `reklame_skpd_main` rekMain\n" +
                    "  INNER JOIN `reklame_jbb` tb_jbb\n" +
                    "    ON `rekMain`.`SKPD_MAIN_ID` = tb_jbb.`SKPD_MAIN_ID`\n" +
                    "  INNER JOIN `view_e_sptpd` tagihan\n" +
                    "    ON rekMain.`KODE_SKPD` = tagihan.`KODE_ID_ESPTPD`\n" +
                    "  INNER JOIN `view_nama_badan` namabadan\n" +
                    "    ON tagihan.`ID_NAMA_BADAN` = namabadan.`BADAN_ID`\n" +
                    "  INNER JOIN `tb_usaha` tb_ush\n" +
                    "    ON namabadan.`KODE_JENIS_USAHA` = tb_ush.`NOMOR`\n" +
                    "  INNER JOIN `reklame_permohonan` rekPermo\n" +
                    "    ON `rekMain`.`JENIS_PERMOHONAN` = `rekPermo`.`ID_PERMOHONAN`\n" +
                    "  INNER JOIN `jenis_ketetapan` ketetapan\n" +
                    "    ON `ketetapan`.`JENIS_KETETAPAN_ID` = `tagihan`.`TYPE_LAPORAN`\n" +
                    "  INNER JOIN `reklame_kategori` rekkat\n" +
                    "    ON `rekkat`.`ID_KATEGORI` = rekMain.`ID_KATEGORI`\n";
//                    "  INNER JOIN `reklame_skpd_main` rekmain2\n" +
//                    "    ON rekMain.`SKPD_MAIN_ID` = rekmain2.`ID_MAIN_SKPD_PARENT`\n";
            sql += "INNER JOIN `reklame_skpd_detail` rekdetail\n" +
                    "	on `rekdetail`.`SKPD_MAIN_ID` = rekMain.`SKPD_MAIN_ID`\n";
            sql +=  "inner join  `hr_kecamatan` kec\n" +
                    "	on kec.`ID_KECAM` = rekdetail.`ID_KEC`\n";
            sql +=  "inner join `hr_kelurahan` kel\n" +
                    "	on kel.`ID_KELURAHAN` = rekdetail.`ID_KEL`\n";
            sql +=  "INNER JOIN `reklame_jbb_return` jbbreturn\n" +
                    "    ON `jbbreturn`.`ID_SKPD_TURUN` = rekMain.`SKPD_MAIN_ID`";
            if (whereClause != null && whereClause.length() > 0) {
                sql = sql + " WHERE " + whereClause;
            }
            sql += " GROUP BY rekMain.SKPD_MAIN_ID";
            if (order != null && order.length() > 0) {
                sql = sql + " ORDER BY " + order;
            }
            if (limitStart == 0 && recordToGet == 0) {
                sql = sql + "";
            } else {
                sql = sql + " LIMIT " + limitStart + "," + recordToGet;
            }
            dbrs = DBHandler.execQueryResult(sql);
            ResultSet rs = dbrs.getResultSet();
            while (rs.next()) {
                HashMap<String,String> dataJbb = new HashMap<>();
                dataJbb.put("NPWPD", rs.getString(1));
                dataJbb.put("NAMAUSAHA", rs.getString(2));
                dataJbb.put("NOPAJAK", rs.getString(3));
                dataJbb.put("NOREGISTER", rs.getString(4));
                dataJbb.put("KETETAPANNAME", rs.getString(5));
                dataJbb.put("ALAMATUSAHA", rs.getString(6));
                dataJbb.put("REKLMAEISI", rs.getString(7));
                dataJbb.put("LOKASIREK", rs.getString(8));
                dataJbb.put("KEC", rs.getString(9));
                dataJbb.put("KEL", rs.getString(10));
                
                dataJbb.put("KATEGORIREK", rs.getString(11));
                dataJbb.put("MULAIIJIN", rs.getString(12));
                dataJbb.put("AKHIRIJIN", rs.getString(13));
                dataJbb.put("PAJAK", rs.getString(14));
                dataJbb.put("TGLSETOR", rs.getString(15));
                dataJbb.put("JBB", rs.getString(16));
                dataJbb.put("TGLTARIK", rs.getString(17));
                dataJbb.put("JUMLHTARIK", rs.getString(18));
                dataJbb.put("SKPDMAINID", rs.getString(19));
                dataJbb.put("TGLPROSES", rs.getString(20));
                
                dataJbb.put("KODESKPD", rs.getString(21));
                dataJbb.put("MASSAPAJAK", rs.getString(22));
                dataJbb.put("TAHUNPAJAK", rs.getString(23));
                dataJbb.put("JBBID", rs.getString(24));
                dataJbb.put("BADANID", rs.getString(25));
                dataJbb.put("SKPDPARENT", rs.getString(26));
                dataJbb.put("TGLTARIKJBB", rs.getString(27));
                dataJbb.put("JMLHTARIKJBB", rs.getString(28));
                data.add(dataJbb);
            }
            rs.close();
            return data;
        } catch (Exception e) {
            System.out.println(e);
        } finally {
            DBResultSet.close(dbrs);
        }
        return data;
    }
}
