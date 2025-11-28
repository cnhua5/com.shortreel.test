package com.facebook.ads.redexgen.core;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Yy */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3685Yy implements View.OnClickListener {
    public final /* synthetic */ C3668Yh A00;
    public final /* synthetic */ LS A01;

    public ViewOnClickListenerC3685Yy(LS ls, C3668Yh c3668Yh) {
        this.A01 = ls;
        this.A00 = c3668Yh;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A00.A01();
            this.A01.A0B.AEC(O4.A06);
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
