package com.facebook.ads.redexgen.core;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.aG, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3727aG implements View.OnClickListener {
    public final /* synthetic */ C3729aI A00;

    public ViewOnClickListenerC3727aG(C3729aI c3729aI) {
        this.A00 = c3729aI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A05();
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
