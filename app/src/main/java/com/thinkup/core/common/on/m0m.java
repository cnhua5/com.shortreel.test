package com.thinkup.core.common.on;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class m0m {
    private int m;
    private long n;
    private String o;
    private long o0;

    private m0m() {
    }

    public static m0m o(String str, int i) {
        m0m m0mVar = new m0m();
        m0mVar.o = str;
        m0mVar.m = i;
        return m0mVar;
    }

    public final long m() {
        return this.n;
    }

    public final String n() {
        String str = this.o;
        return str == null ? "" : str;
    }

    public final int o0() {
        return this.m;
    }

    public final String toString() {
        return "DynWFAdSourceFilterEntity{adSourceId='" + this.o + "', filterReason=" + this.m + ", reqLimitIntervalTime=" + this.n + ", reqLimitEndTime=" + this.o0 + AbstractJsonLexerKt.END_OBJ;
    }

    public final void o(long j) {
        this.n = j;
        if (j > 0) {
            this.o0 = System.currentTimeMillis() + j;
        }
    }

    public final long o() {
        return this.o0;
    }
}
