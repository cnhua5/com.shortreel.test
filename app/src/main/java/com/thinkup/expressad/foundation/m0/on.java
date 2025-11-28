package com.thinkup.expressad.foundation.m0;

import android.content.Context;
import android.content.res.Resources;

/* loaded from: classes7.dex */
public class on {
    private static String o = "DomainSameTool";

    public static boolean o(Context context) {
        if (context == null) {
            return false;
        }
        try {
            Resources resources = context.getResources();
            return resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android")) > 0;
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }
}
