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
public class DTaxMonitorAutomaticReklame implements Runnable {
    
    public DTaxMonitorAutomaticReklame() {

    }
    
    public void run() {
        System.out.println("start .... ");
        while (DTaxManagerAutomaticReklame.running) {
            try {
                DTaxIntegrationMonitor dTaxIntegrationMonitor = new DTaxIntegrationMonitor();
                switch (AppSetting.TYPE_APP_BACKOFFICE_REKLAME) {
                    case AppSetting.APP_OPEN_PHR:
                        dTaxIntegrationMonitor.sentAutoOpenReklame("");
                        break;
                    case AppSetting.APP_PHRH:
                        dTaxIntegrationMonitor.sentAutoReklameH("");               
                        break;
                    default:
                        dTaxIntegrationMonitor.sentAutoReklame("");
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
