package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.eG, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC3973eG implements Runnable {
    public final /* synthetic */ C3976eJ A00;

    public RunnableC3973eG(C3976eJ c3976eJ) {
        this.A00 = c3976eJ;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A0A();
            this.A00.A01.removeCallbacks(this);
            this.A00.A01.postDelayed(this, 250L);
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
