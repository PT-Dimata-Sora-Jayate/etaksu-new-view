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
public class DTaxMonitorAutomaticAbt implements Runnable {
    
    public DTaxMonitorAutomaticAbt() {

    }
    
    public void run() {
        System.out.println("start .... ");
        while (DTaxManagerAutomaticAbt.running) {
            try {
                DTaxIntegrationMonitor dTaxIntegrationMonitor = new DTaxIntegrationMonitor();
                switch (AppSetting.TYPE_APP_BACKOFFICE_ABT) {
                    case AppSetting.APP_OPEN_PHR:
                        dTaxIntegrationMonitor.sentAutoOpenAbt("");
                        break;
                    case AppSetting.APP_PHRH:
                        dTaxIntegrationMonitor.sentAutoAbtH("");               
                        break;
                    default:
                        dTaxIntegrationMonitor.sentAutoAbt("");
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
