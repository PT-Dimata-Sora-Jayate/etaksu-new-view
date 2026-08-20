/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.automatic.manager;

import com.dimata.util.Formater;
import com.dimata.wpupload.automatic.monitor.DTaxMonitorAutoRek;
import java.util.Date;

/**
 *
 * @author dimata005
 */
public class DTaxManagerAutoRek {

    public static boolean running = false;
    public static String note = "";
    public static String codeProses = "";
    public static String Status = "";
    public static DTaxManagerAutoRek lck = new DTaxManagerAutoRek();

    public DTaxManagerAutoRek() {

    }

    public void startMonitor() {
        if (running) {
            return;
        }
        DTaxManagerAutoRek objMan = new DTaxManagerAutoRek();
        Thread thLocker = new Thread(new DTaxMonitorAutoRek());
        thLocker.setDaemon(false);
        running = true;
        thLocker.start();
        Status = "Running...";
    }

    public void stopMonitor() {
        running = false;
        Date newDate = new Date();
        System.out.println("monitoring stopped .... datae/time : " + Formater.formatDate(newDate, "dd-MM-yyyy kk:mm"));
        Status = "Stop...";
    }

    public boolean getStatus() {
        return running;
    }

    public String getNote() {
        return note;
    }

    public String getProsesCode() {
        return codeProses;
    }
    
    public String getstatus() {
        return Status;
    }
}
