package com.thinkup.core.common.on;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class mo0 {
    private String m;
    private int m0;
    private String mm;
    private n0 mn;
    private String mo;
    private String n;
    private boolean n0;
    private String o;
    private String o0;
    private long om;
    private long on;
    private int oo;

    private mo0() {
    }

    public static mo0 o(n0 n0Var, String str, String str2, int i) {
        mo0 mo0Var = new mo0();
        mo0Var.m = n0Var.mon();
        mo0Var.o0 = n0Var.oomn();
        mo0Var.o = n0Var.oomm();
        mo0Var.oo = n0Var.n0n();
        mo0Var.om = System.currentTimeMillis();
        mo0Var.m0 = i;
        mo0Var.mo = str;
        mo0Var.mm = str2;
        mo0Var.mn = n0Var;
        return mo0Var;
    }

    public final String m() {
        String str = this.o;
        return str != null ? str : "";
    }

    public final String m0() {
        return this.n;
    }

    public final boolean mm() {
        return this.n0;
    }

    public final n0 mo() {
        return this.mn;
    }

    public final int n() {
        return this.oo;
    }

    public final int o0() {
        return this.m0;
    }

    public final long om() {
        return this.om + this.on;
    }

    public final String on() {
        return this.o0;
    }

    public final String oo() {
        return this.mo + "," + this.mm;
    }

    public final String toString() {
        return "DynWFAdSourceRecordEntity{placementId='" + this.o + "', adSourceId='" + this.m + "', requestId='" + this.o0 + "', networkFirmId=" + this.oo + "', recordTimeStamp=" + this.om + "', recordTimeInterval=" + this.on + "', recordTimeType=" + this.m0 + "', networkErrorCode='" + this.mo + "', networkErrorMsg='" + this.mm + "', serverErrorCode='" + this.n + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    public final String o() {
        return this.m;
    }

    public final void o(long j) {
        this.on = j;
    }

    public final void o(String str) {
        this.n = str;
    }

    public final void o(boolean z) {
        this.n0 = z;
    }
}
