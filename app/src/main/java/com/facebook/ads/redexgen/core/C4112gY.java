package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeProvider;

/* renamed from: com.facebook.ads.redexgen.X.gY */
/* loaded from: assets/audience_network.dex */
public class C4112gY extends C3412Og {
    @Override // com.facebook.ads.redexgen.core.C3412Og
    public final View.AccessibilityDelegate A00(AbstractC3413Oh abstractC3413Oh) {
        return new C3410Oe(this, abstractC3413Oh);
    }

    @Override // com.facebook.ads.redexgen.core.C3412Og
    public final PU A01(View.AccessibilityDelegate accessibilityDelegate, View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = accessibilityDelegate.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new PU(accessibilityNodeProvider);
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.C3412Og
    public final boolean A02(View.AccessibilityDelegate accessibilityDelegate, View view, int i, Bundle bundle) {
        return accessibilityDelegate.performAccessibilityAction(view, i, bundle);
    }
}
