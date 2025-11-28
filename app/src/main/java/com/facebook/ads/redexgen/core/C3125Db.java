package com.facebook.ads.redexgen.core;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Db, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C3125Db implements InterfaceC3931dZ {
    public final View A00;
    public final C3917dL A01;

    public C3125Db(C3917dL c3917dL, View view) {
        this.A01 = c3917dL;
        this.A00 = view;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3931dZ
    public final double A9N() {
        C3991eY result = C3990eX.A0E(this.A00, 0, this.A01);
        return result.A00();
    }
}
