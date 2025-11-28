package com.facebook.ads.redexgen.core;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nullable;

/* renamed from: com.facebook.ads.redexgen.X.Nl */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC3393Nl {

    @Nullable
    public static HandlerC3392Nk A00;
    public static final AtomicBoolean A01 = new AtomicBoolean();

    public static HandlerC3392Nk A00(C3891cu c3891cu) {
        if (A00 == null) {
            A00 = new HandlerC3392Nk(c3891cu);
        }
        return A00;
    }

    public static void A01(C3891cu c3891cu) {
        if (UA.A0F(c3891cu)) {
            A03(c3891cu);
        }
    }

    public static void A02(C3891cu c3891cu) {
        if (UA.A0E(c3891cu)) {
            A03(c3891cu);
        }
    }

    public static void A03(C3891cu c3891cu) {
        if (A01.compareAndSet(false, true)) {
            XJ.A01.execute(new C4127go(c3891cu));
        }
    }
}
