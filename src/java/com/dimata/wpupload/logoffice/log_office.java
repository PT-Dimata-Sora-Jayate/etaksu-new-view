/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.logoffice;
  
import com.dimata.common.entity.logger.LogSysHistory;
import com.dimata.common.entity.logger.PstLogSysHistory;
import com.dimata.qdep.db.DBException;
import com.dimata.saras.entity.admin.AppUser;
import com.dimata.saras.entity.admin.PstAppUser;
import com.dimata.util.Formater;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author Asus
 */
public class log_office {
    int status = 0;
    public static final String APP = "ITAXSU";
    Date now = new Date();
    
    /**
     * untuk history update data
     * @param id_data
     * @param log_ditail
     * @param d_type
     * @param user_name
     * @param url
     * @param userOID 
     */
    public  void updatetLog(long id_data,String log_ditail,String d_type,String user_name,String url,long userOID){
            AppUser user = PstAppUser.fetch(userOID);
            LogSysHistory logSysHistory = new LogSysHistory();
            
            logSysHistory.setLogDocumentId(id_data);
            logSysHistory.setLogDocumentNumber(String.valueOf(id_data));
            //logSysHistory.setLogDocumentStatus(main.getArApMainStatus());
            logSysHistory.setLogDocumentType(d_type);
            logSysHistory.setLogLoginName(user.getFullName());
            logSysHistory.setLogOpenUrl(url);
            logSysHistory.setLogUpdateDate(now);
            logSysHistory.setLogUserAction("UPDATE");
            logSysHistory.setLogUserId(userOID);
            logSysHistory.setLogApplication(APP);
            logSysHistory.setLogDetail(log_ditail);

            try {
              long rOid = PstLogSysHistory.insertExc(logSysHistory);
              //status = (rOid != 0) ? STATUS_SUCCESS : STATUS_FAILED;
            } catch (DBException ex) {
              
            }
    }   
    
    /**
     * untuk insert histori insert data
     * @param log_ditail -> detail log
     * @param id_data 
     * @param d_type
     * @param user_name
     * @param url 
     * @param userOID 
     */
    public  void insertLog(long log_ditail,String id_data,String d_type,String user_name,String url,long userOID){
        AppUser user = PstAppUser.fetch(userOID);
        
        LogSysHistory logSysHistory = new LogSysHistory();
        logSysHistory.setLogDocumentId(log_ditail);
        logSysHistory.setLogDocumentNumber(String.valueOf(log_ditail));
        //logSysHistory.setLogDocumentStatus(main.getArApMainStatus());
        logSysHistory.setLogDocumentType(d_type);
        logSysHistory.setLogLoginName(user.getFullName());
        logSysHistory.setLogOpenUrl(url);
        logSysHistory.setLogUpdateDate(now);
        logSysHistory.setLogUserAction("INSERT");
        logSysHistory.setLogUserId(userOID);
        logSysHistory.setLogApplication(APP);
        logSysHistory.setLogDetail(id_data);

        try {
          long rOid = PstLogSysHistory.insertExc(logSysHistory);
          //status = (rOid != 0) ? STATUS_SUCCESS : STATUS_FAILED;
        } catch (DBException ex) {
         
        }
    }
    
    public  void deleteLog(long log_ditail,String id_data,String d_type,String user_name,String url,long userOID){
        AppUser user = PstAppUser.fetch(userOID);
        
        LogSysHistory logSysHistory = new LogSysHistory();
        logSysHistory.setLogDocumentId(log_ditail);
        logSysHistory.setLogDocumentNumber(String.valueOf(log_ditail));
        //logSysHistory.setLogDocumentStatus(main.getArApMainStatus());
        logSysHistory.setLogDocumentType(d_type);
        logSysHistory.setLogLoginName(user.getFullName());
        logSysHistory.setLogOpenUrl(url);
        logSysHistory.setLogUpdateDate(now);
        logSysHistory.setLogUserAction("DELETE");
        logSysHistory.setLogUserId(userOID);
        logSysHistory.setLogApplication(APP);
        logSysHistory.setLogDetail(id_data);

        try {
          long rOid = PstLogSysHistory.insertExc(logSysHistory);
          //status = (rOid != 0) ? STATUS_SUCCESS : STATUS_FAILED;
        } catch (DBException ex) {
         
        }
    }
}