package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes3.dex */
public class je {
    public static boolean bh(Context context) {
        return gff(context) == 6;
    }

    public static boolean fxn(Context context) {
        return gff(context) != 0;
    }

    public static int gff(Context context) {
        return ke.fxn(context, 60000L);
    }

    public static boolean hm(Context context) {
        return gff(context) == 4;
    }

    public static int kg(Context context) {
        int iGff = gff(context);
        if (iGff == 1) {
            return 0;
        }
        if (iGff == 4) {
            return 1;
        }
        if (iGff == 5) {
            return 4;
        }
        if (iGff != 6) {
            return iGff;
        }
        return 6;
    }

    public static boolean rb(Context context) {
        return gff(context) == 5;
    }

    public static String sg(Context context) {
        int iGff = gff(context);
        return iGff != 2 ? iGff != 3 ? iGff != 4 ? iGff != 5 ? iGff != 6 ? "mobile" : "5g" : "4g" : "wifi" : "3g" : "2g";
    }

    public static boolean tw(Context context) {
        if (context == null) {
            return false;
        }
        int iGff = gff(context);
        return iGff == 2 || iGff == 3 || iGff == 4 || iGff == 5 || iGff == 6;
    }

    public static boolean fxn(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("http://") || str.startsWith("https://");
    }
}
