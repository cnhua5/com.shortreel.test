package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* loaded from: assets/audience_network.dex */
public class K0 implements InterfaceC3701Zo {
    public final WeakReference<C29395h> A00;

    public K0(C29395h c29395h) {
        this.A00 = new WeakReference<>(c29395h);
    }

    public /* synthetic */ K0(C29395h c29395h, C29465o c29465o) {
        this(c29395h);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3701Zo
    public final void ADT(C3700Zn c3700Zn) {
        C29395h c29395h = this.A00.get();
        if (c29395h != null) {
            c29395h.A04 = c3700Zn.A00() != null;
            c29395h.A02();
        }
    }
}
