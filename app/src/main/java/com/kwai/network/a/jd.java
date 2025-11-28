package com.kwai.network.a;

import android.util.Log;

/* loaded from: classes6.dex */
public final class jd {
    public static volatile boolean a = false;

    public static void a(int i, Throwable th, String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        if (th != null) {
            if (str == null) {
                str = th.getMessage();
            }
            str = String.format("%1$s\n%2$s", str, Log.getStackTraceString(th));
        }
        Log.println(i, ec.d, str);
    }

    public static void b(String str, Object... objArr) {
        a(6, null, str, objArr);
    }

    public static void c(String str, Object... objArr) {
        a(5, null, str, objArr);
    }

    public static void a(String str, Object... objArr) {
        if (a) {
            a(3, null, str, objArr);
        }
    }

    public static void a(Throwable th) {
        a(6, th, null, new Object[0]);
    }

    public static void a(boolean z) {
        a = z;
    }
}
