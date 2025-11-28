package com.facebook.ads.redexgen.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Bj, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC3083Bj implements InterfaceC4038fK {
    public final EnumC4030fC A00;
    public final AbstractC28551z A01;

    public AbstractC3083Bj(AbstractC28551z abstractC28551z, EnumC4030fC enumC4030fC) {
        this.A01 = abstractC28551z;
        this.A00 = enumC4030fC;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4038fK
    public void A45(Map<InterfaceC4021f2, EnumC4043fP> map, Map<SyncModifiableBundle, EnumC4030fC> map2) {
        map2.put(null, this.A00);
    }
}
