package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;

/* loaded from: classes4.dex */
public class bx {
    public static String fxn(Context context) {
        int iFxn = com.bytedance.sdk.component.utils.ke.fxn(context, 0L);
        return iFxn != 2 ? iFxn != 3 ? iFxn != 4 ? iFxn != 5 ? iFxn != 6 ? "mobile" : "5g" : "4g" : "wifi" : "3g" : "2g";
    }
}
