package com.facebook.ads.redexgen.core;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Yk */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3671Yk implements View.OnClickListener {
    public final /* synthetic */ LV A00;

    public ViewOnClickListenerC3671Yk(LV lv) {
        this.A00 = lv;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A0B.AEC(O4.A06);
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
