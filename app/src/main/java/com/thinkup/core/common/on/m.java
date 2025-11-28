package com.thinkup.core.common.on;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class m {
    private int m;
    private int m0 = 2;
    private int mo;
    private int n;
    private String o;
    private String o0;
    private long om;
    private int on;
    private long oo;

    public final int m() {
        return this.m;
    }

    public final int m0() {
        return this.m0;
    }

    public final int mo() {
        return this.mo;
    }

    public final int n() {
        return this.n;
    }

    public final void o(String str, int i, int i2) {
        this.o = str;
        this.m = i;
        this.n = i2;
    }

    public final String o0() {
        return this.o0;
    }

    public final long om() {
        return this.om;
    }

    public final int on() {
        return this.on;
    }

    public final long oo() {
        return this.oo;
    }

    public final String toString() {
        return "AdCallExtraInfo{realPlacementId='" + this.o + "', realGroupId=" + this.m + ", realTrafficGroupId=" + this.n + ", realRequestId='" + this.o0 + "', realPLSharedPLReqTimeGap=" + this.oo + ", sharedPLFailReqReqTime=" + this.om + ", sharedPLFailRetryReqCount=" + this.on + ", appStrategyType=" + this.m0 + ", isReadyResultType=" + this.mo + AbstractJsonLexerKt.END_OBJ;
    }

    public final void m(long j) {
        this.om = j;
    }

    public final void m(int i) {
        this.mo = i;
    }

    public final String o() {
        return this.o;
    }

    public final void o(String str) {
        this.o0 = str;
    }

    public final void o(long j) {
        this.oo = j;
    }

    public final void o(int i) {
        this.on = i;
    }

    public final void o(boolean z) {
        if (z) {
            this.m0 = 1;
        } else {
            this.m0 = 2;
        }
    }
}
