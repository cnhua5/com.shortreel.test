package com.thinkup.expressad.out;

import android.net.Uri;
import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes7.dex */
public class om implements com.thinkup.expressad.on.o {
    public static final int m = 7;
    public static final int n = 8;
    public static final int o = 6;
    private static String o0 = "CustomInfoManager";
    private static volatile om oo;
    private ConcurrentHashMap<String, String> om = new ConcurrentHashMap<>();

    private om() {
    }

    public static om o() {
        if (oo == null) {
            synchronized (om.class) {
                try {
                    if (oo == null) {
                        oo = new om();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return oo;
    }

    private void o(String str, int i, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        String strO = com.thinkup.core.express.o.o.o(str2);
        if (i == 6) {
            this.om.put(str + "_bid", strO);
            return;
        }
        if (i != 7) {
            if (i != 8) {
                return;
            }
            this.om.put(str, strO);
        } else {
            this.om.put(str + "_bidload", strO);
        }
    }

    private String o(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (i == 6) {
            return this.om.get(str + "_bid");
        }
        if (i != 7) {
            return i != 8 ? "" : this.om.get(str);
        }
        return this.om.get(str + "_bidload");
    }

    public final String o(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return "";
        }
        try {
            Uri uri = Uri.parse(str2);
            if (uri != null) {
                String host = uri.getHost();
                String path = uri.getPath();
                if (!TextUtils.isEmpty(host) && host.contains("hb") && !TextUtils.isEmpty(path) && path.contains("bid")) {
                    return o(str, 6);
                }
                if (!TextUtils.isEmpty(host) && host.contains("hb") && !TextUtils.isEmpty(path) && path.contains("load")) {
                    return o(str, 7);
                }
                if (!TextUtils.isEmpty(path) && path.contains(com.thinkup.expressad.foundation.on.o.mn)) {
                    return o(str, 8);
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }
}
