package com.facebook.ads.redexgen.core;

import java.io.FileNotFoundException;
import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.le, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C4399le implements InterfaceC3153Ed {
    public final int A00;

    public C4399le() {
        this(-1);
    }

    public C4399le(int i) {
        this.A00 = i;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3153Ed
    public final int A8R(int i) {
        if (this.A00 == -1) {
            if (i == 7) {
                return 6;
            }
            return 3;
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3153Ed
    public final long A8m(C3152Ec c3152Ec) {
        IOException iOException = c3152Ec.A03;
        if ((iOException instanceof C28622i) || (iOException instanceof FileNotFoundException) || (iOException instanceof C30309h) || (iOException instanceof C3163En) || C29314z.A00(iOException)) {
            return -9223372036854775807L;
        }
        return Math.min((c3152Ec.A00 - 1) * 1000, 5000);
    }
}
