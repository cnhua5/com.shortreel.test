package com.facebook.ads.redexgen.core;

import com.facebook.ads.sync.SyncModifiableBundle;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.Bi, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC3082Bi implements InterfaceC4038fK {
    public final By A00;
    public final EnumC4043fP A01;

    public AbstractC3082Bi(By by, EnumC4043fP enumC4043fP) {
        this.A00 = by;
        this.A01 = enumC4043fP;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4038fK
    public void A45(Map<InterfaceC4021f2, EnumC4043fP> map, Map<SyncModifiableBundle, EnumC4030fC> map2) {
        map.put(this.A00, this.A01);
    }
}
