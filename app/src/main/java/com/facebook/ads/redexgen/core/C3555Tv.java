package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Tv, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C3555Tv implements InterfaceC3701Zo {
    public final /* synthetic */ TD A00;

    public C3555Tv(TD td) {
        this.A00 = td;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3701Zo
    public final void ADT(C3700Zn c3700Zn) {
        this.A00.A0D.set(c3700Zn.A00() != null);
        if (this.A00.A0E.get() && this.A00.A02 != null) {
            this.A00.A02.AEW(c3700Zn.A00() != null);
        }
    }
}
