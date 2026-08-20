package com.dimata.wpupload.entity.sysprop;

import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.sql.ResultSet;
import java.util.Vector;

public class PstSysprop extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

   public static final String TBL_SYSPROP = "Sysprop";
   public static final int FLD_SYSPROP_ID = 0;
   public static final int FLD_NAME = 1;
   public static final int FLD_VALUEPROP = 2;
   public static final int FLD_VALTYPE = 3;
   public static final int FLD_GROUPPROP = 4;
   public static final int FLD_DISTYPE = 5;
   public static final int FLD_NOTE = 6;
   public static final int FLD_PO_TYPE = 7;
   public static final int FLD_LAST_UPDATE = 8;

   public static String[] fieldNames = {
      "SYSPROP_ID",
      "NAME",
      "VALUEPROP",
      "VALTYPE",
      "GROUPPROP",
      "DISTYPE",
      "NOTE",
      "PO_TYPE",
      "LAST_UPDATE"
   };

   public static int[] fieldTypes = {
      TYPE_LONG,
      TYPE_STRING,
      TYPE_STRING,
      TYPE_STRING,
      TYPE_STRING,
      TYPE_STRING,
      TYPE_STRING,
      TYPE_INT,
      TYPE_TIMESTAMP
   };

   public PstSysprop() {
   }

   public PstSysprop(int i) throws DBException {
      super(new PstSysprop());
   }

   public PstSysprop(String sOid) throws DBException {
      super(new PstSysprop(0));
      if(!locate(sOid))
         throw new DBException(this, DBException.RECORD_NOT_FOUND);
      else
         return;
   }

   public PstSysprop(long lOid) throws DBException {
      super(new PstSysprop(0));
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

   public int getFieldSize() {
      return fieldNames.length;
   }

   public String getTableName() {
      return TBL_SYSPROP;
   }

   public String[] getFieldNames() {
      return fieldNames;
   }

   public int[] getFieldTypes() {
      return fieldTypes;
   }

   public String getPersistentName() {
      return new PstSysprop().getClass().getName();
   }

   public static Sysprop fetchExc(long oid) throws DBException {
      try {
         Sysprop entSysprop = new Sysprop();
         PstSysprop pstSysprop = new PstSysprop(oid);
         entSysprop.setOID(oid);
         entSysprop.setNAME(pstSysprop.getString(FLD_NAME));
         entSysprop.setVALUEPROP(pstSysprop.getString(FLD_VALUEPROP));
         entSysprop.setVALTYPE(pstSysprop.getString(FLD_VALTYPE));
         entSysprop.setGROUPPROP(pstSysprop.getString(FLD_GROUPPROP));
         entSysprop.setDISTYPE(pstSysprop.getString(FLD_DISTYPE));
         entSysprop.setNOTE(pstSysprop.getString(FLD_NOTE));
         entSysprop.setPO_TYPE(pstSysprop.getInt(FLD_PO_TYPE));
         entSysprop.setLAST_UPDATE(pstSysprop.getDate(FLD_LAST_UPDATE));
         return entSysprop;
      } catch (DBException dbe) {
         throw dbe;
      } catch (Exception e) {
         throw new DBException(new PstSysprop(0), DBException.UNKNOWN);
      }
   }

   public long fetchExc(Entity entity) throws Exception {
      Sysprop entSysprop = fetchExc(entity.getOID());
      entity = (Entity) entSysprop;
      return entSysprop.getOID();
   }

   public static synchronized long updateExc(Sysprop entSysprop) throws DBException {
      try {
         if (entSysprop.getOID() != 0) {
            PstSysprop pstSysprop = new PstSysprop(entSysprop.getOID());
            pstSysprop.setString(FLD_NAME, entSysprop.getNAME());
            pstSysprop.setString(FLD_VALUEPROP, entSysprop.getVALUEPROP());
            pstSysprop.setString(FLD_VALTYPE, entSysprop.getVALTYPE());
            pstSysprop.setString(FLD_GROUPPROP, entSysprop.getGROUPPROP());
            pstSysprop.setString(FLD_DISTYPE, entSysprop.getDISTYPE());
            pstSysprop.setString(FLD_NOTE, entSysprop.getNOTE());
            pstSysprop.setInt(FLD_PO_TYPE, entSysprop.getPO_TYPE());
            pstSysprop.setDate(FLD_LAST_UPDATE, entSysprop.getLAST_UPDATE());
            pstSysprop.update();
            return entSysprop.getOID();
         }
      } catch (DBException dbe) {
         throw dbe;
      } catch (Exception e) {
         throw new DBException(new PstSysprop(0), DBException.UNKNOWN);
      }
      return 0;
   }

   public long updateExc(Entity entity) throws Exception {
      return updateExc((Sysprop) entity);
   }

   public static synchronized long deleteExc(long oid) throws DBException {
   try {
   PstSysprop pstSysprop = new PstSysprop(oid);
   pstSysprop.delete();
   } catch (DBException dbe) {
   throw dbe;
   } catch (Exception e) {
   throw new DBException(new PstSysprop(0), DBException.UNKNOWN);
   }
   return oid;
   }

   public long deleteExc(Entity entity) throws Exception {
   if (entity == null) {   throw new DBException(this, DBException.RECORD_NOT_FOUND);
   }   return deleteExc(entity.getOID());
   }

   public static synchronized long insertExc(Sysprop entSysprop) throws DBException
   {
   try {
   PstSysprop pstSysprop = new PstSysprop(0);
            pstSysprop.setString(FLD_NAME, entSysprop.getNAME());
            pstSysprop.setString(FLD_VALUEPROP, entSysprop.getVALUEPROP());
            pstSysprop.setString(FLD_VALTYPE, entSysprop.getVALTYPE());
            pstSysprop.setString(FLD_GROUPPROP, entSysprop.getGROUPPROP());
            pstSysprop.setString(FLD_DISTYPE, entSysprop.getDISTYPE());
            pstSysprop.setString(FLD_NOTE, entSysprop.getNOTE());
            pstSysprop.setInt(FLD_PO_TYPE, entSysprop.getPO_TYPE());
            pstSysprop.setDate(FLD_LAST_UPDATE, entSysprop.getLAST_UPDATE());
   pstSysprop.insert();
   entSysprop.setOID(pstSysprop.getLong(FLD_SYSPROP_ID));
   } catch (DBException dbe) {
   throw dbe;
   } catch (Exception e) {
   throw new DBException(new PstSysprop(0), DBException.UNKNOWN);
   }
   return entSysprop.getOID();
   }
   public long insertExc(Entity entity) throws Exception {
   return insertExc((Sysprop) entity);
   }
   public static void resultToObject(ResultSet rs, Sysprop entSysprop) {
   try {
         entSysprop.setOID(rs.getLong(PstSysprop.fieldNames[PstSysprop.FLD_SYSPROP_ID]));
            entSysprop.setNAME(rs.getString(PstSysprop.fieldNames[PstSysprop.FLD_NAME]));
            entSysprop.setVALUEPROP(rs.getString(PstSysprop.fieldNames[PstSysprop.FLD_VALUEPROP]));
            entSysprop.setVALTYPE(rs.getString(PstSysprop.fieldNames[PstSysprop.FLD_VALTYPE]));
            entSysprop.setGROUPPROP(rs.getString(PstSysprop.fieldNames[PstSysprop.FLD_GROUPPROP]));
            entSysprop.setDISTYPE(rs.getString(PstSysprop.fieldNames[PstSysprop.FLD_DISTYPE]));
            entSysprop.setNOTE(rs.getString(PstSysprop.fieldNames[PstSysprop.FLD_NOTE]));
            entSysprop.setPO_TYPE(rs.getInt(PstSysprop.fieldNames[PstSysprop.FLD_PO_TYPE]));
            entSysprop.setLAST_UPDATE(rs.getDate(PstSysprop.fieldNames[PstSysprop.FLD_LAST_UPDATE]));
   } catch (Exception e) {
   }
   }
public static Vector listAll() {return list(0, 500, "", "");
}

public static Vector list(int limitStart, int recordToGet, String whereClause, String order) {
Vector lists = new Vector();
DBResultSet dbrs = null;
try {
String sql = "SELECT * FROM " + TBL_SYSPROP;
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
Sysprop entSysprop = new Sysprop();
resultToObject(rs, entSysprop);
lists.add(entSysprop);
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

public static boolean checkOID(long entSyspropId) {
DBResultSet dbrs = null;
boolean result = false;
try {
String sql = "SELECT * FROM " + TBL_SYSPROP + " WHERE "
+ PstSysprop.fieldNames[PstSysprop.FLD_SYSPROP_ID] + " = " + entSyspropId;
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
String sql = "SELECT COUNT(" + PstSysprop.fieldNames[PstSysprop.FLD_SYSPROP_ID] + ") FROM " + TBL_SYSPROP;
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
Sysprop entSysprop = (Sysprop) list.get(ls);
if (oid == entSysprop.getOID()) {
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