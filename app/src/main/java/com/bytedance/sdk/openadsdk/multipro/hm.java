package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.rmu;

/* loaded from: classes4.dex */
public class hm {
    public static String fxn = "com.bytedance.openadsdk";
    public static String kg = "content://" + fxn + ".TTMultiProvider";

    static {
        fxn();
    }

    public static void fxn() {
        if (rmu.fxn() != null) {
            fxn = rmu.fxn().getPackageName();
            kg = "content://" + fxn + ".TTMultiProvider";
        }
    }
}
