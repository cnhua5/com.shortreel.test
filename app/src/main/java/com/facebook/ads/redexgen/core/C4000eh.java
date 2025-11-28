package com.facebook.ads.redexgen.core;

import java.util.Set;

/* renamed from: com.facebook.ads.redexgen.X.eh, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C4000eh {
    public C4004el A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04 = true;

    public final C4000eh A00(C4004el c4004el) {
        this.A00 = c4004el;
        return this;
    }

    public final C4000eh A01(Set<String> pinnedCertificates) {
        this.A01 = pinnedCertificates;
        return this;
    }

    public final C4000eh A02(Set<String> pinnedPublicKeys) {
        this.A02 = pinnedPublicKeys;
        return this;
    }

    public final C4000eh A03(boolean z) {
        this.A04 = z;
        return this;
    }

    public final C4000eh A04(boolean z) {
        this.A03 = z;
        return this;
    }

    public final C4001ei A05() {
        return new C4001ei(this.A00, this.A04, this.A02, this.A01, this.A03);
    }
}
