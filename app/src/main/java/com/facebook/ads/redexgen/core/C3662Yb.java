package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Yb */
/* loaded from: assets/audience_network.dex */
public class C3662Yb {
    public int A00;
    public XX A01;
    public InterfaceC3666Yf A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public final C3917dL A0C;
    public boolean A0A = true;
    public boolean A0B = true;
    public boolean A09 = true;
    public boolean A07 = true;
    public boolean A08 = true;

    public C3662Yb(C3917dL c3917dL, InterfaceC3666Yf interfaceC3666Yf) {
        this.A0C = c3917dL;
        this.A02 = interfaceC3666Yf;
    }

    public final C3662Yb A0D(int i) {
        this.A00 = i;
        return this;
    }

    public final C3662Yb A0E(XX xx) {
        this.A01 = xx;
        return this;
    }

    public final C3662Yb A0F(String str) {
        this.A03 = str;
        return this;
    }

    public final C3662Yb A0G(String str) {
        this.A04 = str;
        return this;
    }

    public final C3662Yb A0H(String str) {
        this.A05 = str;
        return this;
    }

    public final C3662Yb A0I(String str) {
        this.A06 = str;
        return this;
    }

    public final C3662Yb A0J(boolean z) {
        this.A09 = z;
        return this;
    }

    public final C3662Yb A0K(boolean z) {
        this.A0A = z;
        return this;
    }

    public final C3662Yb A0L(boolean z) {
        this.A0B = z;
        return this;
    }

    public final C3663Yc A0M() {
        return new C3663Yc(this, null);
    }
}
