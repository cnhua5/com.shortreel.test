package com.facebook.ads.redexgen.core;

import android.transition.ChangeBounds;
import android.transition.Explode;
import android.transition.TransitionSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* loaded from: assets/audience_network.dex */
public final class LV extends AbstractC3664Yd {
    public static String[] A03 = {"ps9u6Kn8p", "fRCCllxRFm9XYnsS5Nz0CDYYbd8rz98F", "veZY5LUK4HkumILqtvhVtf9OT9QK1Jmh", "8c6Edyt19YE2bwpDp37rWBgdyfN4I4si", "Dgwj6SSLqT", "biYcUlACC5CMDg3zbjwwDR7mq5XP76DA", "rp5V5gFYHfFnaijOqqdMDMWavMrEx7HP", "ycj43TNZcka4uMSCxDz6fuqQ2r9gi3g6"};
    public static final int A04 = (int) (AbstractC3620Wl.A02 * 8.0f);
    public final RelativeLayout A00;
    public final O2 A01;
    public final C3917dL A02;

    public LV(C3917dL c3917dL, US us, String str, N9 n9, InterfaceC3649Xo interfaceC3649Xo, InterfaceC3648Xn interfaceC3648Xn) {
        super(c3917dL, us, str, n9, interfaceC3649Xo, interfaceC3648Xn);
        this.A02 = c3917dL;
        this.A01 = O3.A00(c3917dL.A02());
        this.A00 = new RelativeLayout(getContext());
        addView(this.A00, new RelativeLayout.LayoutParams(-1, -1));
        XP.A0K(this.A00, -1728053248);
        this.A00.setOnClickListener(new ViewOnClickListenerC3669Yi(this));
    }

    public static RelativeLayout.LayoutParams A00(boolean z) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, z ? -1 : -2);
        layoutParams.addRule(12);
        return layoutParams;
    }

    private void A01() {
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new ChangeBounds()).addTransition(new Explode());
        XP.A0T(this, transitionSet);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3664Yd
    public final void A0N() {
        O6 o6A0A = this.A01.A0A();
        C3679Ys c3679Ys = new C3679Ys(this.A02);
        c3679Ys.setInfo(XX.HIDE_AD, this.A01.A0H(), this.A01.A0G());
        c3679Ys.setOnClickListener(new ViewOnClickListenerC3670Yj(this));
        O6 o6A0B = this.A01.A0B();
        C3679Ys c3679Ys2 = new C3679Ys(this.A02);
        c3679Ys2.setInfo(XX.REPORT_AD, this.A01.A0L(), this.A01.A0K());
        c3679Ys2.setOnClickListener(new ViewOnClickListenerC3671Yk(this));
        C3679Ys c3679Ys3 = new C3679Ys(this.A02);
        c3679Ys3.setInfo(XX.AD_CHOICES_ICON, this.A01.A0M(), "");
        c3679Ys3.setOnClickListener(new ViewOnClickListenerC3672Yl(this));
        LinearLayout.LayoutParams itemParams = new LinearLayout.LayoutParams(-1, -2);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setClickable(true);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(A04 * 2, A04, A04 * 2, A04);
        XP.A0K(linearLayout, -1);
        if (!o6A0A.A05().isEmpty()) {
            linearLayout.addView(c3679Ys, itemParams);
        }
        if (!o6A0B.A05().isEmpty()) {
            linearLayout.addView(c3679Ys2, itemParams);
        }
        linearLayout.addView(c3679Ys3, itemParams);
        A01();
        this.A00.removeAllViews();
        this.A00.addView(linearLayout, A00(false));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3664Yd
    public final void A0O() {
        XP.A0G(this);
        this.A00.removeAllViews();
        XP.A0H(this);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3664Yd
    public final void A0P(O6 o6, O4 o4) {
        String strA0E;
        int i;
        String strA01;
        if (o4 == O4.A05) {
            return;
        }
        boolean z = o4 == O4.A06;
        C3662Yb c3662Yb = new C3662Yb(this.A02, this.A0B);
        if (z) {
            O2 o2 = this.A01;
            if (A03[4].length() != 10) {
                throw new RuntimeException();
            }
            A03[6] = "KfE81dulHFmzGO7NxqDM7oaE1pV2dKkX";
            strA0E = o2.A0F();
        } else {
            strA0E = this.A01.A0E();
        }
        C3662Yb c3662YbA0E = c3662Yb.A0I(strA0E).A0H(this.A01.A0D()).A0F(o6.A04()).A0E(z ? XX.REPORT_AD : XX.HIDE_AD);
        if (z) {
            i = -552389;
        } else {
            i = -13272859;
        }
        C3662Yb c3662YbA0D = c3662YbA0E.A0D(i);
        if (this.A0A != null) {
            N9 n9 = this.A0A;
            if (A03[1].charAt(11) != 'X') {
                strA01 = n9.A01();
            } else {
                A03[0] = "vLdx3pZGf";
                strA01 = n9.A01();
            }
        } else {
            strA01 = "";
        }
        C3663Yc adHiddenView = c3662YbA0D.A0G(strA01).A0M();
        XP.A0K(adHiddenView, -1);
        XP.A0R(this);
        this.A00.removeAllViews();
        this.A00.addView(adHiddenView, A00(true));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3664Yd
    public final void A0Q(O6 o6, O4 o4) {
        String strA0H;
        boolean z = o4 == O4.A06;
        C3917dL c3917dL = this.A02;
        InterfaceC3666Yf interfaceC3666Yf = this.A0B;
        if (z) {
            strA0H = this.A01.A0L();
        } else {
            strA0H = this.A01.A0H();
        }
        C3682Yv c3682Yv = new C3682Yv(c3917dL, o6, interfaceC3666Yf, strA0H, z ? XX.REPORT_AD : XX.HIDE_AD);
        c3682Yv.setClickable(true);
        XP.A0K(c3682Yv, -1);
        c3682Yv.setPadding(A04 * 2, A04, A04 * 2, A04);
        A01();
        this.A00.removeAllViews();
        RelativeLayout relativeLayout = this.A00;
        String[] strArr = A03;
        if (strArr[3].charAt(9) == strArr[5].charAt(9)) {
            throw new RuntimeException();
        }
        A03[1] = "OoQvJ70CiRWXlhIiWSDPNsGTFrOY4nX1";
        relativeLayout.addView(c3682Yv, A00(false));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3664Yd
    public final boolean A0R() {
        return false;
    }
}
