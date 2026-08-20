/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.util;

import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.entity.ketetapan.PstJenisKetetapan;
import com.dimata.wpupload.logoffice.log_office;

/**
 *
 * @author Asus
 */
public class logAction {
    public  void logAction(String url, long oidData,String detail, long userId,String tabel,int typeLog){
        //log
        log_office logSysHistory = new log_office();
        if(typeLog == 1){
            logSysHistory.insertLog(oidData, detail, tabel , "", url, userId);
        }else if(typeLog == 2){
            logSysHistory.updatetLog(oidData, detail, tabel , "", url, userId);
        }else if(typeLog == 3){
            logSysHistory.deleteLog(oidData, detail, tabel , "", url, userId);
        }else{
            System.err.println("logAction => Log Type Not Found");
        }
    }
}
