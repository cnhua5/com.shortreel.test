package com.tramini.plugin.o.m0;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.security.kste.logic.util.PerfUtils;

/* loaded from: classes7.dex */
public final class m0 {
    private static boolean m(Context context) {
        try {
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = PerfUtils.NATIVE_SECURITY_SESSION_ID;
            }
            return (TextUtils.isEmpty(property) || Integer.parseInt(property2) == -1) ? false : true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean o(Context context) {
        try {
            return m(context);
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }
}
