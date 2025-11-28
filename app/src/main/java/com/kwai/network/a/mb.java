package com.kwai.network.a;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes6.dex */
public class mb {
    public final a a;
    public final Throwable b;

    public enum a {
        IO_ERROR,
        DECODING_ERROR,
        NETWORK_DENIED,
        OUT_OF_MEMORY,
        UNKNOWN
    }

    public mb(a aVar, Throwable th) {
        this.a = aVar;
        this.b = th;
    }

    public String toString() {
        return "FailReason{type=" + this.a + ", cause=" + this.b + AbstractJsonLexerKt.END_OBJ;
    }
}
