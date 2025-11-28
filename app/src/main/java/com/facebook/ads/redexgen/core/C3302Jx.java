package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.facebook.ads.redexgen.X.Jx */
/* loaded from: assets/audience_network.dex */
public final class C3302Jx extends AbstractC3751ae implements Wf {
    public static String[] A0E = {"CRyUSCOowkTfoe8xXMA5e17hdMg", "WkFBEVgF0nyPchlhdBM9PAwmOGJ", "zSHiyACtWS1MQDlmmeiywmMfEBCYqg8r", "a6voQfhnzW62WB0803n3akdQXSWLA", "ESev22IS7ntvGAjOW6Y11JRWDyKuDF5b", "qYjSUGFL2zXSYltHWao95ysggj7pRI", "zEaDWfefMQybHYLhUDvoHIQpUffGUNEN", "lLaoJShXnQXOT6Cok4oNwdKWfBYo0"};
    public static final int A0F = (int) (AbstractC3620Wl.A02 * 80.0f);
    public float A00;
    public C3907dA A01;
    public boolean A02;
    public boolean A03;
    public final Handler A04;
    public final View A05;
    public final RelativeLayout A06;
    public final RelativeLayout A07;
    public final AbstractC4192hy A08;
    public final AbstractC3647Xm A09;
    public final InterfaceC3648Xn A0A;
    public final KL A0B;
    public final AtomicBoolean A0C;
    public final C3616Wh A0D;

    public C3302Jx(C3755ai c3755ai) {
        super(c3755ai, true);
        this.A04 = new Handler(Looper.getMainLooper());
        this.A03 = false;
        this.A0C = new AtomicBoolean(false);
        this.A02 = true;
        this.A0A = c3755ai.A0D();
        this.A09 = c3755ai.A0C();
        this.A08 = c3755ai.A05();
        this.A0D = C3616Wh.A00(c3755ai.A06(), this.A08, this);
        this.A07 = new RelativeLayout(c3755ai.A06());
        this.A0B = A00(c3755ai, this.A08.A20(), this.A08.A0r());
        this.A06 = new RelativeLayout(c3755ai.A06());
        XP.A0I(this.A06);
        XP.A0I(this.A07);
        this.A05 = c3755ai.A02();
        A04();
        this.A07.addView(this.A06, new RelativeLayout.LayoutParams(-2, -2));
        addView(this.A07, new RelativeLayout.LayoutParams(-1, -1));
        AbstractC3738aR.A00(c3755ai.A06(), this.A07, this.A08.A20().A0H().A08());
        this.A0B.setInfo(this.A08.A20().A0I(), this.A08.A20().A0J(), this.A08.A25(), this.A08.A23().A01(), null, null);
        A03();
        super.A06.A06().A0F().AJw(AbstractC3611Wa.A00(this.A00), getResources().getConfiguration().orientation, false, true, MH.A0C(super.A06.A04()));
    }

    private KL A00(C3755ai c3755ai, C3371Mp c3371Mp, String str) {
        KL adDetailsView;
        this.A00 = new SF(c3755ai.A06()).A0M(c3371Mp.A0H().A08());
        if (A08(this.A00)) {
            adDetailsView = new C29485q(c3755ai.A06(), getCtaButton(), A0F, false, getColors(), str, c3755ai.A07(), c3755ai.A0D(), c3755ai.A0G(), c3755ai.A0A(), c3755ai.A05(), c3755ai.A0F(), c3755ai.A08(), false);
        } else if (A09(this.A00)) {
            adDetailsView = new C29475p(c3755ai.A06(), getCtaButton(), A0F, false, getColors(), str, c3755ai.A07(), c3755ai.A0D(), c3755ai.A0G(), c3755ai.A0A(), c3755ai.A05(), c3755ai.A0F(), c3755ai.A08(), false);
        } else {
            adDetailsView = new C29495r(c3755ai.A06(), getCtaButton(), A0F, false, getColors(), str, c3755ai.A07(), c3755ai.A0D(), c3755ai.A0G(), c3755ai.A0A(), c3755ai.A05(), c3755ai.A0F(), c3755ai.A08(), false);
        }
        if (c3755ai.A0H() != null) {
            adDetailsView.setChainedAdInfo(c3755ai.A0H());
        }
        return adDetailsView;
    }

    private void A01() {
        C3767au c3767au = new C3767au(super.A06.A06(), this.A08, super.A06.A08(), this.A04, super.A06.A0D());
        c3767au.A0D(false);
        addView(c3767au.A09(getCtaButton()));
    }

    private void A02() {
        XP.A0Z(this.A0B);
        if (!this.A08.A20().A0K().A02().isEmpty()) {
            this.A01 = new C3907dA(super.A06.A06(), this.A08, this.A0A, getCtaButton(), this.A04, super.A06.A08());
            this.A01.A0a(false);
            addView(this.A01.A0T(), new RelativeLayout.LayoutParams(-1, -1));
            return;
        }
        A01();
    }

