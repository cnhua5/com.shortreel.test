package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.dF, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class RunnableC3911dF implements Runnable {
    public final /* synthetic */ C3155Ef A00;

    public RunnableC3911dF(C3155Ef c3155Ef) {
        this.A00 = c3155Ef;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            if (this.A00.A0B() != 0) {
                this.A00.A05.scrollBy(this.A00.A01, 0);
                this.A00.A04.postDelayed(this, 16L);
            }
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
