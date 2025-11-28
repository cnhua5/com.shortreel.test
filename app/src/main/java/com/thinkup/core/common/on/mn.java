package com.thinkup.core.common.on;

import com.thinkup.core.api.AdError;

/* loaded from: classes7.dex */
public final class mn extends IllegalStateException {
    public String m;
    public AdError o;

    public mn(AdError adError, String str) {
        this.o = adError;
        this.m = str;
    }
}
