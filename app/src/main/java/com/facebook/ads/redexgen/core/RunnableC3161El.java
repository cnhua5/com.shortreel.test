package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.El, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class RunnableC3161El implements Runnable {
    public final InterfaceC3160Ek A00;

    public RunnableC3161El(InterfaceC3160Ek interfaceC3160Ek) {
        this.A00 = interfaceC3160Ek;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.AE4();
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
