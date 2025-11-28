package com.facebook.ads.redexgen.core;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.Arrays;

/* loaded from: assets/audience_network.dex */
public final class LS extends AbstractC3664Yd {
    public static byte[] A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public final ImageView A00;
    public final LinearLayout A01;
    public final ScrollView A02;
    public final O2 A03;
    public final C3917dL A04;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 24);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{-52, -21, -19, -11, 120, -95, -92, -88, -102, 85, 118, -103, 85, -121, -102, -91, -92, -89, -87, -98, -93, -100};
    }

    static {
        A01();
        A08 = (int) (AbstractC3620Wl.A02 * 8.0f);
        A07 = (int) (AbstractC3620Wl.A02 * 10.0f);
        A06 = (int) (AbstractC3620Wl.A02 * 44.0f);
    }

    public LS(C3917dL c3917dL, US us, String str) {
        super(c3917dL, us, str);
        this.A04 = c3917dL;
        this.A03 = O3.A00(this.A04.A02());
        this.A00 = new ImageView(getContext());
        this.A00.setPadding(A07, A07, A07, A07);
        this.A00.setColorFilter(-10459280);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A06, A06);
        layoutParams.gravity = 3;
        this.A00.setLayoutParams(layoutParams);
        this.A02 = new ScrollView(getContext());
        this.A02.setFillViewport(true);
        XP.A0K(this.A02, -218103809);
        this.A01 = new LinearLayout(getContext());
        this.A01.setOrientation(1);
        this.A01.setPadding(A08, A08, A08, A08);
        this.A02.addView(this.A01, new FrameLayout.LayoutParams(-1, -2));
        addView(this.A02, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3664Yd
    public final void A0N() {
        this.A00.setImageBitmap(XY.A01(XX.CROSS));
        this.A00.setOnClickListener(new ViewOnClickListenerC3683Yw(this));
        this.A00.setContentDescription(A00(4, 18, 29));
        C3668Yh c3668Yh = new C3668Yh(this.A04);
        c3668Yh.setData(this.A03.A0H(), XX.HIDE_AD);
        c3668Yh.setOnClickListener(new ViewOnClickListenerC3684Yx(this, c3668Yh));
        C3668Yh c3668Yh2 = new C3668Yh(this.A04);
        c3668Yh2.setData(this.A03.A0L(), XX.REPORT_AD);
        c3668Yh2.setOnClickListener(new ViewOnClickListenerC3685Yy(this, c3668Yh2));
        C3668Yh c3668Yh3 = new C3668Yh(this.A04);
        c3668Yh3.setData(this.A03.A0M(), XX.AD_CHOICES_ICON);
        c3668Yh3.setOnClickListener(new ViewOnClickListenerC3686Yz(this, c3668Yh3));
        LinearLayout.LayoutParams menuParams = new LinearLayout.LayoutParams(-2, -2);
        menuParams.setMargins(A08, A08, A08, A08);
        menuParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        XP.A0R(this.A01);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(linearLayout, layoutParams);
        linearLayout.addView(c3668Yh, menuParams);
        linearLayout.addView(c3668Yh2, menuParams);
        linearLayout.addView(c3668Yh3, menuParams);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3664Yd
    public final void A0O() {
        XP.A0G(this);
        XP.A0H(this);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3664Yd
    public final void A0P(O6 o6, O4 o4) {
        String strA0H;
        XX xx;
        int i;
        this.A00.setOnClickListener(null);
        if (o4 == O4.A06) {
            strA0H = this.A03.A0F();
            xx = XX.REPORT_AD;
            i = -552389;
        } else {
            strA0H = this.A03.A0H();
            xx = XX.HIDE_AD;
            i = -13272859;
        }
        C3662Yb c3662YbA0I = new C3662Yb(this.A04, this.A0B).A0I(strA0H);
        String title = this.A03.A0D();
        C3662Yb c3662YbA0H = c3662YbA0I.A0H(title);
        String title2 = o6.A04();
        C3663Yc adHiddenView = c3662YbA0H.A0F(title2).A0K(false).A0E(xx).A0D(i).A0L(false).A0J(false).A0M();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        XP.A0R(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(adHiddenView, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3664Yd
    public final void A0Q(O6 o6, O4 o4) {
        boolean isReportFlow = o4 == O4.A06;
        C3682Yv c3682Yv = new C3682Yv(this.A04, o6, this.A0B, isReportFlow ? XX.REPORT_AD : XX.HIDE_AD);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        this.A00.setImageBitmap(XY.A01(XX.BACK_ARROW));
        this.A00.setOnClickListener(new Z0(this));
        this.A00.setContentDescription(A00(0, 4, 114));
        XP.A0R(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(c3682Yv, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3664Yd
    public final boolean A0R() {
        return true;
    }
}
