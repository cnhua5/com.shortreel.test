package com.lxj.xpopup.util;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.kuaishou.security.kste.logic.util.RomUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

/* renamed from: com.lxj.xpopup.util.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC5481oOooOoOooO {

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static final String[] f13644oOooOoOooO = {"huawei"};

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static final String[] f13645oOooooOooo = {Constants.REFERRER_API_VIVO};

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static final String[] f13643oOoOoOoO = {Constants.REFERRER_API_XIAOMI};

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final String[] f13642oOOoooOOoo = {"oppo"};

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final String[] f13625O000oO000o = {"leeco", "letv"};

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final String[] f13626O00ooO00oo = {RomUtils.ROM_360, "qiku"};

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final String[] f13627O0O0oO0O0o = {"zte"};

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static final String[] f13628O0OOoO0OOo = {"oneplus"};

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final String[] f13629O0Oo0O0Oo0 = {"nubia"};

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static final String[] f13630O0OooO0Ooo = {"coolpad", "yulong"};

    /* renamed from: O0o00ŬO0o00̹Ŭ, reason: contains not printable characters */
    public static final String[] f13631O0o00O0o00 = {"lg", "lge"};

    /* renamed from: O0o0OŮO0o0OࢎŮ, reason: contains not printable characters */
    public static final String[] f13632O0o0OO0o0O = {"google"};

    /* renamed from: O0o0oůO0o0oͻů, reason: contains not printable characters */
    public static final String[] f13633O0o0oO0o0o = {Constants.REFERRER_API_SAMSUNG};

    /* renamed from: O0oO0űO0oO0ƙű, reason: contains not printable characters */
    public static final String[] f13634O0oO0O0oO0 = {"meizu"};

    /* renamed from: O0oOOŲO0oOOࢲŲ, reason: contains not printable characters */
    public static final String[] f13635O0oOOO0oOO = {"lenovo"};

    /* renamed from: O0oOoųO0oOoৈų, reason: contains not printable characters */
    public static final String[] f13636O0oOoO0oOo = {"smartisan"};

    /* renamed from: O0oo0ŴO0oo0ဉŴ, reason: contains not printable characters */
    public static final String[] f13637O0oo0O0oo0 = {"htc"};

    /* renamed from: O0ooŵO0ooॷŵ, reason: contains not printable characters */
    public static final String[] f13639O0ooO0oo = {"sony"};

    /* renamed from: O0oooŷO0oooـŷ, reason: contains not printable characters */
    public static final String[] f13638O0oooO0ooo = {"gionee", "amigo"};

    /* renamed from: OOOoźOOOoօź, reason: contains not printable characters */
    public static final String[] f13640OOOoOOOo = {"motorola"};

    /* renamed from: OOo0ŻOOo0૭Ż, reason: contains not printable characters */
    public static C0339oOooOoOooO f13641OOo0OOo0 = null;

    /* renamed from: com.lxj.xpopup.util.oOooOęoOooOၑę$oOooOęoOooOၑę, reason: invalid class name and collision with other inner class name */
    public static class C0339oOooOoOooO {

        /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
        public String f13646oOooOoOooO;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public String f13647oOooooOooo;

        public String toString() {
            return "RomInfo{name=" + this.f13646oOooOoOooO + ", version=" + this.f13647oOooooOooo + "}";
        }
    }

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static String m12116O000oO000o(String str) throws Throwable {
        String strM12118O0O0oO0O0o = m12118O0O0oO0O0o(str);
        if (!TextUtils.isEmpty(strM12118O0O0oO0O0o)) {
            return strM12118O0O0oO0O0o;
        }
        String strM12119O0OOoO0OOo = m12119O0OOoO0OOo(str);
        return (TextUtils.isEmpty(strM12119O0OOoO0OOo) && Build.VERSION.SDK_INT < 28) ? m12117O00ooO00oo(str) : strM12119O0OOoO0OOo;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static String m12117O00ooO00oo(String str) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static String m12118O0O0oO0O0o(String str) throws Throwable {
        BufferedReader bufferedReader;
        String line;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
                try {
                    line = bufferedReader.readLine();
                } catch (IOException unused) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 == null) {
                        return "";
                    }
                    bufferedReader2.close();
                    return "";
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused3) {
            } catch (Throwable th2) {
                th = th2;
            }
            if (line != null) {
                try {
                    bufferedReader.close();
                } catch (IOException unused4) {
                }
                return line;
            }
            bufferedReader.close();
            return "";
        } catch (IOException unused5) {
            return "";
        }
    }

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public static String m12119O0OOoO0OOo(String str) throws IOException {
        try {
            Properties properties = new Properties();
            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
            return properties.getProperty(str, "");
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static boolean m12120O0Oo0O0Oo0(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: O0OooūO0Oooېū, reason: contains not printable characters */
    public static boolean m12121O0OooO0Ooo() {
        return f13633O0o0oO0o0o[0].equals(m12123oOoOoOoO().f13646oOooOoOooO);
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static String m12122oOOoooOOoo(String str) {
        String strM12116O000oO000o = !TextUtils.isEmpty(str) ? m12116O000oO000o(str) : "";
        if (TextUtils.isEmpty(strM12116O000oO000o) || strM12116O000oO000o.equals("unknown")) {
            try {
                String str2 = Build.DISPLAY;
                if (!TextUtils.isEmpty(str2)) {
                    strM12116O000oO000o = str2.toLowerCase();
                }
            } catch (Throwable unused) {
            }
        }
        return TextUtils.isEmpty(strM12116O000oO000o) ? "unknown" : strM12116O000oO000o;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static C0339oOooOoOooO m12123oOoOoOoO() {
        C0339oOooOoOooO c0339oOooOoOooO = f13641OOo0OOo0;
        if (c0339oOooOoOooO != null) {
            return c0339oOooOoOooO;
        }
        f13641OOo0OOo0 = new C0339oOooOoOooO();
        String strM12124oOooOoOooO = m12124oOooOoOooO();
        String strM12125oOooooOooo = m12125oOooooOooo();
        String[] strArr = f13644oOooOoOooO;
        if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr)) {
            f13641OOo0OOo0.f13646oOooOoOooO = strArr[0];
            String strM12122oOOoooOOoo = m12122oOOoooOOoo(RomUtils.KEY_VERSION_EMUI);
            String[] strArrSplit = strM12122oOOoooOOoo.split("_");
            if (strArrSplit.length > 1) {
                f13641OOo0OOo0.f13647oOooooOooo = strArrSplit[1];
            } else {
                f13641OOo0OOo0.f13647oOooooOooo = strM12122oOOoooOOoo;
            }
            return f13641OOo0OOo0;
        }
        String[] strArr2 = f13645oOooooOooo;
        if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr2)) {
            f13641OOo0OOo0.f13646oOooOoOooO = strArr2[0];
            f13641OOo0OOo0.f13647oOooooOooo = m12122oOOoooOOoo("ro.vivo.os.build.display.id");
            return f13641OOo0OOo0;
        }
        String[] strArr3 = f13643oOoOoOoO;
        if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr3)) {
            f13641OOo0OOo0.f13646oOooOoOooO = strArr3[0];
            f13641OOo0OOo0.f13647oOooooOooo = m12122oOOoooOOoo("ro.build.version.incremental");
            return f13641OOo0OOo0;
        }
        String[] strArr4 = f13642oOOoooOOoo;
        if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr4)) {
            f13641OOo0OOo0.f13646oOooOoOooO = strArr4[0];
            f13641OOo0OOo0.f13647oOooooOooo = m12122oOOoooOOoo(RomUtils.KEY_VERSION_OPPO);
            return f13641OOo0OOo0;
        }
        String[] strArr5 = f13625O000oO000o;
        if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr5)) {
            f13641OOo0OOo0.f13646oOooOoOooO = strArr5[0];
            f13641OOo0OOo0.f13647oOooooOooo = m12122oOOoooOOoo("ro.letv.release.version");
            return f13641OOo0OOo0;
        }
        String[] strArr6 = f13626O00ooO00oo;
        if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr6)) {
            f13641OOo0OOo0.f13646oOooOoOooO = strArr6[0];
            f13641OOo0OOo0.f13647oOooooOooo = m12122oOOoooOOoo("ro.build.uiversion");
            return f13641OOo0OOo0;
        }
        String[] strArr7 = f13627O0O0oO0O0o;
        if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr7)) {
            f13641OOo0OOo0.f13646oOooOoOooO = strArr7[0];
            f13641OOo0OOo0.f13647oOooooOooo = m12122oOOoooOOoo("ro.build.MiFavor_version");
            return f13641OOo0OOo0;
        }
        String[] strArr8 = f13628O0OOoO0OOo;
        if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr8)) {
            f13641OOo0OOo0.f13646oOooOoOooO = strArr8[0];
            f13641OOo0OOo0.f13647oOooooOooo = m12122oOOoooOOoo("ro.rom.version");
            return f13641OOo0OOo0;
        }
        String[] strArr9 = f13629O0Oo0O0Oo0;
        if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr9)) {
            f13641OOo0OOo0.f13646oOooOoOooO = strArr9[0];
            f13641OOo0OOo0.f13647oOooooOooo = m12122oOOoooOOoo("ro.build.rom.id");
            return f13641OOo0OOo0;
        }
        String[] strArr10 = f13630O0OooO0Ooo;
        if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr10)) {
            f13641OOo0OOo0.f13646oOooOoOooO = strArr10[0];
        } else {
            String[] strArr11 = f13631O0o00O0o00;
            if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr11)) {
                f13641OOo0OOo0.f13646oOooOoOooO = strArr11[0];
            } else {
                String[] strArr12 = f13632O0o0OO0o0O;
                if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr12)) {
                    f13641OOo0OOo0.f13646oOooOoOooO = strArr12[0];
                } else {
                    String[] strArr13 = f13633O0o0oO0o0o;
                    if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr13)) {
                        f13641OOo0OOo0.f13646oOooOoOooO = strArr13[0];
                    } else {
                        String[] strArr14 = f13634O0oO0O0oO0;
                        if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr14)) {
                            f13641OOo0OOo0.f13646oOooOoOooO = strArr14[0];
                        } else {
                            String[] strArr15 = f13635O0oOOO0oOO;
                            if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr15)) {
                                f13641OOo0OOo0.f13646oOooOoOooO = strArr15[0];
                            } else {
                                String[] strArr16 = f13636O0oOoO0oOo;
                                if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr16)) {
                                    f13641OOo0OOo0.f13646oOooOoOooO = strArr16[0];
                                } else {
                                    String[] strArr17 = f13637O0oo0O0oo0;
                                    if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr17)) {
                                        f13641OOo0OOo0.f13646oOooOoOooO = strArr17[0];
                                    } else {
                                        String[] strArr18 = f13639O0ooO0oo;
                                        if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr18)) {
                                            f13641OOo0OOo0.f13646oOooOoOooO = strArr18[0];
                                        } else {
                                            String[] strArr19 = f13638O0oooO0ooo;
                                            if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr19)) {
                                                f13641OOo0OOo0.f13646oOooOoOooO = strArr19[0];
                                            } else {
                                                String[] strArr20 = f13640OOOoOOOo;
                                                if (m12120O0Oo0O0Oo0(strM12124oOooOoOooO, strM12125oOooooOooo, strArr20)) {
                                                    f13641OOo0OOo0.f13646oOooOoOooO = strArr20[0];
                                                } else {
                                                    f13641OOo0OOo0.f13646oOooOoOooO = strM12125oOooooOooo;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        f13641OOo0OOo0.f13647oOooooOooo = m12122oOOoooOOoo("");
        return f13641OOo0OOo0;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m12124oOooOoOooO() {
        try {
            String str = Build.BRAND;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static String m12125oOooooOooo() {
        try {
            String str = Build.MANUFACTURER;
            return !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        } catch (Throwable unused) {
            return "unknown";
        }
    }
}
