package com.facebook.ads.redexgen.core;

/* loaded from: assets/audience_network.dex */
public final class C6 implements InterfaceC4031fD {
    @Override // com.facebook.ads.redexgen.core.InterfaceC4031fD
    public final long A5e() {
        return System.nanoTime();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4031fD
    public final void AJK(Object obj, long j) throws InterruptedException {
        obj.wait(j);
    }
}
