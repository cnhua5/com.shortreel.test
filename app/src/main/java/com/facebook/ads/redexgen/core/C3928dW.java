package com.facebook.ads.redexgen.core;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* renamed from: com.facebook.ads.redexgen.X.dW */
/* loaded from: assets/audience_network.dex */
public class C3928dW extends ViewOutlineProvider {
    public final /* synthetic */ float A00;
    public final /* synthetic */ C3930dY A01;

    public C3928dW(C3930dY c3930dY, float f) {
        this.A01 = c3930dY;
        this.A00 = f;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.A00);
    }
}
