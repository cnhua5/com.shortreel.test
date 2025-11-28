package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Rp, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C3499Rp {
    public final long A00;
    public final EnumC3498Ro A01;
    public final String A02;
    public final boolean A03;

    public C3499Rp(String str, boolean z, EnumC3498Ro enumC3498Ro) {
        this(str, z, enumC3498Ro, System.currentTimeMillis());
    }

    public C3499Rp(String str, boolean z, EnumC3498Ro enumC3498Ro, long j) {
        this.A02 = str;
        this.A03 = z;
        this.A01 = enumC3498Ro;
        this.A00 = j;
    }

    public static C3499Rp A00() {
        return new C3499Rp("", true, EnumC3498Ro.A05, -1L);
    }

    public final long A01() {
        return this.A00;
    }

    public final EnumC3498Ro A02() {
        return this.A01;
    }

    public final String A03() {
        return this.A02;
    }

    public final boolean A04() {
        return this.A03;
    }
}
