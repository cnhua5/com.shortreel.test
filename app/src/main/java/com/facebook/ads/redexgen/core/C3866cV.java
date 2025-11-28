package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.cV */
/* loaded from: assets/audience_network.dex */
public final class C3866cV {
    public String A02;
    public String A03;
    public String A04;
    public final C3378Mw A06;
    public final N9 A07;
    public final C3917dL A08;
    public C3380My A01 = C3380My.A01(null);
    public int A00 = 1000;
    public boolean A05 = false;

    public C3866cV(C3917dL c3917dL, C3378Mw c3378Mw, N9 n9) {
        this.A08 = c3917dL;
        this.A06 = c3378Mw;
        this.A07 = n9;
    }

    public final C3866cV A09(int i) {
        this.A00 = i;
        return this;
    }

    public final C3866cV A0A(C3380My c3380My) {
        this.A01 = c3380My;
        return this;
    }

    public final C3866cV A0B(String str) {
        this.A04 = str;
        return this;
    }

    public final C3866cV A0C(String str) {
        this.A02 = str;
        return this;
    }

    public final C3866cV A0D(String str) {
        this.A03 = str;
        return this;
    }

    public final C3866cV A0E(boolean z) {
        this.A05 = z;
        return this;
    }

    public final C3868cX A0F() {
        return new C3868cX(this, null);
    }
}
