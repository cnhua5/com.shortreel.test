package com.thinkup.basead.exoplayer.mm;

import com.thinkup.basead.exoplayer.mm.o0n;

/* loaded from: classes7.dex */
public final class o0o extends o0n.o {
    private final omn<? super m0> m;
    private final int n;
    private final String o;
    private final int o0;
    private final boolean oo;

    public o0o(String str) {
        this(str, null);
    }

    private o00 m(o0n.om omVar) {
        return new o00(this.o, null, this.m, this.n, this.o0, this.oo, omVar);
    }

    @Override // com.thinkup.basead.exoplayer.mm.o0n.o
    public final /* synthetic */ o0n o(o0n.om omVar) {
        return new o00(this.o, null, this.m, this.n, this.o0, this.oo, omVar);
    }

    public o0o(String str, omn<? super m0> omnVar) {
        this(str, omnVar, (byte) 0);
    }

    private o0o(String str, omn<? super m0> omnVar, byte b) {
        this.o = str;
        this.m = omnVar;
        this.n = 8000;
        this.o0 = 8000;
        this.oo = false;
    }
}
