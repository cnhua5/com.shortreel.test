package com.chartboost.sdk.impl;

import android.app.UiModeManager;
import android.content.Context;

/* loaded from: classes4.dex */
public final class ec {
    public static UiModeManager a;

    public static y3 a() {
        UiModeManager uiModeManager = a;
        if (uiModeManager == null) {
            return y3.OTHER;
        }
        int currentModeType = uiModeManager.getCurrentModeType();
        return currentModeType != 1 ? currentModeType != 4 ? y3.OTHER : y3.CTV : y3.MOBILE;
    }

    public static void a(Context context) {
        if (context != null) {
            a = (UiModeManager) context.getSystemService("uimode");
        }
    }
}
