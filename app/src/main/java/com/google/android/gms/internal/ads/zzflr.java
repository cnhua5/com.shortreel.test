package com.google.android.gms.internal.ads;

import com.thinkup.core.express.m.o;

/* loaded from: classes5.dex */
public enum zzflr {
    DEFINED_BY_JAVASCRIPT("definedByJavaScript"),
    UNSPECIFIED("unspecified"),
    LOADED("loaded"),
    BEGIN_TO_RENDER("beginToRender"),
    ONE_PIXEL("onePixel"),
    VIEWABLE(o.n),
    AUDIBLE("audible"),
    OTHER("other");

    private final String zzi;

    zzflr(String str) {
        this.zzi = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zzi;
    }
}
