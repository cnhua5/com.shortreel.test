package com.facebook.ads.redexgen.core;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Ya, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3661Ya implements View.OnClickListener {
    public final /* synthetic */ C3663Yc A00;

    public ViewOnClickListenerC3661Ya(C3663Yc c3663Yc) {
        this.A00 = c3663Yc;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A04.AAg();
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
