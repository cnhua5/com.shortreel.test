package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Qp, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC3473Qp implements Runnable {
    public final /* synthetic */ C3474Qq A00;

    public RunnableC3473Qp(C3474Qq c3474Qq) {
        this.A00 = c3474Qq;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A05 = 0L;
            this.A00.A06 = false;
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
