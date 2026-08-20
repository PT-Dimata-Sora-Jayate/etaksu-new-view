package com.dimata.wpupload.entity.history;
import com.dimata.util.lang.I_Language;
import com.dimata.qdep.db.*;
import com.dimata.qdep.entity.*;
import com.dimata.util.Command;
import java.sql.ResultSet;
import java.util.Vector;

public class PstHistory extends DBHandler implements I_DBInterface, I_DBType, I_PersintentExc, I_Language {

   public static final String TBL_HISTORY = "doc_log_history";
   public static final int FLD_LOG_ID = 0;
   public static final int FLD_LOG_DOCUMENT_ID = 1;
   public static final int FLD_LOG_USER_ID = 2;
   public static final int FLD_LOG_LOGIN_NAME = 3;
   public static final int FLD_LOG_DOCUMENT_NUMBER = 4;
   public static final int FLD_LOG_DOCUMENT_TYPE = 5;
   public static final int FLD_LOG_USER_ACTION = 6;
   public static final int FLD_LOG_OPEN_URL = 7;
   public static final int FLD_LOG_UPDATE_DATE = 8;
   public static final int FLD_LOG_APPLICATION = 9;
   public static final int FLD_LOG_DETAIL = 10;

   public static String[] fieldNames = {
      "LOG_ID",
      "LOG_DOCUMENT_ID",
      "LOG_USER_ID",
      "LOG_LOGIN_NAME",
      "LOG_DOCUMENT_NUMBER",
      "LOG_DOCUMENT_TYPE",
      "LOG_USER_ACTION",
      "LOG_OPEN_URL",
      "LOG_UPDATE_DATE",
      "LOG_APPLICATION",
      "LOG_DETAIL"
   };

   public static int[] fieldTypes = {
      TYPE_LONG,
      TYPE_LONG,
      TYPE_LONG,
      TYPE_STRING,
      TYPE_STRING,
      TYPE_STRING,
      TYPE_STRING,
      TYPE_STRING,
      TYPE_DATE,
      TYPE_STRING,
      TYPE_STRING
   };

   public PstHistory() {
   }

   public PstHistory(int i) throws DBException {
      super(new PstHistory());
   }

   public PstHistory(String sOid) throws DBException {
      super(new PstHistory(0));
      if(!locate(sOid))
         throw new DBException(this, DBException.RECORD_NOT_FOUND);
      else
         return;
   }

   public PstHistory(long lOid) throws DBException {
      super(new PstHistory(0));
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
      return TBL_HISTORY;
   }

   public String[] getFieldNames() {
      return fieldNames;
   }

   public int[] getFieldTypes() {
      return fieldTypes;
   }

   public String getPersistentName() {
      return new PstHistory().getClass().getName();
   }

   public static History fetchExc(long oid) throws DBException {
      try {
         History entHistory = new History();
         PstHistory pstHistory = new PstHistory(oid);
         entHistory.setOID(oid);
         entHistory.setLOG_DOCUMENT_ID(pstHistory.getLong(FLD_LOG_DOCUMENT_ID));
         entHistory.setLOG_USER_ID(pstHistory.getLong(FLD_LOG_USER_ID));
         entHistory.setLOG_LOGIN_NAME(pstHistory.getString(FLD_LOG_LOGIN_NAME));
         entHistory.setLOG_DOCUMENT_NUMBER(pstHistory.getString(FLD_LOG_DOCUMENT_NUMBER));
         entHistory.setLOG_DOCUMENT_TYPE(pstHistory.getString(FLD_LOG_DOCUMENT_TYPE));
         entHistory.setLOG_USER_ACTION(pstHistory.getString(FLD_LOG_USER_ACTION));
         entHistory.setLOG_OPEN_URL(pstHistory.getString(FLD_LOG_OPEN_URL));
         entHistory.setLOG_UPDATE_DATE(pstHistory.getDate(FLD_LOG_UPDATE_DATE));
         entHistory.setLOG_APPLICATION(pstHistory.getString(FLD_LOG_APPLICATION));
         entHistory.setLOG_DETAIL(pstHistory.getString(FLD_LOG_DETAIL));
         return entHistory;
      } catch (DBException dbe) {
         throw dbe;
      } catch (Exception e) {
         throw new DBException(new PstHistory(0), DBException.UNKNOWN);
      }
   }

   public long fetchExc(Entity entity) throws Exception {
      History entHistory = fetchExc(entity.getOID());
      entity = (Entity) entHistory;
      return entHistory.getOID();
   }

   public static synchronized long updateExc(History entHistory) throws DBException {
      try {
         if (entHistory.getOID() != 0) {
            PstHistory pstHistory = new PstHistory(entHistory.getOID());
            pstHistory.setLong(FLD_LOG_DOCUMENT_ID, entHistory.getLOG_DOCUMENT_ID());
            pstHistory.setLong(FLD_LOG_USER_ID, entHistory.getLOG_USER_ID());
            pstHistory.setString(FLD_LOG_LOGIN_NAME, entHistory.getLOG_LOGIN_NAME());
            pstHistory.setString(FLD_LOG_DOCUMENT_NUMBER, entHistory.getLOG_DOCUMENT_NUMBER());
            pstHistory.setString(FLD_LOG_DOCUMENT_TYPE, entHistory.getLOG_DOCUMENT_TYPE());
            pstHistory.setString(FLD_LOG_USER_ACTION, entHistory.getLOG_USER_ACTION());
            pstHistory.setString(FLD_LOG_OPEN_URL, entHistory.getLOG_OPEN_URL());
            pstHistory.setDate(FLD_LOG_UPDATE_DATE, entHistory.getLOG_UPDATE_DATE());
            pstHistory.setString(FLD_LOG_APPLICATION, entHistory.getLOG_APPLICATION());
            pstHistory.setString(FLD_LOG_DETAIL, entHistory.getLOG_DETAIL());
            pstHistory.update();
            return entHistory.getOID();
         }
      } catch (DBException dbe) {
         throw dbe;
      } catch (Exception e) {
         throw new DBException(new PstHistory(0), DBException.UNKNOWN);
      }
      return 0;
   }

