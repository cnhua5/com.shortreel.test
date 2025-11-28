package com.facebook.ads.redexgen.core;

import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;

/* renamed from: com.facebook.ads.redexgen.X.2p */
/* loaded from: assets/audience_network.dex */
public final class C28692p extends AbstractC3124Da {
    public static String[] A04 = {"hk0dnqphYZ0B2FA2HHbeoaEOUC9cHUBv", "tTD1hmxYdA3U5n9t8Z20NsAIS", "BfpeWRttIDT9n", "BdF5VvNpfNEd8dAFz8yBB3tju8j2QPKu", "opIRFI8OjkHX6xnIsWRzCqWD0", "Ob0oYr4gU4dgC4EVWukqT8XlG8BtSCcB", "HPuRIIJ62FmEL4YF0ip1f4WrSa12U9bK", "7SB"};
    public final ImageView A00;
    public final C3917dL A01;
    public final AbstractC3540Tf<C28833d> A02;
    public final AbstractC3540Tf<DQ> A03;

    public C28692p(C3917dL c3917dL) {
        this(c3917dL, false);
    }

    public C28692p(C3917dL c3917dL, boolean z) {
        ImageView.ScaleType scaleType;
        int color;
        super(c3917dL);
        this.A03 = new C3123Cz(this);
        this.A02 = new C3122Cy(this);
        this.A01 = c3917dL;
        this.A00 = new ImageView(c3917dL);
        if (!z) {
            scaleType = ImageView.ScaleType.FIT_CENTER;
            color = ViewCompat.MEASURED_STATE_MASK;
        } else {
            scaleType = ImageView.ScaleType.FIT_START;
            color = 0;
        }
        this.A00.setScaleType(scaleType);
        XP.A0K(this.A00, color);
        this.A00.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3124Da
    public final void A07() {
        super.A07();
        if (getVideoView() != null) {
            C3539Te<AbstractC3540Tf, C3538Td> eventBus = getVideoView().getEventBus();
            AbstractC3540Tf[] abstractC3540TfArr = new AbstractC3540Tf[2];
            String[] strArr = A04;
            if (strArr[3].charAt(25) != strArr[5].charAt(25)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A04;
            strArr2[7] = "Nqq";
            strArr2[2] = "4efeQvUmAeHBj";
            abstractC3540TfArr[0] = this.A03;
            abstractC3540TfArr[1] = this.A02;
            eventBus.A03(abstractC3540TfArr);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3124Da
    public final void A08() {
        if (getVideoView() != null) {
            getVideoView().getEventBus().A04(this.A02, this.A03);
        }
        super.A08();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.A00.layout(0, 0, i3 - i, i4 - i2);
    }

    public void setImage(String str) {
        setImage(str, null);
    }

    public void setImage(String str, InterfaceC3701Zo interfaceC3701Zo) {
        if (str == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        KZ downloadImageTask = new KZ(this.A00, this.A01).A04();
        if (interfaceC3701Zo != null) {
            downloadImageTask.A06(interfaceC3701Zo);
        }
        downloadImageTask.A07(str);
    }
}
