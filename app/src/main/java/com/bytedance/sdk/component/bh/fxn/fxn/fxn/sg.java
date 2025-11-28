package com.bytedance.sdk.component.bh.fxn.fxn.fxn;

import com.bytedance.sdk.component.bh.fxn.tw;

/* loaded from: classes3.dex */
public class sg {
    public static String fxn = "com.bytedance.openadsdk";
    public static String kg = "content://" + fxn + ".TTMultiProvider";

    static {
        fxn();
    }

    public static void fxn() {
        if (tw.sg().bh() != null) {
            fxn = tw.sg().bh().getPackageName();
            kg = "content://" + fxn + ".TTMultiProvider";
        }
    }
}
