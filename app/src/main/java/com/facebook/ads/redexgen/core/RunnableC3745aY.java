package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.aY, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC3745aY implements Runnable {
    public final /* synthetic */ C3302Jx A00;

    public RunnableC3745aY(C3302Jx c3302Jx) {
        this.A00 = c3302Jx;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A02 = true;
            if (((AbstractC3751ae) this.A00).A06.A0E() != null) {
                ((AbstractC3751ae) this.A00).A06.A0E().AFE(true);
            }
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
