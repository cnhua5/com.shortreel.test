package com.thinkup.expressad.foundation.m0;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;

/* loaded from: classes7.dex */
public final class o0m {
    public static boolean m = true;
    public static boolean m0 = false;
    private static final String mo = "tpn_thinkup_";
    public static boolean n = true;
    public static boolean o = true;
    public static boolean o0 = true;
    public static boolean om = false;
    public static boolean on = true;
    public static boolean oo = true;

    static {
        if (com.thinkup.expressad.m.o) {
            return;
        }
        o = false;
        m = false;
        n = false;
        o0 = false;
        oo = false;
        om = false;
        on = false;
        m0 = false;
    }

    private o0m() {
    }

    private static void m(String str, String str2) {
        if (!m || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(o(str), str2);
    }

    private static void n(String str, String str2) {
        if (!n || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(o(str), str2);
    }

    private static void o(String str, String str2) {
        if (!o || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.v(o(str), str2);
    }

    private static void o0(String str, String str2) {
        if (!o0 || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(o(str), str2);
    }

    private static void oo(String str, String str2) {
        if (!oo || str2 == null) {
            return;
        }
        Log.e(o(str), str2);
    }

    private static void oo(String str, String str2, Throwable th) {
        if (!oo || str2 == null) {
            return;
        }
        Log.e(o(str), str2, th);
    }

    private static void m(String str, String str2, Throwable th) {
        if (!m || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.d(o(str), str2, th);
    }

    private static void n(String str, String str2, Throwable th) {
        if (!n || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.i(o(str), str2, th);
    }

    private static void o(String str, String str2, Throwable th) {
        if (!o || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.v(o(str), str2, th);
    }

    private static void o0(String str, String str2, Throwable th) {
        if (!o0 || TextUtils.isEmpty(str2)) {
            return;
        }
        Log.w(o(str), str2, th);
    }

    private static void o(String str, Throwable th) {
        if (!o0 || th == null) {
            return;
        }
        Log.w(o(str), th);
    }

    private static void o(Context context, String str) {
        if (om) {
            Toast.makeText(context, str, 1).show();
        }
    }

    private static String o(String str) {
        return !TextUtils.isEmpty(str) ? mo.concat(String.valueOf(str)) : str;
    }
}
