package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.lI, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C4378lI implements InterfaceC3224Gw {
    public final long A00;
    public final C3223Gv A01;

    public C4378lI(long j) {
        this(j, 0L);
    }

    public C4378lI(long j, long j2) {
        this.A00 = j;
        this.A01 = new C3223Gv(j2 == 0 ? C3225Gx.A04 : new C3225Gx(0L, j2));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final long A7l() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final C3223Gv A8t(long j) {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final boolean AAa() {
        return false;
    }
}
