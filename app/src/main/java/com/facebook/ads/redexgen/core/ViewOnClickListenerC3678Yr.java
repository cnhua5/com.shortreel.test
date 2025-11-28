package com.facebook.ads.redexgen.core;

import android.view.View;

/* renamed from: com.facebook.ads.redexgen.X.Yr */
/* loaded from: assets/audience_network.dex */
public class ViewOnClickListenerC3678Yr implements View.OnClickListener {
    public final /* synthetic */ O6 A00;
    public final /* synthetic */ C3668Yh A01;
    public final /* synthetic */ LU A02;

    public ViewOnClickListenerC3678Yr(LU lu, C3668Yh c3668Yh, O6 o6) {
        this.A02 = lu;
        this.A01 = c3668Yh;
        this.A00 = o6;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        if (AbstractC3596Vl.A02(this)) {
            return;
        }
        try {
            this.A01.A01();
            this.A02.A0B.AEP(this.A00);
        } catch (Throwable th) {
            AbstractC3596Vl.A00(th, this);
        }
    }
}
