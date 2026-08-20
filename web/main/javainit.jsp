<%@page import="com.dimata.harisma.entity.employee.Employee"%>
<%@page import="com.dimata.util.*"%>
<%@page import="com.dimata.common.entity.system.PstSystemProperty"%>
<%-- 
    Document   : javainit
    Created on : Feb 23, 2014, 4:56:31 PM
    Author     : dimata005
--%>

<%@page import="java.util.*" %>
<%@page import="com.dimata.saras.entity.admin.AppUser"%>
<%@page import="com.dimata.saras.session.admin.SessUserSession"%>
<%@page import="com.dimata.qdep.form.*" %>
<%@page import="com.dimata.harisma.entity.admin.*" %>
<%@page import="com.dimata.harisma.entity.masterdata.*" %>


<%!
public static final int LIST_NEXT  	= 34;
public static final int LIST_PREV  	= 33;
public static final int LIST_FIRST      = 36;
public static final int LIST_LAST  	= 35; 
public static final Date installationDate = new Date(104, 0, 1, 0, 0, 0);
public static final String canteenWindowName = "canteenWindow";
//static int SESS_LANGUAGE = com.dimata.util.lang.I_Language.LANGUAGE_FOREIGN;  // comment out by Kartika 2015-09-19, set as session parameter not global
//I_Dictionary dictionaryD;
%>


<%
System.out.println("request.getRequestedSessionId() : "+request.getRequestedSessionId());
System.out.println("request.getRequestedSessionId() : "+request.getRemoteHost());
System.out.println("request.getRequestedSessionId() : "+request.getRemoteHost());
System.out.println("request.getRequestedSessionId() : "+request.getServerName());

// application path
String approot=request.getContextPath();
String printrootx=approot+"/servlet/com.dimata.dtaxintegration";


int SETTING_DEFAULT = 0;
int SETTING_COLONIAS = 1;
int specsetting = SETTING_COLONIAS;
String OID_SDM_DIVISION = "OID_SDM_DIVISION";

/** Variabel jenis Menu */
int MENU_DEFAULT = 0;
int MENU_PER_TRANS = 1;
int MENU_ICON = 2;

// user is logging in or not
boolean isLoggedIn = false;
int userGroupNewStatus = -1;
String userName = "";
long userId = 0;
long jnsPjk = 0;
String appName = "I-Taksu";

//add session 20120711 by mirahu 
session.setMaxInactiveInterval(60 * 54000 * 2);
SessUserSession userSession = (SessUserSession) session.getValue(SessUserSession.HTTP_SESSION_NAME);
try{
    if(userSession==null){
        userSession= new SessUserSession();
    }else{
        if(userSession.isLoggedIn()==true){
            isLoggedIn  = true;
            AppUser appUser = userSession.getAppUser();
            userGroupNewStatus = appUser.getUserGroupNew();
            userName = appUser.getLoginId();
            userId = appUser.getOID();
            jnsPjk = appUser.getJenisPajak();
        }
    }
}catch (Exception exc){
    System.out.println(" >>> Exception during check login");
}

/**
 * set language
 */
String strLanguage = "";
if (session.getValue("APPLICATION_LANGUAGE") != null) {
    strLanguage = String.valueOf(session.getValue("APPLICATION_LANGUAGE"));
}
int langDefault = com.dimata.util.lang.I_Language.LANGUAGE_DEFAULT;
int langForeign = com.dimata.util.lang.I_Language.LANGUAGE_FOREIGN;
int SESS_LANGUAGE = (strLanguage!=null && strLanguage.length() > 0) ? Integer.parseInt(strLanguage) : 0;

%>

<%
    Employee emplx = userSession.getEmployee();
    AppUser appUserSess = userSession.getAppUser();
    long appUserIdSess = appUserSess.getOID();
    String noBack = "";
     boolean headerStyle = true;
     String verTemplate = "";
     String bgColorContent = "";
     String garisContent = "";
     String sysprop = "";
%>
<%
//sysprop print location type
String printLocationType = PstSystemProperty.getValueByName("PRINT_LOCATION_TYPE");
Date year = new Date(); 
%>