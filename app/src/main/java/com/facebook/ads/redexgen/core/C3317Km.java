package com.facebook.ads.redexgen.core;

import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.Km, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C3317Km {
    public final int A00;
    public final long A01;

    public C3317Km(int i, long j) {
        this.A00 = i;
        this.A01 = j;
    }

    public static C3317Km A00(InterfaceC4383lN interfaceC4383lN, C4J c4j) throws IOException {
        interfaceC4383lN.AG9(c4j.A0l(), 0, 8);
        c4j.A0f(0);
        int iA0C = c4j.A0C();
        long size = c4j.A0O();
        return new C3317Km(iA0C, size);
    }
}
