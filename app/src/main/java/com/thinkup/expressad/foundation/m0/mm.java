package com.thinkup.expressad.foundation.m0;

import android.net.ConnectivityManager;

/* loaded from: classes7.dex */
public final class mm {
    private static ConnectivityManager m = null;
    private static final String o = "NetManager";

    private mm() {
    }

    private static synchronized ConnectivityManager o() {
        try {
        } catch (Exception e) {
            e.getMessage();
        }
        if (m != null || com.thinkup.core.common.n.o0n.m().on() == null) {
        } else {
            m = (ConnectivityManager) com.thinkup.core.common.n.o0n.m().on().getSystemService("connectivity");
        }
        return m;
    }
}