   public long updateExc(Entity entity) throws Exception {
      return updateExc((History) entity);
   }

   public static synchronized long deleteExc(long oid) throws DBException {
   try {
   PstHistory pstHistory = new PstHistory(oid);
   pstHistory.delete();
   } catch (DBException dbe) {
   throw dbe;
   } catch (Exception e) {
   throw new DBException(new PstHistory(0), DBException.UNKNOWN);
   }
   return oid;
   }

   public long deleteExc(Entity entity) throws Exception {
   if (entity == null) {   throw new DBException(this, DBException.RECORD_NOT_FOUND);
   }   return deleteExc(entity.getOID());
   }

   public static synchronized long insertExc(History entHistory) throws DBException
   {
   try {
   PstHistory pstHistory = new PstHistory(0);
            pstHistory.setLong(FLD_LOG_DOCUMENT_ID, entHistory.getLOG_DOCUMENT_ID());
            pstHistory.setLong(FLD_LOG_USER_ID, entHistory.getLOG_USER_ID());
            pstHistory.setString(FLD_LOG_LOGIN_NAME, entHistory.getLOG_LOGIN_NAME());
            pstHistory.setString(FLD_LOG_DOCUMENT_NUMBER, entHistory.getLOG_DOCUMENT_NUMBER());
            pstHistory.setString(FLD_LOG_DOCUMENT_TYPE, entHistory.getLOG_DOCUMENT_TYPE());
            pstHistory.setString(FLD_LOG_USER_ACTION, entHistory.getLOG_USER_ACTION());
            pstHistory.setString(FLD_LOG_OPEN_URL, entHistory.getLOG_OPEN_URL());
            pstHistory.setDate(FLD_LOG_UPDATE_DATE, entHistory.getLOG_UPDATE_DATE());
            pstHistory.setString(FLD_LOG_APPLICATION, entHistory.getLOG_APPLICATION());
            pstHistory.setString(FLD_LOG_DETAIL, entHistory.getLOG_DETAIL());
   pstHistory.insert();
   entHistory.setOID(pstHistory.getLong(FLD_LOG_ID));
   } catch (DBException dbe) {
   throw dbe;
   } catch (Exception e) {
   throw new DBException(new PstHistory(0), DBException.UNKNOWN);
   }
   return entHistory.getOID();
   }
   public long insertExc(Entity entity) throws Exception {
   return insertExc((History) entity);
   }
   public static void resultToObject(ResultSet rs, History entHistory) {
   try {
            entHistory.setOID(rs.getLong(PstHistory.fieldNames[PstHistory.FLD_LOG_ID]));
            entHistory.setLOG_DOCUMENT_ID(rs.getLong(PstHistory.fieldNames[PstHistory.FLD_LOG_DOCUMENT_ID]));
            entHistory.setLOG_USER_ID(rs.getLong(PstHistory.fieldNames[PstHistory.FLD_LOG_USER_ID]));
            entHistory.setLOG_LOGIN_NAME(rs.getString(PstHistory.fieldNames[PstHistory.FLD_LOG_LOGIN_NAME]));
            entHistory.setLOG_DOCUMENT_NUMBER(rs.getString(PstHistory.fieldNames[PstHistory.FLD_LOG_DOCUMENT_NUMBER]));
            entHistory.setLOG_DOCUMENT_TYPE(rs.getString(PstHistory.fieldNames[PstHistory.FLD_LOG_DOCUMENT_TYPE]));
            entHistory.setLOG_USER_ACTION(rs.getString(PstHistory.fieldNames[PstHistory.FLD_LOG_USER_ACTION]));
            entHistory.setLOG_OPEN_URL(rs.getString(PstHistory.fieldNames[PstHistory.FLD_LOG_OPEN_URL]));
            entHistory.setLOG_UPDATE_DATE(rs.getDate(PstHistory.fieldNames[PstHistory.FLD_LOG_UPDATE_DATE]));
            entHistory.setLOG_APPLICATION(rs.getString(PstHistory.fieldNames[PstHistory.FLD_LOG_APPLICATION]));
            entHistory.setLOG_DETAIL(rs.getString(PstHistory.fieldNames[PstHistory.FLD_LOG_DETAIL]));
   } catch (Exception e) {
   }
   }
public static Vector listAll() {return list(0, 500, "", "");
}

public static Vector list(int limitStart, int recordToGet, String whereClause, String order) {
Vector lists = new Vector();
DBResultSet dbrs = null;
try {
String sql = "SELECT * FROM " + TBL_HISTORY;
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
History entHistory = new History();
resultToObject(rs, entHistory);
lists.add(entHistory);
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

public static boolean checkOID(long entHistoryId) {
DBResultSet dbrs = null;
boolean result = false;
try {
String sql = "SELECT * FROM " + TBL_HISTORY + " WHERE "
+ PstHistory.fieldNames[PstHistory.FLD_LOG_ID] + " = " + entHistoryId;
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
String sql = "SELECT COUNT(" + PstHistory.fieldNames[PstHistory.FLD_LOG_ID] + ") FROM " + TBL_HISTORY;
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
History entHistory = (History) list.get(ls);
if (oid == entHistory.getOID()) {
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
