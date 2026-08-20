/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.dtaxintegration.session;

import com.dimata.util.Formater;
import java.util.Date;

/**
 *
 * @author dimata005
 */
public class DTaxManagerAutomaticJalan {
    public static boolean running = false;
    
    public static String note="";
    public static DTaxManagerAutomaticJalan lck = new DTaxManagerAutomaticJalan();

    
    public DTaxManagerAutomaticJalan() {

    }

    public void startMonitor() {

        if(running) return;

            DTaxManagerAutomaticJalan objMan = new  DTaxManagerAutomaticJalan();

            Thread thLocker = new Thread(new DTaxMonitorAutomaticJalan());

            thLocker.setDaemon(false);

            running = true;

            thLocker.start();

    }





    public void stopMonitor() {

        running = false;
        Date newDate = new Date();
        System.out.println("monitoring stopped .... datae/time : "+Formater.formatDate(newDate, "dd-MM-yyyy kk:mm"));

    }





    public boolean getStatus() {

        return running;

    }
    
    public String getNote() {

        return note;

    }
}
