package com.chartboost.sdk.impl;

/* loaded from: classes4.dex */
public enum n6 {
    DEFINED_BY_JAVASCRIPT("definedByJavaScript"),
    UNSPECIFIED("unspecified"),
    LOADED("loaded"),
    BEGIN_TO_RENDER("beginToRender"),
    ONE_PIXEL("onePixel"),
    VIEWABLE(com.thinkup.core.express.m.o.n),
    AUDIBLE("audible"),
    OTHER("other");

    public final String b;

    n6(String str) {
        this.b = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.b;
    }
}
