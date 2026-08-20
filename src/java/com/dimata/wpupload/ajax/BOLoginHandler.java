/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.ajax;

import com.dimata.qdep.form.FRMQueryString;
import com.dimata.saras.entity.admin.AppUser;
import com.dimata.saras.session.admin.SessUserSession;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Ardiadi
 */
public class BOLoginHandler extends HttpServlet {

    /**
     * Processes requests for both HTTP
     * <code>GET</code> and
     * <code>POST</code> methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     * digunaka n untuk melakukan login dan set session
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	response.setContentType("text/html;charset=UTF-8");
	
	int dologin = 0;
	String kaptchaExpected = (String)request.getSession().getAttribute(com.dimata.wpupload.google.code.kaptcha.Constants.KAPTCHA_SESSION_KEY);
	String kaptchaReceived = request.getParameter("kaptcha");

	
	boolean dayAssign=false;
	String userId = FRMQueryString.requestString(request, "user_id");
	String userPassword = FRMQueryString.requestString(request, "passwd");
	String userNoTelp = FRMQueryString.requestString(request, "no_tlpn");
	String remoteIP = request.getRemoteAddr();
	int maxidle = FRMQueryString.requestInt(request, "maxidle");
	SessUserSession userSession = new SessUserSession(remoteIP );
	
//	if (kaptchaReceived != null && kaptchaExpected != null && kaptchaExpected.equals(kaptchaReceived))
//	{
	    dologin=userSession.doLogin(userId, userPassword);
	    HttpSession session = request.getSession();
	    if(dologin == SessUserSession.DO_LOGIN_OK){
                AppUser user = userSession.getAppUser();
		session.setMaxInactiveInterval(maxidle);
		session.putValue(SessUserSession.HTTP_SESSION_NAME, userSession);
                try{
                        userSession = (SessUserSession) session.getValue(SessUserSession.HTTP_SESSION_NAME);
                }catch(Exception ex){}
	    }
//	}else{
//	    dologin = SessUserSession.DO_LOGIN_NOT_VALID;
//	}
	response.getWriter().println(dologin);
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP
     * <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	processRequest(request, response);
    }

    /**
     * Handles the HTTP
     * <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
	    throws ServletException, IOException {
	processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
	return "Short description";
    }// </editor-fold>
}
