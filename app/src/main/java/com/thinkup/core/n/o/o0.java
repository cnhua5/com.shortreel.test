package com.thinkup.core.n.o;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class o0 {
    public String m;
    public double o;

    public o0() {
    }

    public final String toString() {
        return "RecentLoadedHighPriceInfo{price=" + this.o + ", adSourceId='" + this.m + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public o0(double d, String str) {
        this.o = d;
        this.m = str;
    }
}
