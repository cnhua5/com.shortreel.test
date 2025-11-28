package com.facebook.ads.redexgen.core;

import android.content.DialogInterface;

/* renamed from: com.facebook.ads.redexgen.X.Op, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C3421Op extends AbstractRunnableC3604Vt {
    public final /* synthetic */ DialogInterface A00;
    public final /* synthetic */ DialogInterfaceOnClickListenerC3637Xc A01;

    public C3421Op(DialogInterfaceOnClickListenerC3637Xc dialogInterfaceOnClickListenerC3637Xc, DialogInterface dialogInterface) {
        this.A01 = dialogInterfaceOnClickListenerC3637Xc;
        this.A00 = dialogInterface;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        if (this.A01.A01.A02 != null) {
            this.A01.A01.A02.AGD(VZ.A03(this.A01.A01.A00), new C4010er().A05(this.A01.A01.A02(this.A01.A00.getText().toString())).A08());
        }
        this.A00.cancel();
    }
}
