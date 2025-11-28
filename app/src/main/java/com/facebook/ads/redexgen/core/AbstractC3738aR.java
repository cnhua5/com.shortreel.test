package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: com.facebook.ads.redexgen.X.aR, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC3738aR {
    public static final int A00 = XP.A00();

    public static void A00(C3917dL c3917dL, ViewGroup viewGroup, String str) {
        new KZ(viewGroup, c3917dL).A07(str);
        View view = new View(c3917dL);
        view.setId(A00);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        XP.A0P(view, c3917dL);
        viewGroup.addView(view, 0);
    }
}