    private void A03() {
        XP.A0H(this.A0B);
        addView(this.A0B, new RelativeLayout.LayoutParams(-1, -1));
        this.A0B.setVisibility(0);
        A05(getResources().getConfiguration().orientation);
        this.A0B.A0q(getResources().getConfiguration().orientation);
        this.A0B.bringToFront();
    }

    private void A04() {
        if (this.A05 == null) {
            return;
        }
        this.A06.addView(this.A05, new RelativeLayout.LayoutParams(-2, -2));
        XP.A0I(this.A05);
        C3615Wg c3615WgA02 = this.A0D.A02(this.A08);
        super.A06.A06().A0H().A00(c3615WgA02.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(this.A0D);
        if (c3615WgA02.A00) {
            this.A05.setOnClickListener(new ViewOnClickListenerC3743aW(this));
        } else {
            if (!U7.A1I(getAdContextWrapper())) {
                return;
            }
            AbstractC3705Zs.A00(this.A05, U7.A1J(getAdContextWrapper()), new ViewOnClickListenerC3744aX(this));
        }
    }

    private void A05(int i) {
        A06(i);
        A07(i, this.A07, this.A06);
    }

    private void A06(int i) {
        if (this.A05 == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.A05.getLayoutParams();
        layoutParams.removeRule(13);
        layoutParams.removeRule(10);
        layoutParams.removeRule(9);
        if (i == 1) {
            layoutParams.width = -1;
            layoutParams.height = -2;
            layoutParams.addRule(10);
        } else {
            layoutParams.width = -2;
            layoutParams.height = -1;
            if (A09(this.A00)) {
                layoutParams.addRule(13);
            } else {
                layoutParams.addRule(9);
            }
        }
        this.A05.setLayoutParams(layoutParams);
    }

    private final void A07(int i, ViewGroup viewGroup, RelativeLayout relativeLayout) {
        if ((this.A0B instanceof C29495r) || (this.A0B instanceof C29485q)) {
            XP.A0H(this.A0B);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            if (getResources().getConfiguration().orientation == 2) {
                layoutParams.addRule(1, relativeLayout.getId());
                this.A0B.setLayoutParams(layoutParams);
                String[] strArr = A0E;
                if (strArr[0].length() != strArr[1].length()) {
                    throw new RuntimeException();
                }
                A0E[6] = "EmhBF28Af3az5oL74X7a9tytdWpdYPgl";
                viewGroup.addView(this.A0B);
            } else {
                addView(this.A0B, layoutParams);
            }
        }
        this.A0B.A0h(i);
        this.A0B.A0s(viewGroup, relativeLayout, i);
    }

    public static boolean A08(float f) {
        return f <= 0.7f;
    }

    public static boolean A09(float f) {
        return f >= 1.2f;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final boolean A0C() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final boolean A0D() {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final ME A1A(String str) {
        return this.A0B.getCTAButton().A0E(str);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final void A1B() {
        super.A1B();
        this.A04.removeCallbacksAndMessages(null);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final void A1G(C3371Mp c3371Mp, String str, double d, Bundle bundle) {
        super.A1G(c3371Mp, str, d, bundle);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final boolean A1K() {
        return this.A08.A20().A0V();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final boolean A1M() {
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final boolean A1N(boolean z) {
        if (this.A08.A20().A0V() && !this.A0C.get()) {
            A1O();
            return true;
        }
        return false;
    }

    public final void A1O() {
        this.A0C.set(true);
        XP.A0Z(this.A06, this.A0B, this.A07);
        XP.A0J(this.A09);
        XP.A0R(this);
        A02();
        this.A02 = true;
        if (super.A06.A0E() != null) {
            super.A06.A0E().AFE(true);
            if (this.A09 != null && this.A08.A20().A0K().A00() > 0) {
                this.A02 = false;
                if (this.A08.A2G()) {
                    this.A09.setToolbarActionMode(8);
                } else {
                    this.A09.setToolbarActionMode(2);
                }
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC3745aY(this), this.A08.A20().A0K().A00());
            }
        }
    }

    public final boolean A1P() {
        return this.A0C.get();
    }

    public final boolean A1Q() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public int getCloseButtonStyle() {
        if (this.A03) {
            if (this.A08.A2G()) {
                return 8;
            }
            return 2;
        }
        if (A1K() && !this.A0C.get()) {
            return 1;
        }
        return super.getCloseButtonStyle();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.A01 != null && this.A0C.get()) {
            this.A01.A0W(configuration.orientation);
            String[] strArr = A0E;
            if (strArr[0].length() != strArr[1].length()) {
                throw new RuntimeException();
            }
            A0E[6] = "qGsvoGIijzM6smaTEa50KnvmYJop2SBn";
            return;
        }
        A05(configuration.orientation);
    }
}
