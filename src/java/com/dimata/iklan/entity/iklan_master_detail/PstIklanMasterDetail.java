package com.dimata.iklan.entity.iklan_master_detail;


import java.sql.*;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.util.Vector;

public class PstIklanMasterDetail extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

    public static final String TBL_IKLAN_MASTER_DETAIL = "reklame_master_detail";
    public static final int FLD_REK_DETAIL_ID = 0;
    public static final int FLD_REK_MAIN_ID = 1;
    public static final int FLD_PERIODE_ID = 2;
    public static final int FLD_SATUAN_ID = 3;
    public static final int FLD_NILAI_STRATEGIS = 4;
    public static final int FLD_NJOP = 5;
    public static final int FLD_NILAI_SEWA = 6;
    public static final int FLD_TARIF = 7;
    public static final int FLD_JUMLAH_PAJAK = 8;
    public static final int FLD_REG_DATE = 9;
    public static final int FLD_EDIT_DATE = 10;

    public static String[] fieldNames = {
        "REK_DETAIL_ID",
        "REK_MAIN_ID",
        "PERIODE_ID",
        "SATUAN_ID",
        "NILAI_STRATEGIS",
        "NJOP",
        "NILAI_SEWA",
        "TARIF",
        "JUMLAH_PAJAK",
        "REG_DATE",
        "EDIT_DATE"
    };

    public static int[] fieldTypes = {
        TYPE_LONG + TYPE_PK + TYPE_ID,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_LONG,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_FLOAT,
        TYPE_DATE,
        TYPE_DATE
    };

    public PstIklanMasterDetail() {
    }

    public PstIklanMasterDetail(int i) throws DBException {
        super(new PstIklanMasterDetail());
    }

    public PstIklanMasterDetail(String sOid) throws DBException {
        super(new PstIklanMasterDetail(0));
        if (!locate(sOid)) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        } else {
            return;
        }
    }

    public PstIklanMasterDetail(long lOid) throws DBException {
        super(new PstIklanMasterDetail(0));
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
        return TBL_IKLAN_MASTER_DETAIL;
    }

    public String[] getFieldNames() {
        return fieldNames;
    }

    public int[] getFieldTypes() {
        return fieldTypes;
    }

    public String getPersistentName() {
        return new PstIklanMasterDetail().getClass().getName();
    }

    public static IklanMasterDetail fetchExc(long oid) throws DBException {
        try {
            IklanMasterDetail entIklanMasterDetail = new IklanMasterDetail();
            PstIklanMasterDetail pstIklanMasterDetail = new PstIklanMasterDetail(oid);
            entIklanMasterDetail.setOID(oid);
            entIklanMasterDetail.setRek_main_id(pstIklanMasterDetail.getLong(FLD_REK_MAIN_ID));
            entIklanMasterDetail.setPeriode_id(pstIklanMasterDetail.getLong(FLD_PERIODE_ID));
            entIklanMasterDetail.setSatuan_id(pstIklanMasterDetail.getLong(FLD_SATUAN_ID));
            entIklanMasterDetail.setNilai_strategis(pstIklanMasterDetail.getdouble(FLD_NILAI_STRATEGIS));
            entIklanMasterDetail.setNjop(pstIklanMasterDetail.getdouble(FLD_NJOP));
            entIklanMasterDetail.setNilai_sewa(pstIklanMasterDetail.getdouble(FLD_NILAI_SEWA));
            entIklanMasterDetail.setTarif(pstIklanMasterDetail.getdouble(FLD_TARIF));
            entIklanMasterDetail.setJumlahPajak(pstIklanMasterDetail.getdouble(FLD_JUMLAH_PAJAK));
            entIklanMasterDetail.setReg_date(pstIklanMasterDetail.getDate(FLD_REG_DATE));
            entIklanMasterDetail.setEdit_date(pstIklanMasterDetail.getDate(FLD_EDIT_DATE));
            return entIklanMasterDetail;
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstIklanMasterDetail(0), DBException.UNKNOWN);
        }
    }

    public long fetchExc(Entity entity) throws Exception {
        IklanMasterDetail entIklanMasterDetail = fetchExc(entity.getOID());
        entity = (Entity) entIklanMasterDetail;
        return entIklanMasterDetail.getOID();
    }

    public static synchronized long updateExc(IklanMasterDetail entIklanMasterDetail) throws DBException {
        try {
            if (entIklanMasterDetail.getOID() != 0) {
                PstIklanMasterDetail pstIklanMasterDetail = new PstIklanMasterDetail(entIklanMasterDetail.getOID());
                pstIklanMasterDetail.setLong(FLD_REK_MAIN_ID, entIklanMasterDetail.getRek_main_id());
                pstIklanMasterDetail.setLong(FLD_PERIODE_ID, entIklanMasterDetail.getPeriode_id());
                pstIklanMasterDetail.setLong(FLD_SATUAN_ID, entIklanMasterDetail.getSatuan_id());
                pstIklanMasterDetail.setDouble(FLD_NILAI_STRATEGIS, entIklanMasterDetail.getNilai_strategis());
                pstIklanMasterDetail.setDouble(FLD_NJOP, entIklanMasterDetail.getNjop());
                pstIklanMasterDetail.setDouble(FLD_NILAI_SEWA, entIklanMasterDetail.getNilai_sewa());
                pstIklanMasterDetail.setDouble(FLD_TARIF, entIklanMasterDetail.getTarif());
                pstIklanMasterDetail.setDouble(FLD_JUMLAH_PAJAK, entIklanMasterDetail.getJumlahPajak());
                //pstIklanMasterDetail.setDate(FLD_REG_DATE, entIklanMasterDetail.getReg_date());
                pstIklanMasterDetail.setDate(FLD_EDIT_DATE, entIklanMasterDetail.getEdit_date());
                pstIklanMasterDetail.update();
                return entIklanMasterDetail.getOID();
            }
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstIklanMasterDetail(0), DBException.UNKNOWN);
        }
        return 0;
    }

    public long updateExc(Entity entity) throws Exception {
        return updateExc((IklanMasterDetail) entity);
    }

    public static synchronized long deleteExc(long oid) throws DBException {
        try {
            PstIklanMasterDetail pstIklanMasterDetail = new PstIklanMasterDetail(oid);
            pstIklanMasterDetail.delete();
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstIklanMasterDetail(0), DBException.UNKNOWN);
        }
        return oid;
    }
    
    //delete by  main_id
    public static synchronized long deleteMainId(String whereClause) throws DBException {
       String sql = "";
        try {
            sql = "DELETE FROM "+PstIklanMasterDetail.TBL_IKLAN_MASTER_DETAIL+" "
                    + "WHERE "+whereClause;
            DBHandler.execUpdate(sql);
        }catch (Exception e) {
            throw new DBException(new PstIklanMasterDetail(0), DBException.UNKNOWN);
        }
        return 1;
    }

    public long deleteExc(Entity entity) throws Exception {
        if (entity == null) {
            throw new DBException(this, DBException.RECORD_NOT_FOUND);
        }
        return deleteExc(entity.getOID());
    }

    public static synchronized long insertExc(IklanMasterDetail entIklanMasterDetail) throws DBException {
        try {
            PstIklanMasterDetail pstIklanMasterDetail = new PstIklanMasterDetail(0);
            pstIklanMasterDetail.setLong(FLD_REK_MAIN_ID, entIklanMasterDetail.getRek_main_id());
            pstIklanMasterDetail.setLong(FLD_PERIODE_ID, entIklanMasterDetail.getPeriode_id());
            pstIklanMasterDetail.setLong(FLD_SATUAN_ID, entIklanMasterDetail.getSatuan_id());
            pstIklanMasterDetail.setDouble(FLD_NILAI_STRATEGIS, entIklanMasterDetail.getNilai_strategis());
            pstIklanMasterDetail.setDouble(FLD_NJOP, entIklanMasterDetail.getNjop());
            pstIklanMasterDetail.setDouble(FLD_NILAI_SEWA, entIklanMasterDetail.getNilai_sewa());
            pstIklanMasterDetail.setDouble(FLD_TARIF, entIklanMasterDetail.getTarif());
            pstIklanMasterDetail.setDouble(FLD_JUMLAH_PAJAK, entIklanMasterDetail.getJumlahPajak());
            pstIklanMasterDetail.setDate(FLD_REG_DATE, entIklanMasterDetail.getReg_date());
            pstIklanMasterDetail.setDate(FLD_EDIT_DATE, entIklanMasterDetail.getEdit_date());
            pstIklanMasterDetail.insert();
            entIklanMasterDetail.setOID(pstIklanMasterDetail.getlong(FLD_REK_DETAIL_ID));
        } catch (DBException dbe) {
            throw dbe;
        } catch (Exception e) {
            throw new DBException(new PstIklanMasterDetail(0), DBException.UNKNOWN);
        }
        return entIklanMasterDetail.getOID();
    }

    public long insertExc(Entity entity) throws Exception {
        return insertExc((IklanMasterDetail) entity);
    }

    public static void resultToObject(ResultSet rs, IklanMasterDetail entIklanMasterDetail) {
        try {
            entIklanMasterDetail.setOID(rs.getLong(PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_DETAIL_ID]));
            entIklanMasterDetail.setRek_main_id(rs.getLong(PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_MAIN_ID]));
            entIklanMasterDetail.setPeriode_id(rs.getLong(PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_PERIODE_ID]));
            entIklanMasterDetail.setSatuan_id(rs.getLong(PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_SATUAN_ID]));
            entIklanMasterDetail.setNilai_strategis(rs.getDouble(PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NILAI_STRATEGIS]));
            entIklanMasterDetail.setNjop(rs.getDouble(PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NJOP]));
            entIklanMasterDetail.setNilai_sewa(rs.getDouble(PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_NILAI_SEWA]));
            entIklanMasterDetail.setTarif(rs.getDouble(PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_TARIF]));
            entIklanMasterDetail.setJumlahPajak(rs.getDouble(PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_JUMLAH_PAJAK]));
            entIklanMasterDetail.setReg_date(rs.getDate(PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REG_DATE]));
            entIklanMasterDetail.setEdit_date(rs.getDate(PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_EDIT_DATE]));
        } catch (Exception e) {
        }
    }

    public static Vector listAll() {
        return list(0, 500, "", "");
    }

    public static Vector list(int limitStart, int recordToGet, String whereClause, String order) {
        Vector lists = new Vector();
        DBResultSet dbrs = null;
        try {
            String sql = "SELECT * FROM " + TBL_IKLAN_MASTER_DETAIL;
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
                IklanMasterDetail entIklanMasterDetail = new IklanMasterDetail();
                resultToObject(rs, entIklanMasterDetail);
                lists.add(entIklanMasterDetail);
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

    public static boolean checkOID(long entIklanMasterDetailId) {
        DBResultSet dbrs = null;
        boolean result = false;
        try {
            String sql = "SELECT * FROM " + TBL_IKLAN_MASTER_DETAIL + " WHERE "
                    + PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_DETAIL_ID] + " = " + entIklanMasterDetailId;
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
            String sql = "SELECT COUNT(" + PstIklanMasterDetail.fieldNames[PstIklanMasterDetail.FLD_REK_DETAIL_ID] + ") FROM " + TBL_IKLAN_MASTER_DETAIL;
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
                    IklanMasterDetail entIklanMasterDetail = (IklanMasterDetail) list.get(ls);
                    if (oid == entIklanMasterDetail.getOID()) {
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
}
