package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.fd, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C4057fd extends AbstractRunnableC3591Vg {
    public final /* synthetic */ C4054fa A00;
    public final /* synthetic */ V1 A01;

    public C4057fd(C4054fa c4054fa, V1 v1) {
        this.A00 = c4054fa;
        this.A01 = v1;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3591Vg
    public final void A01() {
        if (this.A00.A00.A00() != null) {
            this.A00.A00.A00().onAdError(WT.A00(this.A01));
        }
    }
}
