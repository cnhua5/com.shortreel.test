package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Zw */
/* loaded from: assets/audience_network.dex */
public class RunnableC3709Zw implements Runnable {
    public final /* synthetic */ KL A00;

    public RunnableC3709Zw(KL kl) {
        this.A00 = kl;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            if (this.A00.A0H.getVisibility() == 0) {
                this.A00.A0p(8);
            }
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
