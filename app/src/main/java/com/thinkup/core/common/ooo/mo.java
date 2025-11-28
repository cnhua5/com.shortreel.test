package com.thinkup.core.common.ooo;

import android.util.Log;
import com.thinkup.core.api.TUAdInfo;

/* loaded from: classes7.dex */
public class mo {
    public static void o(String str, String str2, TUAdInfo tUAdInfo, boolean z) {
        if (tUAdInfo != null) {
            return;
        }
        try {
            com.thinkup.core.common.oo0.oo.m("TUAdInfo is null", String.format("An exception occurred for placementId (%s) in the method %s. External adInfo is null: %s", str, str2, Boolean.valueOf(z)), com.thinkup.core.common.n.o0n.m().o0m());
        } catch (Throwable th) {
            Log.e(mo.class.getSimpleName(), "sendTUAdInfoNullPointException error: " + th.getMessage());
        }
    }
}
