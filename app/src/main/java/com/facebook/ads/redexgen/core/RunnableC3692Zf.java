package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.Zf */
/* loaded from: assets/audience_network.dex */
public class RunnableC3692Zf implements Runnable {
    public final /* synthetic */ C3693Zg A00;
    public final /* synthetic */ InterfaceC3694Zh A01;

    public RunnableC3692Zf(C3693Zg c3693Zg, InterfaceC3694Zh interfaceC3694Zh) {
        this.A00 = c3693Zg;
        this.A01 = interfaceC3694Zh;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A01.ACO();
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
