package com.chartboost.sdk.impl;

import android.text.TextUtils;
import android.util.Log;

/* loaded from: classes4.dex */
public final class bd {
    public static void a(String str) {
        if (!ic.a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    public static void a(String str, Exception exc) {
        if ((!ic.a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
