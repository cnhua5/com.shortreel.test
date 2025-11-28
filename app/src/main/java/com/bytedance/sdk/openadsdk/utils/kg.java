package com.bytedance.sdk.openadsdk.utils;

import java.lang.ref.SoftReference;

/* loaded from: classes4.dex */
public class kg {
    public static SoftReference<com.bytedance.sdk.openadsdk.core.model.jz> fxn;
    private static Boolean kg;

    public static boolean fxn() {
        try {
            if (kg == null) {
                boolean z = true;
                if (com.bytedance.sdk.openadsdk.ums.fxn.fxn("enable_get_ad_new", 0) != 1) {
                    z = false;
                }
                kg = Boolean.valueOf(z);
            }
            return kg.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static com.bytedance.sdk.openadsdk.core.model.jz kg() {
        SoftReference<com.bytedance.sdk.openadsdk.core.model.jz> softReference = fxn;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public static void fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (jzVar == null) {
            return;
        }
        fxn = new SoftReference<>(jzVar);
    }
}
