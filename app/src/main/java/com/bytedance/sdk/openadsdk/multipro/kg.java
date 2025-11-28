package com.bytedance.sdk.openadsdk.multipro;

import com.bytedance.sdk.openadsdk.core.zu;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;

/* loaded from: classes4.dex */
public class kg {
    public static Boolean fxn;

    public static void fxn() {
        Boolean bool = Boolean.TRUE;
        fxn = bool;
        com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_info", "is_support_multi_process", bool);
    }

    public static boolean gff() {
        Boolean bool = fxn;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (!zu.rb()) {
            return false;
        }
        if (fxn == null) {
            fxn = Boolean.valueOf(com.bytedance.sdk.openadsdk.multipro.hm.fxn.fxn("sp_multi_info", "is_support_multi_process", false));
        }
        return fxn.booleanValue();
    }

    public static void kg() {
        fxn = Boolean.FALSE;
        BinderPoolService.fxn = true;
    }
}
