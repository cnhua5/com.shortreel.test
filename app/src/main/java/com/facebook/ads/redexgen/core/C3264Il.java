package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.Il */
/* loaded from: assets/audience_network.dex */
public class C3264Il implements InterfaceC3701Zo {
    public final WeakReference<C5Q> A00;

    public C3264Il(C5Q c5q) {
        this.A00 = new WeakReference<>(c5q);
    }

    public /* synthetic */ C3264Il(C5Q c5q, C5Y c5y) {
        this(c5q);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3701Zo
    public final void ADT(C3700Zn c3700Zn) {
        C5Q c5q = this.A00.get();
        if (c5q != null) {
            c5q.A06 = c3700Zn.A00() != null;
            c5q.A02();
        }
    }
}
