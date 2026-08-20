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
public class DTaxManagerAutomaticAbt {
    public static boolean running = false;
    
    public static String note="";
    public static DTaxManagerAutomaticAbt lck = new DTaxManagerAutomaticAbt();

    
    public DTaxManagerAutomaticAbt() {

    }

    public void startMonitor() {

        if(running) return;

            DTaxManagerAutomaticAbt objMan = new  DTaxManagerAutomaticAbt();

            Thread thLocker = new Thread(new DTaxMonitorAutomaticAbt());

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
