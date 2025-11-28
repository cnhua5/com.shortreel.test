package com.facebook.ads.redexgen.core;

import org.json.JSONException;

/* renamed from: com.facebook.ads.redexgen.X.Kk, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C3315Kk extends AbstractRunnableC3604Vt {
    public final /* synthetic */ C3696Zj A00;

    public C3315Kk(C3696Zj c3696Zj) {
        this.A00 = c3696Zj;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() throws JSONException {
        if (this.A00.A01) {
            return;
        }
        this.A00.A04(-1, null);
    }
}
