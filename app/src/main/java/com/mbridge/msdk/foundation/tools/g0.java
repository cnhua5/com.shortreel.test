package com.mbridge.msdk.foundation.tools;

import android.net.ConnectivityManager;

/* loaded from: classes6.dex */
public class g0 {
    private static ConnectivityManager a;

    public static synchronized ConnectivityManager a() {
        try {
        } catch (Exception e) {
            p0.b("NetManager", e.getMessage());
        }
        if (a != null || com.mbridge.msdk.foundation.controller.c.m().d() == null) {
        } else {
            a = (ConnectivityManager) com.mbridge.msdk.foundation.controller.c.m().d().getSystemService("connectivity");
        }
        return a;
    }
}
