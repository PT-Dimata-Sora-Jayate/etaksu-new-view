/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.email;

import com.dimata.qdep.entity.Entity;

/**
 *
 * @author Asus
 */
public class emailconf extends Entity {

    /**
     * @return the emailId
     */
    public int getEmailId() {
        return emailId;
    }

    /**
     * @param emailId the emailId to set
     */
    public void setEmailId(int emailId) {
        this.emailId = emailId;
    }

    /**
     * @return the Email
     */
    public String getEmail() {
        return Email;
    }

    /**
     * @param Email the Email to set
     */
    public void setEmail(String Email) {
        this.Email = Email;
    }

    /**
     * @return the emailPss
     */
    public String getEmailPss() {
        return emailPss;
    }

    /**
     * @param emailPss the emailPss to set
     */
    public void setEmailPss(String emailPss) {
        this.emailPss = emailPss;
    }

    /**
     * @return the emailHost
     */
    public String getEmailHost() {
        return emailHost;
    }

    /**
     * @param emailHost the emailHost to set
     */
    public void setEmailHost(String emailHost) {
        this.emailHost = emailHost;
    }

    /**
     * @return the emailPost
     */
    public String getEmailPost() {
        return emailPost;
    }

    /**
     * @param emailPost the emailPost to set
     */
    public void setEmailPost(String emailPost) {
        this.emailPost = emailPost;
    }

    /**
     * @return the emailCc
     */
    public String getEmailCc() {
        return emailCc;
    }

    /**
     * @param emailCc the emailCc to set
     */
    public void setEmailCc(String emailCc) {
        this.emailCc = emailCc;
    }
    private int emailId = 0;
    private String Email = "";
    private String emailPss = "";
    private String emailHost = "";
    private String emailPost = "";
    private String emailCc = "";
}
