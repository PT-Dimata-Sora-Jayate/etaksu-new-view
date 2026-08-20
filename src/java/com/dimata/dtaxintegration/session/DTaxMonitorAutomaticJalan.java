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
public class DTaxMonitorAutomaticJalan implements Runnable {
    
    public DTaxMonitorAutomaticJalan() {

    }
    
    public void run() {
        System.out.println("start .... ");
        while (DTaxManagerAutomaticJalan.running) {
            try {
                DTaxIntegrationMonitor dTaxIntegrationMonitor = new DTaxIntegrationMonitor();
                switch (AppSetting.TYPE_APP_BACKOFFICE_JALAN) {
                    case AppSetting.APP_OPEN_PHR:
                        dTaxIntegrationMonitor.sentAutoOpenJalan("");
                        break;
                    case AppSetting.APP_PHRH:
                        dTaxIntegrationMonitor.sentAutoJalanH("");               
                        break;
                    default:
                        dTaxIntegrationMonitor.sentAutoJalan("");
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
