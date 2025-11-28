package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.bP, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC3798bP implements Runnable {
    public final /* synthetic */ C3271Is A00;

    public RunnableC3798bP(C3271Is c3271Is) {
        this.A00 = c3271Is;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            if (this.A00.A0D) {
                this.A00.A0L();
            }
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
