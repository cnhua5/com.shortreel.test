package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import java.util.Map;

/* loaded from: assets/audience_network.dex */
public class FF extends AbstractC3989eW {
    public final /* synthetic */ US A00;
    public final /* synthetic */ XH A01;
    public final /* synthetic */ C3884cn A02;
    public final /* synthetic */ FD A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ Map A05;

    public FF(FD fd, String str, C3884cn c3884cn, US us, Map map, XH xh) {
        this.A03 = fd;
        this.A04 = str;
        this.A02 = c3884cn;
        this.A00 = us;
        this.A05 = map;
        this.A01 = xh;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3989eW
    public final void A03() {
        if (!this.A03.A02.A0Z() && !TextUtils.isEmpty(this.A04) && !this.A03.A05.get(this.A02.A02())) {
            this.A00.AB5(this.A04, new C3702Zp(this.A05).A03(this.A03.A03).A02(this.A01).A05());
            N3.A07(this.A03.A00, this.A03.A06);
            this.A03.A05.put(this.A02.A02(), true);
        }
    }
}
