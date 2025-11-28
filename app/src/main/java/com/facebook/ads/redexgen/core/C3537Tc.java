package com.facebook.ads.redexgen.core;

import java.lang.ref.WeakReference;

/* renamed from: com.facebook.ads.redexgen.X.Tc, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C3537Tc implements InterfaceC3570Uk {
    public WeakReference<C3460Qc> A00;

    public C3537Tc(C3460Qc c3460Qc) {
        this.A00 = new WeakReference<>(c3460Qc);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3570Uk
    public final void AEW(boolean z) {
        if (this.A00.get() != null) {
            this.A00.get().A1f(z, false);
        }
    }
}
