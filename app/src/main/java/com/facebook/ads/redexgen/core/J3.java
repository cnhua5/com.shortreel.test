package com.facebook.ads.redexgen.core;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* loaded from: assets/audience_network.dex */
public class J3 implements InterfaceC3701Zo {
    public final /* synthetic */ C3271Is A00;

    public J3(C3271Is c3271Is) {
        this.A00 = c3271Is;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3701Zo
    public final void ADT(C3700Zn c3700Zn) {
        if (this.A00.A02 != null && c3700Zn.A00() != null) {
            this.A00.A02.setImageBitmap(c3700Zn.A00());
            this.A00.A02.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.A00.A02.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
    }
}
