package com.thinkup.core.common.m;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class n {
    private long m;
    private boolean n;
    private String o;
    private String o0;
    private String om;
    private boolean oo;

    public n(String str, String str2, boolean z, long j, boolean z2) {
        this(str, str2, z, j, z2, null);
    }

    public final long m() {
        return this.m;
    }

    public final boolean n() {
        return this.n;
    }

    public final String o() {
        return this.o;
    }

    public final String o0() {
        return this.o0;
    }

    public final String om() {
        return this.om;
    }

    public final boolean oo() {
        return this.oo;
    }

    public final String toString() {
        return "ApkInspectResult{pkgName='" + this.o + "', inspectTime=" + this.m + ", inspectResult=" + this.n + ", appVersion='" + this.o0 + "', isRealTimeInspect=" + this.oo + ", uploadKey='" + this.om + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public n(String str, String str2, boolean z, long j, boolean z2, String str3) {
        this.o = str;
        this.om = str2;
        this.oo = z;
        this.m = j;
        this.n = z2;
        this.o0 = str3;
    }
}
