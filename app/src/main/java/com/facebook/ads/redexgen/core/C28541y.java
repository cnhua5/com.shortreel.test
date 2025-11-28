package com.facebook.ads.redexgen.core;

import com.facebook.ads.androidx.media3.common.ColorInfo;

/* renamed from: com.facebook.ads.redexgen.X.1y */
/* loaded from: assets/audience_network.dex */
public final class C28541y {
    public int A00;
    public int A01;
    public int A02;
    public byte[] A03;

    public C28541y() {
        this.A01 = -1;
        this.A00 = -1;
        this.A02 = -1;
    }

    public C28541y(ColorInfo colorInfo) {
        this.A01 = colorInfo.A02;
        this.A00 = colorInfo.A01;
        this.A02 = colorInfo.A03;
        this.A03 = colorInfo.A04;
    }

    public /* synthetic */ C28541y(ColorInfo colorInfo, C28531x c28531x) {
        this(colorInfo);
    }

    public final C28541y A00(int i) {
        this.A00 = i;
        return this;
    }

    public final C28541y A01(int i) {
        this.A01 = i;
        return this;
    }

    public final C28541y A02(int i) {
        this.A02 = i;
        return this;
    }

    public final ColorInfo A03() {
        return new ColorInfo(this.A01, this.A00, this.A02, this.A03);
    }
}
