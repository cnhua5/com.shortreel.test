package com.facebook.ads.redexgen.core;

/* loaded from: assets/audience_network.dex */
public class G6 implements InterfaceC3613Wc {
    public final /* synthetic */ int A00;
    public final /* synthetic */ AbstractRunnableC3604Vt A01;
    public final /* synthetic */ G2 A02;
    public final /* synthetic */ C3120Cw A03;

    public G6(G2 g2, int i, C3120Cw c3120Cw, AbstractRunnableC3604Vt abstractRunnableC3604Vt) {
        this.A02 = g2;
        this.A00 = i;
        this.A03 = c3120Cw;
        this.A01 = abstractRunnableC3604Vt;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3613Wc
    public final void ACp() throws Throwable {
        this.A01.run();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3613Wc
    public final void AEn(float f) {
        this.A02.A08.setProgress(100.0f * (1.0f - (f / this.A00)));
        if (this.A03 != null) {
            C3120Cw c3120Cw = this.A03;
            float percentage = this.A00;
            c3120Cw.A07((int) ((percentage - f) * 1000.0f));
        }
    }
}
