package com.bytedance.sdk.component.fxn;

import android.text.TextUtils;

/* loaded from: classes3.dex */
class ud {
    private static boolean fxn;

    public static String fxn(Throwable th) {
        StringBuilder sb = new StringBuilder("{\"code\":");
        sb.append(th instanceof xdg ? ((xdg) th).fxn : 0);
        sb.append("}");
        return sb.toString();
    }

    public static String fxn(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        String strSubstring = (!fxn || z) ? "" : str.substring(1, str.length() - 1);
        String strConcat = "{\"code\":1,\"__data\":".concat(String.valueOf(str));
        if (strSubstring.isEmpty()) {
            return strConcat + "}";
        }
        return strConcat + "," + strSubstring + "}";
    }

    public static String fxn() {
        return "";
    }

    public static void fxn(boolean z) {
        fxn = z;
    }
}
