package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.bQ, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC3799bQ implements Runnable {
    public final /* synthetic */ C3271Is A00;

    public RunnableC3799bQ(C3271Is c3271Is) {
        this.A00 = c3271Is;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A0C = true;
            this.A00.A0c.A0E().AFE(true);
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
