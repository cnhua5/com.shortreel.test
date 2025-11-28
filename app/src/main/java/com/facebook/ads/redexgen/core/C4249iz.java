package com.facebook.ads.redexgen.core;

import androidx.media3.datasource.cache.CacheDataSink;

/* renamed from: com.facebook.ads.redexgen.X.iz, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C4249iz implements InterfaceC29254t {
    public InterfaceC3344Ln A02;
    public long A01 = CacheDataSink.DEFAULT_FRAGMENT_SIZE;
    public int A00 = 20480;

    public final C4249iz A00(InterfaceC3344Ln interfaceC3344Ln) {
        this.A02 = interfaceC3344Ln;
        return this;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC29254t
    public final C4248iy A59() {
        return new C4248iy((InterfaceC3344Ln) C3M.A01(this.A02), this.A01, this.A00);
    }
}
