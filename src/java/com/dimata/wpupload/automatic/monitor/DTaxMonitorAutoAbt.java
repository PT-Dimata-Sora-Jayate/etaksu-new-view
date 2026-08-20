/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.automatic.monitor;

import com.dimata.util.Formater;
import com.dimata.webclient.AppSetting;
import com.dimata.wpupload.automatic.manager.DTaxManagerAutoAbt;
import java.util.Date;

/**
 *
 * @author dimata005
 */
public class DTaxMonitorAutoAbt implements Runnable {
    
    public DTaxMonitorAutoAbt() {

    }
    
    public void run() {
        System.out.println("start .... ");
        while (DTaxManagerAutoAbt.running) {
            try {
                System.out.println("Jalan 1");
                Thread.sleep((long) (0.1 * 60000));
            } catch (Exception e) {
                System.out.println("Interrupted " + e);
            }
        }
        System.out.println("stop .... ");
    }
}
