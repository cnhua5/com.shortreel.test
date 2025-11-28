package p323ooo0oooo0o;

import android.os.Build;
import android.util.Log;

/* renamed from: ooo0oȈooo0oʹȈ.oOooOęoOooOၑę, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class oOooOoOooO {
    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static String m19026O000oO000o(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return m19031oOooOoOooO("TRuntime.", str);
        }
        return "TRuntime." + str;
    }

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static void m19027O00ooO00oo(String str, String str2, Object obj) {
        String strM19026O000oO000o = m19026O000oO000o(str);
        if (Log.isLoggable(strM19026O000oO000o, 4)) {
            Log.i(strM19026O000oO000o, String.format(str2, obj));
        }
    }

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static void m19028O0O0oO0O0o(String str, String str2, Object obj) {
        String strM19026O000oO000o = m19026O000oO000o(str);
        if (Log.isLoggable(strM19026O000oO000o, 5)) {
            Log.w(strM19026O000oO000o, String.format(str2, obj));
        }
    }

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static void m19029oOOoooOOoo(String str, String str2, Throwable th) {
        String strM19026O000oO000o = m19026O000oO000o(str);
        if (Log.isLoggable(strM19026O000oO000o, 6)) {
            Log.e(strM19026O000oO000o, str2, th);
        }
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public static void m19030oOoOoOoO(String str, String str2, Object... objArr) {
        String strM19026O000oO000o = m19026O000oO000o(str);
        if (Log.isLoggable(strM19026O000oO000o, 3)) {
            Log.d(strM19026O000oO000o, String.format(str2, objArr));
        }
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public static String m19031oOooOoOooO(String str, String str2) {
        String str3 = str + str2;
        return str3.length() > 23 ? str3.substring(0, 23) : str3;
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public static void m19032oOooooOooo(String str, String str2, Object obj) {
        String strM19026O000oO000o = m19026O000oO000o(str);
        if (Log.isLoggable(strM19026O000oO000o, 3)) {
            Log.d(strM19026O000oO000o, String.format(str2, obj));
        }
    }
}
