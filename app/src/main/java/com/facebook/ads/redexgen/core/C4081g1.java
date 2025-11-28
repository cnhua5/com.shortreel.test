package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* renamed from: com.facebook.ads.redexgen.X.g1 */
/* loaded from: assets/audience_network.dex */
public final class C4081g1 extends AbstractC3413Oh {
    public final AbstractC3413Oh A00 = new C4082g2(this);
    public final C29646g A01;

    public C4081g1(C29646g c29646g) {
        this.A01 = c29646g;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3413Oh
    public final void A07(View view, AccessibilityEvent accessibilityEvent) {
        super.A07(view, accessibilityEvent);
        accessibilityEvent.setClassName(C29646g.class.getName());
        if ((view instanceof C29646g) && !A0B()) {
            C29646g c29646g = (C29646g) view;
            if (c29646g.getLayoutManager() != null) {
                c29646g.getLayoutManager().A1v(accessibilityEvent);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3413Oh
    public final void A08(View view, PS ps) {
        super.A08(view, ps);
        ps.A0O(C29646g.class.getName());
        if (!A0B() && this.A01.getLayoutManager() != null) {
            this.A01.getLayoutManager().A1H(ps);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3413Oh
    public final boolean A09(View view, int i, Bundle bundle) {
        if (super.A09(view, i, bundle)) {
            return true;
        }
        if (!A0B() && this.A01.getLayoutManager() != null) {
            return this.A01.getLayoutManager().A1X(i, bundle);
        }
        return false;
    }

    public final AbstractC3413Oh A0A() {
        return this.A00;
    }

    public final boolean A0B() {
        return this.A01.A1r();
    }
}
