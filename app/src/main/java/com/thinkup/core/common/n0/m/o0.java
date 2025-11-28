package com.thinkup.core.common.n0.m;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class o0 {
    private String o = "";
    private String m = "";

    private o0() {
    }

    private static o0 n() {
        return new o0();
    }

    public static o0 o(String str) {
        o0 o0Var = new o0();
        o0Var.o = str;
        return o0Var;
    }

    public final String m() {
        return this.o;
    }

    public final String toString() {
        return "HttpReqEntity{urlType='" + this.o + "', interceptKey='" + this.m + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    private void m(String str) {
        this.m = str;
    }

    public static o0 o(String str, String str2) {
        o0 o0Var = new o0();
        o0Var.o = str;
        o0Var.m = str2;
        return o0Var;
    }

    public final String o() {
        return this.m;
    }
}
