package com.facebook.ads.redexgen.core;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Yt, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3680Yt implements View.OnClickListener {
    public final /* synthetic */ C3682Yv A00;

    public ViewOnClickListenerC3680Yt(C3682Yv c3682Yv) {
        this.A00 = c3682Yv;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A02.A9U();
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
