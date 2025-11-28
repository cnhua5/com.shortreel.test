package com.facebook.ads.redexgen.core;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Zs, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC3705Zs {
    public static void A00(View view, boolean z, View.OnClickListener onClickListener) {
        if (!z) {
            view.setOnClickListener(onClickListener);
        } else {
            if (!z) {
                return;
            }
            ViewOnClickListenerC3704Zr viewOnClickListenerC3704Zr = new ViewOnClickListenerC3704Zr(onClickListener);
            view.setOnClickListener(viewOnClickListenerC3704Zr);
            view.setOnTouchListener(new ViewOnTouchListenerC3703Zq(viewOnClickListenerC3704Zr));
        }
    }
}
