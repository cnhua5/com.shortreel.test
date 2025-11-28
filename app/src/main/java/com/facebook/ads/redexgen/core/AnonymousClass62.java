package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;

/* renamed from: com.facebook.ads.redexgen.X.62 */
/* loaded from: assets/audience_network.dex */
public class AnonymousClass62 extends DV {
    public final /* synthetic */ C3356Lz A00;

    public AnonymousClass62(C3356Lz c3356Lz) {
        this.A00 = c3356Lz;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3540Tf
    /* renamed from: A00 */
    public final void A03(DW dw) {
        new Handler(Looper.getMainLooper()).post(new Y4(this));
    }
}
