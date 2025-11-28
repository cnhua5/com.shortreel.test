package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.text.NumberFormat;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C29355d extends AbstractC3301Jw {
    public static byte[] A0L;
    public static String[] A0M = {"zra6hnpaifP7bxfZB5bQOHnqie2tQjg", "wy9og3M9LeWlDzkU0RS7zgtaq3xQKlMR", "jyAiwm88v9hsYzrfl9gFIABQTfRULZfl", "Wwy1p0nUO1H5ggrsb6VvEsAvpBZyxSvp", "wjN7zQjrZyyYli8cgu97rk5B2y3BycTh", "DSxnyYt0igg0K0GbJ5jSMl2rvJzineXI", "irrLwQMNjn2DglpbBC8hfvG7oGwbzPRC", "9jAewdJckPVrzkqluL1z0QkIRDh51Ovv"};
    public static final int A0N;
    public static final int A0O;
    public static final int A0P;
    public static final int A0Q;
    public static final int A0R;
    public static final int A0S;
    public static final int A0T;
    public static final int A0U;
    public static final int A0V;
    public static final int A0W;
    public static final int A0X;
    public static final int A0Y;
    public static final int A0Z;
    public static final int A0a;
    public static final int A0b;
    public static final int A0c;
    public View A00;
    public View A01;
    public ImageView A02;
    public C3917dL A03;
    public C3614Wd A04;
    public AbstractC3647Xm A05;
    public AbstractC3647Xm A06;
    public AbstractC3751ae A07;
    public C3901d4 A08;
    public C3907dA A09;
    public CU A0A;
    public boolean A0B;
    public boolean A0C;
    public final Handler A0D;
    public final Handler A0E;
    public final InterfaceC3648Xn A0F;
    public final InterfaceC3728aH A0G;
    public final C3729aI A0H;
    public final C3755ai A0I;
    public final E1 A0J;
    public final C3120Cw A0K;

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0L, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 85);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A0L = new byte[]{-23, -117, 1, -6, 15, -2, 24, 12, 13, -6, 11, 13, 2, 7, 0, 24, -6, 7, 2, 6, -6, 13, 2, 8, 7, 12, 24, 9, 5, -6, 18, -2, -3, 26, 29, 33, 19, 45, 32, 19, 37, 15, 32, 18, 45, 33, 17, 32, 19, 19, 28, 45, 33, 22, 29, 37, 28, -7, -29, -11, 1, -25, -16, -26, 1, -27, -29, -12, -26, 1, -11, -22, -15, -7, -16, -17, -19, -33, -20, -35, -26, -29, -35, -27};
    }

    static {
        A0C();
        A0Q = (int) (AbstractC3620Wl.A02 * 16.0f);
        A0b = (int) (AbstractC3620Wl.A02 * 12.0f);
        A0N = (int) (AbstractC3620Wl.A02 * 8.0f);
        A0O = (int) (AbstractC3620Wl.A02 * 10.0f);
        A0W = (int) (AbstractC3620Wl.A02 * 20.0f);
        A0X = (int) (AbstractC3620Wl.A02 * 13.0f);
        A0R = (int) (AbstractC3620Wl.A02 * 48.0f);
        A0a = (int) (AbstractC3620Wl.A02 * 14.0f);
        A0Y = (int) (AbstractC3620Wl.A02 * 12.0f);
        A0P = (int) (AbstractC3620Wl.A02 * 8.0f);
        A0Z = OP.A02(-1, 77);
        A0V = (int) (AbstractC3620Wl.A02 * 16.0f);
        A0c = (int) (AbstractC3620Wl.A02 * 12.0f);
        A0S = (int) (AbstractC3620Wl.A02 * 12.0f);
        A0T = (int) (AbstractC3620Wl.A02 * 16.0f);
        A0U = (int) (AbstractC3620Wl.A02 * 48.0f);
    }

    public C29355d(C3755ai c3755ai) {
        super(c3755ai, false);
        this.A0D = new Handler(Looper.getMainLooper());
        this.A0E = new Handler(Looper.getMainLooper());
        this.A0C = false;
        this.A0B = false;
        this.A03 = c3755ai.A06();
        this.A06 = c3755ai.A0C();
        this.A05 = c3755ai.A0B();
        this.A0I = c3755ai;
        this.A01 = new View(this.A03);
        XP.A0I(this.A01);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
        layoutParams.addRule(13);
        addView(this.A01, layoutParams);
        A09();
        this.A0F = c3755ai.A0D();
        AbstractC3738aR.A00(c3755ai.A06(), this, getAdInfo().A0H().A08());
        this.A0J = A01(c3755ai);
        XP.A0I(this.A0J);
        getAdDetailsView().bringToFront();
        if (!A03()) {
            this.A0K = A02(c3755ai);
        } else {
            this.A0K = null;
        }
        if (getAdDataBundle().A1l()) {
            if (this.A0K != null) {
                this.A0K.setVisibility(8);
            }
            getAdDetailsView().setVisibility(8);
            A08();
        }
        A1R();
        this.A08 = new C3901d4(this.A03, c3755ai.A07(), getAdDataBundle());
        this.A0G = new C3297Js(this);
        this.A0H = new C3729aI(c3755ai, getAdDataBundle(), this.A0J, this.A0K, getAdDetailsView(), this.A0F, this.A0G);
        C3615Wg c3615WgA02 = super.A09.A02(getAdDataBundle());
        this.A03.A0H().A00(c3615WgA02.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(super.A09);
        if (c3615WgA02.A00) {
            this.A0J.getVideoImplView().setOnClickListener(new ViewOnClickListenerC3758al(this));
        } else if (U7.A1K(getAdContextWrapper())) {
            AbstractC3705Zs.A00(this.A0J.getVideoImplView(), U7.A1L(getAdContextWrapper()), new ViewOnClickListenerC3759am(this));
        }
        if (c3755ai.A05().A1f()) {
            if (this.A0I.A05().A1i()) {
                this.A07 = new JR(c3755ai);
            } else {
                this.A07 = new JS(c3755ai);
            }
            View view = this.A07;
            ViewGroup.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            addView(view, layoutParams2);
            getAdDetailsView().setVisibility(8);
        }
    }

    private E1 A01(C3755ai c3755ai) {
        RelativeLayout.LayoutParams layoutParams;
        E1 e1 = (E1) c3755ai.A02();
        int iA1O = A1O(c3755ai.A0C());
        this.A02 = (ImageView) c3755ai.A03();
        if (!A03()) {
            ImageView imageView = this.A02;
            int i = AbstractC3301Jw.A0M;
            int i2 = AbstractC3301Jw.A0M;
            int toolbarHeight = AbstractC3301Jw.A0M;
            imageView.setPadding(i, i2, toolbarHeight, AbstractC3301Jw.A0M);
            int toolbarHeight2 = AbstractC3301Jw.A0N;
            layoutParams = new RelativeLayout.LayoutParams(toolbarHeight2, AbstractC3301Jw.A0N);
            int toolbarHeight3 = AbstractC3301Jw.A0L;
            layoutParams.setMargins(0, iA1O, toolbarHeight3, 0);
            layoutParams.addRule(11);
        } else {
            int toolbarHeight4 = AbstractC3751ae.A0J;
            layoutParams = new RelativeLayout.LayoutParams(toolbarHeight4, AbstractC3751ae.A0J);
            int i3 = A0T;
            int i4 = A0U;
            int toolbarHeight5 = A0T;
            layoutParams.setMargins(i3, i4, toolbarHeight5, A0S);
            layoutParams.addRule(9);
        }
        layoutParams.addRule(10);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        if (getAdDataBundle().A1l() && e1 != null) {
            View videoView = e1.getVideoView();
            int paddingLeft = e1.getVideoView().getPaddingLeft();
            int paddingTop = e1.getVideoView().getPaddingTop();
            int paddingRight = e1.getVideoView().getPaddingRight();
            int toolbarHeight6 = e1.getVideoView().getPaddingBottom();
            videoView.setPadding(paddingLeft, paddingTop, paddingRight, toolbarHeight6 + A0c);
        }
        layoutParams2.addRule(13);
        addView(e1, layoutParams2);
        e1.addView(this.A02, layoutParams);
        return e1;
    }

    private C3120Cw A02(C3755ai c3755ai) {
        C3120Cw c3120CwA0F = c3755ai.A0F();
        c3120CwA0F.A08(-1, AbstractC3301Jw.A0E, false);
        c3120CwA0F.setPadding(AbstractC3301Jw.A0Q, AbstractC3301Jw.A0Q, AbstractC3301Jw.A0Q, AbstractC3301Jw.A0Q);
        RelativeLayout.LayoutParams progressBarLayoutParams = new RelativeLayout.LayoutParams(-1, AbstractC3301Jw.A0P);
        progressBarLayoutParams.addRule(12);
        addView(c3120CwA0F, progressBarLayoutParams);
        return c3120CwA0F;
    }

    private void A04() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (this.A09 != null) {
            addView(this.A09.A0T(), layoutParams);
        }
    }

    private void A05() {
        addView(new C3767au(this.A0I.A06(), getAdDataBundle(), this.A0I.A08(), this.A0E, this.A0I.A0D()).A09(getCtaButton()));
    }

    private void A06() {
        XP.A0Z(this.A02, getCtaButton(), getAdDetailsView(), this.A01, this.A0H, this.A0I.A0C());
        for (InterfaceC3934dc interfaceC3934dc : this.A0J.getPlugins()) {
            if (interfaceC3934dc instanceof C2R) {
                this.A0J.A0j(interfaceC3934dc);
                return;
            }
        }
    }

    private void A07() {
        if (getAnimationPlugin() != null) {
            getAnimationPlugin().A0H();
            this.A0J.A0j(getAnimationPlugin());
        }
    }

    private void A08() {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        A0D(relativeLayout);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.setMargins(0, 0, A0Q, 0);
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams appMetadataLayoutParams = new RelativeLayout.LayoutParams(-2, -2);
        appMetadataLayoutParams.setMargins(A0Q, A0b, A0Q, A0b);
        appMetadataLayoutParams.addRule(12);
        relativeLayout2.addView(relativeLayout, layoutParams2);
        KE ctaButton = getCtaButton();
        ctaButton.setTextSize(14.0f);
        ctaButton.setIncludeFontPadding(false);
        ctaButton.setTextColor(-1);
        layoutParams2.addRule(0, ctaButton.getId());
        if (!getAdDataBundle().A1j()) {
            ctaButton.setPadding(A0O, A0O, A0O, A0O);
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(6, relativeLayout.getId());
            layoutParams.addRule(8, relativeLayout.getId());
            ctaButton.setBackgroundColor(-12549889);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            XP.A0Q(ctaButton, XP.A06(-16738826, A0N));
            ctaButton.setPadding(A0W, A0X, A0W, A0X);
            ctaButton.setStateListAnimator(null);
            XP.A0V(ctaButton);
        }
        layoutParams.addRule(11);
        if (ctaButton.getParent() != null) {
            XP.A0Z(ctaButton);
        }
        relativeLayout2.addView(ctaButton, layoutParams);
        addView(relativeLayout2, appMetadataLayoutParams);
        relativeLayout2.bringToFront();
    }

    private void A09() {
        if (this.A06 == null) {
            return;
        }
        this.A0A = new CU(this.A06, 400, -this.A06.getToolbarHeight(), 0);
    }

    private void A0A() {
        new C3560Ua(getAdDataBundle().A25(), getAdEventManager()).A04(UZ.A0z, null);
        if (!getAdInfo().A0V()) {
            return;
        }
        super.A0A.set(true);
        XP.A0R(this);
        XP.A0Z(this.A0K, this.A0H, this.A00);
        XP.A0J(this.A06);
        Pair<EnumC3900d3, View> pairA03 = this.A08.A03(getCtaButton());
        this.A00 = (View) pairA03.second;
        A0E((EnumC3900d3) pairA03.first);
        if (getAdInfo().A0K().A00() >= 0) {
            this.A0B = true;
            if (this.A06 != null) {
                this.A06.setToolbarActionMode(getAdDataBundle().A2G() ? 8 : 2);
                this.A06.setProgressImmediate(0.0f);
            }
            this.A04 = new C3614Wd((int) getAdInfo().A0K().A00(), 20.0f, 20L, new Handler(Looper.getMainLooper()), new C3295Jq(this));
            this.A04.A07();
        }
    }

    private void A0B() {
        if (this.A0A != null) {
            this.A0A.A42(true, false);
        }
        if (!A03() && !getAdDataBundle().A1l() && getAdDetailsAnimation() != null) {
            CU adDetailsAnimation = getAdDetailsAnimation();
            String[] strArr = A0M;
            if (strArr[3].charAt(21) == strArr[6].charAt(21)) {
                throw new RuntimeException();
            }
            A0M[1] = "NNplzEPPEJhw482VYN3vhqCWu3reteuX";
            adDetailsAnimation.A42(true, false);
        }
    }

    private void A0D(RelativeLayout relativeLayout) {
        int i;
        String formattingRatingCount;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(A0R, A0R);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        C3731aK c3731aK = new C3731aK(this.A03);
        XP.A0K(c3731aK, 0);
        XP.A0I(c3731aK);
        new KZ(c3731aK, this.A03).A05(A0R, A0R).A07(getAdDataBundle().A23().A01());
        TextView textView = new TextView(this.A03);
        XP.A0I(textView);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setTextColor(getAdDataBundle().A1z().A01().A07(true));
        textView.setText(getAdDataBundle().A20().A0I().A0F());
        textView.setTextSize(!getAdDataBundle().A1j() ? 16.0f : 17.0f);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        C3917dL c3917dL = this.A03;
        if (!getAdDataBundle().A1j()) {
            i = A0a;
        } else {
            i = A0Y;
        }
        C3733aM c3733aM = new C3733aM(c3917dL, i, 5, A0Z, -1);
        c3733aM.setGravity(16);
        LinearLayout.LayoutParams ratingCountParams = new LinearLayout.LayoutParams(-2, -1);
        TextView textView2 = new TextView(this.A03);
        textView2.setTextColor(getAdDataBundle().A1z().A01().A07(true));
        textView2.setGravity(16);
        textView2.setIncludeFontPadding(false);
        if (!getAdDataBundle().A1j()) {
            textView2.setTextSize(13.0f);
        }
        LinearLayout.LayoutParams starRatingContainerParams = new LinearLayout.LayoutParams(-2, -1);
        starRatingContainerParams.leftMargin = A0P;
        LinearLayout linearLayout = new LinearLayout(this.A03);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        RelativeLayout.LayoutParams ratingInfoContainerParams = new RelativeLayout.LayoutParams(-2, A0V);
        ratingInfoContainerParams.topMargin = A0P / 2;
        ratingInfoContainerParams.addRule(3, textView.getId());
        linearLayout.addView(c3733aM, ratingCountParams);
        linearLayout.addView(textView2, starRatingContainerParams);
        RelativeLayout.LayoutParams iconParams = new RelativeLayout.LayoutParams(-2, -2);
        iconParams.leftMargin = A0P;
        iconParams.addRule(1, c3731aK.getId());
        iconParams.addRule(15);
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        relativeLayout2.addView(linearLayout, ratingInfoContainerParams);
        relativeLayout2.addView(textView);
        relativeLayout.addView(relativeLayout2, iconParams);
        relativeLayout.addView(c3731aK, layoutParams);
        if (TextUtils.isEmpty(getAdDataBundle().A20().A0I().A0B())) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        c3733aM.setRating(Float.parseFloat(getAdDataBundle().A20().A0I().A0B()));
        if (getAdDataBundle().A20().A0I().A08() == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(A03(0, 1, 108));
        if (!getAdDataBundle().A1j()) {
            formattingRatingCount = NumberFormat.getNumberInstance().format(Integer.parseInt(getAdDataBundle().A20().A0I().A08()));
        } else {
            formattingRatingCount = AbstractC3629Wu.A01(Integer.parseInt(getAdDataBundle().A20().A0I().A08()));
        }
        sb.append(formattingRatingCount);
        String formattingRatingCount2 = A03(1, 1, 13);
        sb.append(formattingRatingCount2);
        String formattingRatingCount3 = sb.toString();
        textView2.setText(formattingRatingCount3);
    }

    private void A0E(EnumC3900d3 enumC3900d3) {
        if (!getAdDataBundle().A20().A0K().A02().isEmpty()) {
            if (getAdDataBundle().A20().A0K().A03()) {
                this.A09 = new C3907dA(this.A03, getAdDataBundle(), this.A0F, getCtaButton(), this.A0E, this.A0I.A08());
                XP.A0Z(this.A06, getAdDetailsView(), this.A02);
                A04();
                return;
            }
        } else if (getAdDataBundle().A20().A0K().A03() || getAdDataBundle().A20().A0K().A04()) {
            A06();
            A05();
            return;
        }
        A0F(enumC3900d3);
    }

    private void A0F(EnumC3900d3 enumC3900d3) {
        this.A0J.A0k(false);
        this.A0J.setVisibility(8);
        if (this.A06 instanceof C3399Nr) {
            AbstractC3647Xm abstractC3647Xm = this.A05;
            if (A0M[2].charAt(18) == 'X') {
                throw new RuntimeException();
            }
            String[] strArr = A0M;
            strArr[3] = "VBTxPCVQSRRVVKfJEBHdIagRaEa9moGI";
            strArr[6] = "iS4EeCSjafPAdymtQeFXdNKcyC2MGxGr";
            if (abstractC3647Xm != null) {
                XP.A0F(this.A06);
                this.A06 = this.A05;
                XP.A0J(this.A06);
            }
        }
        switch (enumC3900d3) {
            case A03:
                AbstractC3708Zv oldEndCardAdDetailsView = getOldEndCardAdDetailsView();
                if (A0M[4].charAt(31) != 'A') {
                    A0M[2] = "XFfDcp5VJF8GQaNSTNs87nOmJmOzmbPV";
                    if (oldEndCardAdDetailsView == null) {
                        AbstractC3708Zv oldEndCard = getAdDetailsView();
                        oldEndCard.setVisibility(0);
                    } else {
                        addView(oldEndCardAdDetailsView);
                    }
                    RelativeLayout.LayoutParams screenshotParams = new RelativeLayout.LayoutParams(-1, -1);
                    screenshotParams.setMargins(0, A1O(this.A06), 0, 0);
                    if (oldEndCardAdDetailsView != null) {
                        screenshotParams.addRule(2, oldEndCardAdDetailsView.getId());
                    } else {
                        AbstractC3708Zv oldEndCard2 = getAdDetailsView();
                        screenshotParams.addRule(2, oldEndCard2.getId());
                    }
                    addView(this.A00, screenshotParams);
                    return;
                }
                throw new RuntimeException();
            case A02:
                XP.A0Z(getAdDetailsView());
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(AbstractC3301Jw.A0O, AbstractC3301Jw.A0O, AbstractC3301Jw.A0O, AbstractC3301Jw.A0O);
                addView(this.A00, layoutParams);
                return;
            default:
                return;
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3301Jw, com.facebook.ads.redexgen.core.AbstractC3751ae
    public final void A1B() throws RemoteException {
        super.A1B();
        A07();
        getAdDetailsView().A0f();
        this.A0E.removeCallbacksAndMessages(null);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3301Jw, com.facebook.ads.redexgen.core.AbstractC3751ae
    public final void A1G(C3371Mp c3371Mp, String str, double d, Bundle bundle) {
        super.A1G(c3371Mp, str, d, bundle);
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!bundle.getBoolean(A03(2, 31, 100), false)) {
            A0B();
        }
        if (bundle.getBoolean(A03(57, 18, 77), false)) {
            A0A();
        }
        if (bundle.getBoolean(A03(33, 24, 121), false)) {
            this.A0H.A07(this);
        }
        if (A03()) {
            boolean z = getAdDetailsView() instanceof KL;
            if (A0M[2].charAt(18) == 'X') {
                throw new RuntimeException();
            }
            String[] strArr = A0M;
            strArr[3] = "TYF9Gze5okVE8nAMFw0kZuTKWJAG4GPN";
            strArr[6] = "e5C8lQxoH1vEX5uTYGqpe7vBIorNDTyW";
            if (z) {
                ((KL) getAdDetailsView()).A0l();
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final void A1H(C28833d c28833d) {
        super.A1H(c28833d);
        if (A03()) {
            AbstractC3708Zv adDetailsView = getAdDetailsView();
            if (A0M[0].length() == 5) {
                throw new RuntimeException();
            }
            A0M[4] = "m5gTgOd0mlzOyrsuIVxaBMecvKjJBXrq";
            removeView(adDetailsView);
        }
        A0A();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final void A1I(DO r10) {
        super.A1I(r10);
        if (this.A07 != null && this.A07.getVisibility() == 0) {
            return;
        }
        if (A03()) {
            this.A03.A0F().AJw(AbstractC3611Wa.A00((float) this.A0I.A05().A0h()), getResources().getConfiguration().orientation, true, false, MH.A0C(this.A0I.A04()));
        }
        A1Z(getResources().getConfiguration().orientation);
        if (getAdDataBundle().A1W()) {
            this.A0J.setOnClickListener(getCtaButton());
        }
        if (A03()) {
            getAdDetailsView().setVisibility(0);
            if (getAdDetailsView() instanceof KL) {
                ((KL) getAdDetailsView()).A0q(getResources().getConfiguration().orientation);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final void A1J(C3Q c3q, int i) {
        super.A1J(c3q, i);
        int videoLengthMs = c3q.A00();
        int remainingVideoTimeInMillis = this.A0J.getDuration();
        int videoLengthMs2 = remainingVideoTimeInMillis - videoLengthMs;
        if (getAnimationPlugin() != null && videoLengthMs2 < 3000 && getAnimationPlugin().A0M()) {
            getAnimationPlugin().A0I();
        }
        if ((getAdDetailsView() instanceof KL) && !this.A0I.A05().A1i()) {
            int currentPosMs = c3q.A00();
            ((KL) getAdDetailsView()).A0o(((remainingVideoTimeInMillis * i) + currentPosMs) / 1000);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final boolean A1K() {
        return getAdInfo().A0V();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final boolean A1M() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final boolean A1N(boolean z) {
        if (z && !this.A0C && !super.A0A.get()) {
            this.A0H.A07(this);
            return true;
        }
        if (!getAdInfo().A0V()) {
            return false;
        }
        boolean z2 = super.A0A.get();
        if (A0M[4].charAt(31) == 'A') {
            throw new RuntimeException();
        }
        String[] strArr = A0M;
        strArr[3] = "EPxoCM5ZHywZjaL2iUUSFMk3WFd5m6XL";
        strArr[6] = "lTBjgNJWw5Z4CB7iubQhWZLtOmC1X7yD";
        if (!z2) {
            this.A0J.A0g(EnumC3925dT.A08);
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3301Jw
    public final AbstractC3708Zv A1P(C3755ai c3755ai, C3371Mp c3371Mp, String str) {
        double dA0h = c3755ai.A05().A0h();
        if (A03()) {
            if (E1.A0T((float) dA0h)) {
                return new C29485q(c3755ai.A06(), getCtaButton(), AbstractC3301Jw.A0I, false, getColors(), str, c3755ai.A07(), c3755ai.A0D(), c3755ai.A0G(), c3755ai.A0A(), c3755ai.A05(), c3755ai.A0F(), c3755ai.A08(), false);
            }
            if (E1.A0V((float) dA0h)) {
                return new C29475p(c3755ai.A06(), getCtaButton(), AbstractC3301Jw.A0I, false, getColors(), str, c3755ai.A07(), c3755ai.A0D(), c3755ai.A0G(), c3755ai.A0A(), c3755ai.A05(), c3755ai.A0F(), c3755ai.A08(), false);
            }
            return new C29495r(c3755ai.A06(), getCtaButton(), AbstractC3301Jw.A0I, false, getColors(), str, c3755ai.A07(), c3755ai.A0D(), c3755ai.A0G(), c3755ai.A0A(), c3755ai.A05(), c3755ai.A0F(), c3755ai.A08(), false);
        }
        return new C3303Jy(c3755ai.A06(), getCtaButton(), AbstractC3301Jw.A0J, c3371Mp.A0I().A00() == EnumC3376Mu.A05, getColors(), c3371Mp.A0J().A06(), str, c3755ai.A07(), c3755ai.A0D(), c3755ai.A0G(), c3755ai.A0A(), c3755ai.A05());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3301Jw
    public final C3303Jy A1Q(C3755ai c3755ai, C3371Mp c3371Mp, String str) {
        return new C3303Jy(c3755ai.A06(), getCtaButton(), AbstractC3301Jw.A0J, c3371Mp.A0I().A00() == EnumC3376Mu.A05, getColors(), c3371Mp.A0J().A06(), str, c3755ai.A07(), c3755ai.A0D(), c3755ai.A0G(), c3755ai.A0A(), c3755ai.A05());
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3301Jw
    public final void A1R() {
        super.A1R();
        if (getAnimationPlugin() != null) {
            getAnimationPlugin().AAm(this.A0J);
        }
    }

    public final void A1W() {
        getCtaButton().A0E(A03(75, 9, 37));
    }

    public final void A1X() {
        if (getAdDetailsView() instanceof KL) {
            ((KL) getAdDetailsView()).setPlaceHolderTextForRewardsConversion(getAdDataBundle().A14());
        }
    }

    public final void A1Y() {
        new C3560Ua(this.A0I.A05().A25(), getAdEventManager()).A04(UZ.A0h, null);
        if (this.A0I.A0C() != null) {
            AbstractC3647Xm abstractC3647XmA0C = this.A0I.A0C();
            if (A0M[4].charAt(31) == 'A') {
                throw new RuntimeException();
            }
            A0M[2] = "qVUXWES3bTCAG5k5pbCpCu4g17099rEp";
            abstractC3647XmA0C.setVisibility(8);
            removeView(this.A0I.A0C());
        }
        removeView(this.A07);
        removeView(this.A0J);
        A07();
        removeView(getAdDetailsView());
        removeView(this.A0K);
        removeView(this.A00);
        if (this.A09 != null) {
            removeView(this.A09.A0U());
        }
        if (this.A0I.A05().A1i()) {
            A1T();
        } else {
            A1S();
        }
    }

    public final void A1Z(int i) {
        if (!A03()) {
            return;
        }
        this.A03.A0F().AJy(i);
        this.A0J.A0c(i);
        A1U(i, this.A0J, (RelativeLayout) this.A0J.getVideoView());
    }

    public final void A1a(C28883i c28883i) {
        if (this.A07 != null) {
            if (this.A07 instanceof JR) {
                ((JR) this.A07).A1O(c28883i);
            }
            if (this.A07 instanceof JS) {
                ((JS) this.A07).A1O(c28883i);
            }
            this.A07.A1B();
            AbstractC3751ae abstractC3751ae = this.A07;
            String[] strArr = A0M;
            if (strArr[3].charAt(21) == strArr[6].charAt(21)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0M;
            strArr2[3] = "wl3lZ2t8QgZzPvgxh0a22wDB24cvqHL6";
            strArr2[6] = "goKzKnMqtJl7yehw7GAGrdNRW8UKCTH6";
            removeView(abstractC3751ae);
            this.A07 = null;
        }
        getAdDetailsView().setVisibility(0);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public int getCloseButtonStyle() {
        if (this.A0B) {
            if (getAdDataBundle().A2G()) {
                return 8;
            }
            return 2;
        }
        if (A1K() && !super.A0A.get()) {
            return 1;
        }
        return super.getCloseButtonStyle();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3301Jw, com.facebook.ads.redexgen.core.AbstractC3751ae, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.A07 != null) {
            AbstractC3751ae abstractC3751ae = this.A07;
            if (A0M[0].length() == 5) {
                throw new RuntimeException();
            }
            A0M[4] = "EpyE2nRNkziEqwhglEeRfTluajKoT9IB";
            if (abstractC3751ae.getVisibility() == 0) {
                getAdDetailsView().setVisibility(8);
                return;
            }
        }
        if (getAdDataBundle().A20().A0K().A03() && this.A09 != null && super.A0A.get()) {
            this.A09.A0W(configuration.orientation);
        }
        if (this.A09 != null || super.A0A.get()) {
            AbstractC3708Zv oldEndCardAdDetailsView = getOldEndCardAdDetailsView();
            if (oldEndCardAdDetailsView != null) {
                oldEndCardAdDetailsView.A0h(configuration.orientation);
                return;
            }
            return;
        }
        A1Z(configuration.orientation);
    }

    public void setVideoAdViewListener(InterfaceC3875ce interfaceC3875ce) {
        if (this.A07 instanceof JR) {
            ((JR) this.A07).setVideoAdViewListener(interfaceC3875ce);
        }
        if (this.A07 instanceof JS) {
            ((JS) this.A07).setVideoAdViewListener(interfaceC3875ce);
        }
    }
}
