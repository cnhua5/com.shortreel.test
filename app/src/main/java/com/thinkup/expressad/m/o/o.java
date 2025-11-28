package com.thinkup.expressad.m.o;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes7.dex */
public final class o {
    public String m;
    public String m0;
    public String n;
    public String o;
    public String o0;
    public int om;
    public String on;
    public int oo;

    public final String o() {
        return "statusCode=" + this.om + ", location=" + this.o + ", contentType=" + this.m + ", contentLength=" + this.oo + ", contentEncoding=" + this.n + ", referer=" + this.o0;
    }

    public final String toString() {
        return "ClickResponseHeader{location='" + this.o + "', contentType='" + this.m + "', contentEncoding='" + this.n + "', referer='" + this.o0 + "', contentLength=" + this.oo + ", statusCode=" + this.om + ", url='" + this.on + "', exception='" + this.m0 + '\'' + AbstractJsonLexerKt.END_OBJ;
    }
}
