/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.dtaxintegration.session;

import com.dimata.webclient.AppSetting;

/**
 *
 * @author dimata005
 */
public class DTaxMonitorAutomaticParkir implements Runnable {
    
    public DTaxMonitorAutomaticParkir() {

    }
    
    public void run() {
        System.out.println("start .... ");
        while (DTaxManagerAutomaticParkir.running) {
            try {
                DTaxIntegrationMonitor dTaxIntegrationMonitor = new DTaxIntegrationMonitor();
                switch (AppSetting.TYPE_APP_BACKOFFICE_PARKIR) {
                    case AppSetting.APP_OPEN_PHR:
                        dTaxIntegrationMonitor.sentAutoOpenParkir("");
                        break;
                    case AppSetting.APP_PHRH:
                        dTaxIntegrationMonitor.sentAutoParkirH("");               
                        break;
                    default:
                        dTaxIntegrationMonitor.sentAutoParkir("");
                        break;
                }
                Thread.sleep((long) (0.1 * 60000));
            } catch (Exception e) {
                System.out.println("Interrupted " + e);
            }
        }
        System.out.println("stop .... ");
    }
}
