package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.cb, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC3872cb implements Runnable {
    public final /* synthetic */ C28973r A00;

    public RunnableC3872cb(C28973r c28973r) {
        this.A00 = c28973r;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            ((G2) this.A00).A09.A4b(((G2) this.A00).A0A.A7o());
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
