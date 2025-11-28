package com.facebook.ads.redexgen.core;

import java.util.concurrent.Executor;

/* renamed from: com.facebook.ads.redexgen.X.Xd, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C3638Xd {
    public static C3638Xd A02;
    public final C3418Om A00;
    public final C3640Xf A01;

    public C3638Xd(C3917dL c3917dL, Executor executor, TE te) {
        this.A01 = new C3640Xf(c3917dL);
        this.A00 = new C3418Om(executor, te, c3917dL);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(C3917dL c3917dL, Executor executor, TE te) {
        if (!U7.A1X(c3917dL)) {
            return;
        }
        if (A02 == null) {
            A02 = new C3638Xd(c3917dL, executor, te);
            A02.A00();
        } else {
            A02.A02(te);
        }
    }

    private void A02(TE te) {
        this.A00.A07(te);
    }
}
