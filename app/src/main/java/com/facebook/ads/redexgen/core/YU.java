package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.view.View;

/* loaded from: assets/audience_network.dex */
public class YU implements InterfaceC3594Vj {
    @Override // com.facebook.ads.redexgen.core.InterfaceC3594Vj
    public final void AHp(Throwable th, Object obj) {
        if (obj instanceof SM) {
            C3917dL adContext = ((SM) obj).A6e();
            if (adContext != null) {
                adContext.A0Q(th);
                return;
            }
            return;
        }
        if (!(obj instanceof View)) {
            return;
        }
        Context context = ((View) obj).getContext();
        if (!(context instanceof C3917dL)) {
            return;
        }
        ((C3917dL) context).A0Q(th);
    }
}
