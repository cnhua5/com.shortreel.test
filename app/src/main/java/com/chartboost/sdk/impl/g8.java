package com.chartboost.sdk.impl;

import com.adjust.sdk.Constants;

/* loaded from: classes4.dex */
public enum g8 {
    MINIMIZED("minimized"),
    COLLAPSED("collapsed"),
    NORMAL(Constants.NORMAL),
    EXPANDED(com.thinkup.core.express.m.o.on),
    FULLSCREEN(com.vungle.ads.internal.Constants.TEMPLATE_TYPE_FULLSCREEN);

    public final String b;

    g8(String str) {
        this.b = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.b;
    }
}
