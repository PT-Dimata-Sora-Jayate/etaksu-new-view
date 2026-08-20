/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.form.wpnamabadan;

import com.dimata.qdep.db.DBException;
import com.dimata.qdep.form.Control;
import com.dimata.qdep.form.FRMMessage;
import com.dimata.qdep.system.I_DBExceptionInfo;
import com.dimata.util.Command;
import com.dimata.util.lang.I_Language;
import com.dimata.wpupload.entity.wpnamabadan.PstViewUser;
import com.dimata.wpupload.entity.wpnamabadan.ViewUser;
import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author Ardiadi
 */
public class CtrlViewUser extends Control implements I_Language {
public static int RSLT_OK = 0;
public static int RSLT_UNKNOWN_ERROR = 1;
public static int RSLT_EST_CODE_EXIST = 2;
public static int RSLT_FORM_INCOMPLETE = 3;
public static String[][] resultText = {
{"Berhasil", "Tidak dapat diproses", "NoPerkiraan sudah ada", "Data tidak lengkap"},
{"Succes", "Can not process", "Estimation code exist", "Data incomplete"}
};
private int start;
private String msgString;
private ViewUser entViewUser;
private PstViewUser pstViewUser;
private FrmViewUser frmViewUser;
int language = LANGUAGE_DEFAULT;

public CtrlViewUser(HttpServletRequest request) {
msgString = "";
entViewUser = new ViewUser();
try {
pstViewUser = new PstViewUser(0);
} catch (Exception e) {;
}
frmViewUser = new FrmViewUser (request, entViewUser);
}

private String getSystemMessage(int msgCode) {
switch (msgCode) {
case I_DBExceptionInfo.MULTIPLE_ID:
this.frmViewUser.addError(frmViewUser.FRM_USERID, resultText[language][RSLT_EST_CODE_EXIST]);
return resultText[language][RSLT_EST_CODE_EXIST];
default:
return resultText[language][RSLT_UNKNOWN_ERROR];
}
}

private int getControlMsgId(int msgCode) {
switch (msgCode) {
case I_DBExceptionInfo.MULTIPLE_ID:
return RSLT_EST_CODE_EXIST;
default:
return RSLT_UNKNOWN_ERROR;
}
}

public int getLanguage() {
return language;
}

public void setLanguage(int language) {
this.language = language;
}

public ViewUser getNamaBadan() {
return entViewUser;
}

public FrmViewUser getForm() {
return frmViewUser;
}

public String getMessage() {
return msgString;
}

public int getStart() {
return start;
}

public int action(int cmd, long oidViewUser,String username,String userid,String typein) {
msgString = "";
int excCode = I_DBExceptionInfo.NO_EXCEPTION;
int rsCode = RSLT_OK;
switch (cmd) {
case Command.ADD:
break;

case Command.SAVE:
if (oidViewUser != 0) {
try {
entViewUser = pstViewUser.fetchExc(oidViewUser);
} catch (Exception exc) {
}
}

frmViewUser.requestEntityObject(entViewUser);

if (frmViewUser.errorSize() > 0) {
msgString = FRMMessage.getMsg(FRMMessage.MSG_INCOMPLATE);
return RSLT_FORM_INCOMPLETE;
}

if (entViewUser.getOID() == 0) {
try {
long oid = pstViewUser.insertExc(this.entViewUser);
} catch (DBException dbexc) {
excCode = dbexc.getErrorCode();
msgString = getSystemMessage(excCode);
return getControlMsgId(excCode);
} catch (Exception exc) {
msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
return getControlMsgId(I_DBExceptionInfo.UNKNOWN);
}

} else {
try {
long oid = pstViewUser.updateExc(this.entViewUser);
} catch (DBException dbexc) {
excCode = dbexc.getErrorCode();
msgString = getSystemMessage(excCode);
} catch (Exception exc) {
msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
}

}
break;

case Command.EDIT:
if (oidViewUser != 0) {
    try {
        entViewUser = PstViewUser.fetchExc(oidViewUser);
    } catch (DBException dbexc) {
        excCode = dbexc.getErrorCode();
        msgString = getSystemMessage(excCode);
    } catch (Exception exc) {
        msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
    }
}
break;

case Command.ASK:
if (oidViewUser != 0) {
try {
entViewUser = PstViewUser.fetchExc(oidViewUser);
} catch (DBException dbexc) {
excCode = dbexc.getErrorCode();
msgString = getSystemMessage(excCode);
} catch (Exception exc) {
msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
}
}
break;

case Command.DELETE:
if (oidViewUser != 0) {
try {
long oid = pstViewUser.deleteExc(oidViewUser);
if (oid != 0) {
msgString = FRMMessage.getMessage(FRMMessage.MSG_DELETED);
excCode = RSLT_OK;
} else {
msgString = FRMMessage.getMessage(FRMMessage.ERR_DELETED);
excCode = RSLT_FORM_INCOMPLETE;
}
} catch (DBException dbexc) {
excCode = dbexc.getErrorCode();
msgString = getSystemMessage(excCode);
} catch (Exception exc) {
msgString = getSystemMessage(I_DBExceptionInfo.UNKNOWN);
}
}
break;

default:

}
return rsCode;
}
}