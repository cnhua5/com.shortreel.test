package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.f9, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC4027f9 implements Runnable {
    public final /* synthetic */ C3095Bw A00;

    public RunnableC4027f9(C3095Bw c3095Bw) {
        this.A00 = c3095Bw;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            C3095Bw.A03(this.A00);
            throw null;
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
