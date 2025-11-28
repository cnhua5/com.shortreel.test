package com.facebook.ads.redexgen.core;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: com.facebook.ads.redexgen.X.dV */
/* loaded from: assets/audience_network.dex */
public class C3927dV extends ViewOutlineProvider {
    public final /* synthetic */ C3930dY A00;

    public C3927dV(C3930dY c3930dY) {
        this.A00 = c3930dY;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), 8.0f);
    }
}
