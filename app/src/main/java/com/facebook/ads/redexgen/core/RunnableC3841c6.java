package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.c6, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC3841c6 implements Runnable {
    public final /* synthetic */ C29194n A00;

    public RunnableC3841c6(C29194n c29194n) {
        this.A00 = c29194n;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A07 = true;
            this.A00.A0M.AFE(true);
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
