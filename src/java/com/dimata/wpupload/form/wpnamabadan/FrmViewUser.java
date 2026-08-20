/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.dimata.wpupload.form.wpnamabadan;
import com.dimata.qdep.form.FRMHandler;
import com.dimata.qdep.form.I_FRMInterface;
import com.dimata.qdep.form.I_FRMType;
import com.dimata.wpupload.entity.wpnamabadan.ViewUser;
import javax.servlet.http.HttpServletRequest;

/**
 *
 * @author Ardiadi
 */
public class FrmViewUser extends FRMHandler implements I_FRMInterface, I_FRMType {
  private ViewUser entViewUser;

    public static final String FRM_VIEW_USER = "FRM_NAME_NAMABADAN";
    public static final String TBL_VIEW_USER = "view_user";
    public static final int FRM_USERID = 0;
    public static final int FRM_USER_NAMA = 1;
    public static final int FRM_PASSWORD = 2;
    public static final int FRM_CREATE_DATE = 3;
    public static final int FRM_LAST_LOGIN = 4;
    public static final int FRM_NIP = 5;
    public static final int FRM_KD_JABATAN = 6;
    public static final int FRM_NPWPD = 7;
    public static final int FRM_KD_JENIS_USAHA = 8;
    public static final int FRM_KD_JENIS_WP = 9;
    public static final int FRM_KD_SUBJENIS_WP = 10;
    public static final int FRM_KD_LOKASI = 11;
    public static final int FRM_KD_SUBLOKASI = 12;
    public static final int FRM_NO_TELP = 13;
    public static final int FRM_NAMA_BADAN = 14;
    public static final int FRM_STATUS = 15;


public static String[] fieldNames = {
        "FRM_USERID",
        "FRM_USER_NAMA",
        "FRM_PASSWORD",
        "FRM_CREATE_DATE",
        "FRM_LAST_LOGIN",
        "FRM_NIP",
        "FRM_KD_JABATAN",
        "FRM_NPWPD",
        "FRM_KD_JENIS_USAHA",
        "FRM_KD_JENIS_WP",
        "FRM_KD_SUBJENIS_WP",
        "FRM_KD_LOKASI",
        "FRM_KD_SUBLOKASI",
        "FRM_NO_TELP",
        "FRM_NAMA_BADAN",
        "FRM_STATUS"
};

public static int[] fieldTypes = {
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_DATE,
        TYPE_DATE,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_STRING,
        TYPE_INT
};

public FrmViewUser() {
}

public FrmViewUser(ViewUser entViewUser) {
this.entViewUser = entViewUser;
}

public FrmViewUser(HttpServletRequest request, ViewUser entViewUser) {
super(new FrmViewUser(entViewUser), request);
this.entViewUser = entViewUser;
}

public String getFormName() {
return FRM_VIEW_USER;
}

public int[] getFieldTypes() {
return fieldTypes;
}

public String[] getFieldNames() {
return fieldNames;
}

public int getFieldSize() {
return fieldNames.length;
}

public ViewUser getEntityObject() {
return entViewUser;
}

public void requestEntityObject(ViewUser entViewUser) {
try {
this.requestParam();
    entViewUser.setVuUserId(getString(FRM_USERID));
    entViewUser.setVuUserNama(getString(FRM_USER_NAMA));
    entViewUser.setVuPassword(getString(FRM_PASSWORD));
    entViewUser.setVuCreateDate(getDate(FRM_CREATE_DATE));
    entViewUser.setVuLastLogin(getDate(FRM_LAST_LOGIN));
    entViewUser.setVuNip(getString(FRM_NIP));
    entViewUser.setVuKdJabatan(getString(FRM_KD_JABATAN));
    entViewUser.setVuNpwpd(getString(FRM_NPWPD));
    entViewUser.setVukdJenisUsaha(getString(FRM_KD_JENIS_USAHA));
    entViewUser.setVuKodeJenisWp(getString(FRM_KD_JENIS_WP));
    entViewUser.setVuSublokasi(getString(FRM_KD_SUBJENIS_WP));
    entViewUser.setVuKdLokasi(getString(FRM_KD_LOKASI));
    entViewUser.setVuSublokasi(getString(FRM_KD_SUBLOKASI));
    entViewUser.setVuNoTelp(getString(FRM_NO_TELP));
    entViewUser.setVuNamaBadan(getString(FRM_NAMA_BADAN));
    entViewUser.setVuStatus(getInt(FRM_STATUS));
} catch (Exception e) {
System.out.println("Error on requestEntityObject : " + e.toString());
}
}
}
