package com.thinkup.expressad.foundation.m0;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;

/* loaded from: classes7.dex */
public final class mn {
    public static final String m = "id";
    public static final int m0 = -1;
    private static final String mo = "ResourceUtil";
    public static final String n = "drawable";
    public static final String o = "layout";
    public static final String o0 = "color";
    public static final String om = "anim";
    public static final String on = "string";
    public static final String oo = "style";

    public static Resources o(Context context) {
        if (context != null) {
            try {
                return context.getResources();
            } catch (Exception e) {
                e.getMessage();
            }
        }
        return null;
    }

    public static int o(Context context, String str, String str2) {
        if (context == null) {
            return -1;
        }
        try {
            String strO = com.thinkup.expressad.foundation.m.m.n().o();
            int identifier = !TextUtils.isEmpty(strO) ? context.getResources().getIdentifier(str, str2, strO) : -1;
            if (identifier > 0) {
                return identifier;
            }
            String packageName = "";
            try {
                packageName = com.thinkup.expressad.foundation.m.m.n().m();
            } catch (Exception unused) {
            }
            if (omo.o(packageName)) {
                packageName = context.getPackageName();
            }
            if (omo.o(packageName)) {
                return -1;
            }
            return context.getResources().getIdentifier(str, str2, packageName);
        } catch (Exception unused2) {
            return -1;
        }
    }
}
