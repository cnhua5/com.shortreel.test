package com.thinkup.expressad.foundation.m0;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.net.URL;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class omm {
    private static final String o = "UriUtil";

    public static String m(String str) {
        try {
            return (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str)) ? str : new URL(str).getPath();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static int n(String str) {
        try {
            if (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str)) {
                return 0;
            }
            return Uri.parse(str).getQueryParameterNames().size();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static String o(String str) {
        try {
            return (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str)) ? "" : new URL(str).getHost();
        } catch (Exception e) {
            e.getMessage();
            return "";
        }
    }

    public static String o0(String str) {
        try {
            if (TextUtils.isEmpty(str) || str.contains("n_logo=0")) {
                return str;
            }
            HashMap map = new HashMap();
            map.put("n_logo", "0");
            return n0.o(str, map);
        } catch (Throwable unused) {
            return str;
        }
    }

    public static String o(String str, String str2) {
        try {
            return (TextUtils.isEmpty(str) || !URLUtil.isValidUrl(str)) ? str : Uri.parse(str).getQueryParameter(str2);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
