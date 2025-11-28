package com.thinkup.expressad.foundation.m0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.widget.LinearLayout;
import java.io.File;
import java.util.List;

/* loaded from: classes7.dex */
public final class ooo extends om {
    public static char[] m = {'a', 'n', 'd', 'r', 'o', 'i', 'd', 'c', 'o', 'n', 't', 'e', 'n', 't', 'p', 'm', 'g', 'e', 't', 'C', 'o', 'n', 't', 'e', 'x', 't'};
    public static LinearLayout n = null;
    public static boolean o = false;
    private static final String o0 = "SDKUtil";

    public static class o {
        public static final String m = "market";
        public static final String m0 = "market://details?id=com.package.name";
        public static final String n = "play.google.com";
        public static final String o = "com.android.vending";
        public static final String o0 = "market.android.com";
        public static final String om = "market://";
        public static final String on = "details?id=";
        public static final String oo = "google.com";

        private static boolean m(Context context) {
            List<ResolveInfo> listO = o(context);
            return listO != null && listO.size() > 0;
        }

        private static boolean n(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    Uri uri = Uri.parse(str);
                    if (uri.getHost().equals("play.google.com")) {
                        return true;
                    }
                    return uri.getHost().equals("market.android.com");
                }
            } catch (Throwable th) {
                Log.getStackTraceString(th);
            }
            return false;
        }

        private static Intent o() {
            return new Intent("android.intent.action.VIEW", Uri.parse(m0));
        }

        private static String o0(String str) {
            if (m(str)) {
                return str;
            }
            if (n(str)) {
                return "market://".concat(String.valueOf(str.substring(str.indexOf(on))));
            }
            return null;
        }

        private static List<ResolveInfo> o(Context context) {
            try {
                return context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(m0)), 0);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        private static boolean m(String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                return Uri.parse(str).getScheme().equals("market");
            } catch (Throwable th) {
                Log.getStackTraceString(th);
                return false;
            }
        }

        public static boolean o(String str) {
            return m(str) || n(str);
        }
    }

    public static void m() {
    }

    private static String n() {
        return com.thinkup.expressad.foundation.on.n.om.m(com.thinkup.expressad.foundation.on.n.n.AD_THINKUP_700);
    }

    public static void o() {
    }

    private static void o0() {
    }

    private static String m(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.lastIndexOf("/") == -1) {
            StringBuilder sb = new StringBuilder();
            sb.append(str.hashCode());
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str.hashCode() + str.substring(str.lastIndexOf("/") + 1).hashCode());
        return sb2.toString();
    }

    public static String o(String str) {
        String string;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File fileO = com.thinkup.expressad.foundation.on.n.om.o(com.thinkup.expressad.foundation.on.n.n.THINKUP_700_IMG);
        if (TextUtils.isEmpty(str)) {
            string = "";
        } else if (str.lastIndexOf("/") == -1) {
            StringBuilder sb = new StringBuilder();
            sb.append(str.hashCode());
            string = sb.toString();
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str.hashCode() + str.substring(str.lastIndexOf("/") + 1).hashCode());
            string = sb2.toString();
        }
        return new File(fileO, string).getAbsolutePath();
    }
}
