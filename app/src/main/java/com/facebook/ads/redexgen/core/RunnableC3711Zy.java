package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Zy */
/* loaded from: assets/audience_network.dex */
public class RunnableC3711Zy implements Runnable {
    public final /* synthetic */ KL A00;

    public RunnableC3711Zy(KL kl) {
        this.A00 = kl;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A0m();
            this.A00.A0n();
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
