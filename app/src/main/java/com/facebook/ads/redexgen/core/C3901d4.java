package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;

/* renamed from: com.facebook.ads.redexgen.X.d4 */
/* loaded from: assets/audience_network.dex */
public final class C3901d4 {
    public KE A00;
    public final C3368Ml A01;
    public final C3378Mw A02;
    public final N0 A03;
    public final N9 A04;
    public final C3917dL A05;
    public final C3560Ua A06;
    public static final int A09 = (int) (AbstractC3620Wl.A02 * 4.0f);
    public static final int A07 = (int) (AbstractC3620Wl.A02 * 72.0f);
    public static final int A08 = (int) (AbstractC3620Wl.A02 * 8.0f);

    public C3901d4(C3917dL c3917dL, US us, AbstractC4192hy abstractC4192hy) {
        this.A05 = c3917dL;
        this.A06 = new C3560Ua(abstractC4192hy.A25(), us);
        this.A01 = abstractC4192hy.A1z();
        this.A02 = abstractC4192hy.A20().A0I();
        this.A04 = abstractC4192hy.A23();
        this.A03 = abstractC4192hy.A20().A0K();
    }

    private View A00(KE ke) {
        C3737aQ c3737aQ = new C3737aQ(this.A05, this.A01.A01(), true, false, false);
        c3737aQ.A04(this.A02.A0F(), this.A02.A04(), null, false, true);
        c3737aQ.setAlignment(17);
        C3731aK c3731aK = new C3731aK(this.A05);
        XP.A0K(c3731aK, 0);
        c3731aK.setRadius(50);
        new KZ(c3731aK, this.A05).A04().A07(this.A04.A01());
        LinearLayout linearLayout = new LinearLayout(this.A05);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.addView(c3731aK, new LinearLayout.LayoutParams(A07, A07));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(0, A08, 0, A08);
        linearLayout.addView(c3737aQ, layoutParams);
        if (ke != null) {
            XP.A0H(ke);
            linearLayout.addView(ke, layoutParams);
            if (TextUtils.isEmpty(ke.getText())) {
                XP.A0F(ke);
            }
        }
        return linearLayout;
    }

    private C29646g A01() {
        C29646g c29646g = new C29646g(this.A05);
        c29646g.setLayoutManager(new C4097gI(this.A05, 0, false));
        c29646g.setAdapter(new C3151Eb(this.A05, this.A03.A02(), A09, this.A00));
        return c29646g;
    }

    private final EnumC3900d3 A02() {
        if (!this.A03.A02().isEmpty()) {
            return EnumC3900d3.A03;
        }
        return EnumC3900d3.A02;
    }

    public final Pair<EnumC3900d3, View> A03(KE ke) {
        View viewA01;
        this.A00 = ke;
        EnumC3900d3 enumC3900d3A02 = A02();
        switch (C3899d2.A00[enumC3900d3A02.ordinal()]) {
            case 1:
                viewA01 = A01();
                break;
            default:
                viewA01 = A00(this.A00);
                break;
        }
        AbstractC3562Uc.A04(viewA01, this.A06, UZ.A0S);
        return new Pair<>(enumC3900d3A02, viewA01);
    }
}
