package com.facebook.ads.redexgen.core;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Map;

/* renamed from: com.facebook.ads.redexgen.X.cp */
/* loaded from: assets/audience_network.dex */
public final class C3886cp extends FrameLayout {
    public static final int A08 = (int) (AbstractC3620Wl.A02 * 16.0f);
    public C29565y A00;
    public EG A01;
    public C28883i A02;
    public D1 A03;
    public C28692p A04;
    public C2R A05;
    public final C3917dL A06;
    public final C3560Ua A07;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A04(US us, String str, Map<String, String> map) {
        A02();
        this.A02 = new C28883i(this.A06, us, this.A00, str, null, map);
        if (U7.A1v(this.A06)) {
            this.A01 = new EG(this.A06, us, this.A00, str, false, this.A02, map);
        } else {
            this.A01 = null;
        }
    }

    public C3886cp(C3917dL c3917dL, C3560Ua c3560Ua) {
        super(c3917dL);
        this.A07 = c3560Ua;
        this.A06 = c3917dL;
        setUpView(c3917dL);
    }

    public final void A01() {
        A0l(true, 10);
    }

    public final void A02() {
        if (this.A01 != null) {
            this.A01.A07();
            this.A01 = null;
        }
        if (this.A02 != null) {
            this.A02.A0p();
            this.A02 = null;
        }
    }

    public final void A03(AbstractC3540Tf abstractC3540Tf) {
        getEventBus().A05(abstractC3540Tf);
    }

    public final void A05(EnumC3933db enumC3933db) {
        A0h(enumC3933db, 13);
    }

    public final boolean A06() {
        return A0s();
    }

    public E1 getSimpleVideoView() {
        return this.A00;
    }

    public float getVolume() {
        return getVolume();
    }

    public void setPlaceholderUrl(String str) {
        this.A04.setImage(str);
    }

    private void setUpPlugins(C3917dL c3917dL) {
        A0b();
        this.A04 = new C28692p(c3917dL);
        A0i(this.A04);
        this.A03 = new D1(c3917dL, this.A07);
        A0i(new C3D(c3917dL));
        A0i(this.A03);
        this.A05 = new C2R(c3917dL, true, this.A07);
        A0i(this.A05);
        A0i(new D4(this.A05, EnumC3948dr.A02, true, true));
        if (!A0n()) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        layoutParams.setMargins(A08, A08, A08, A08);
        this.A03.setLayoutParams(layoutParams);
        addView(this.A03);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.5y] */
    private void setUpVideo(final C3917dL c3917dL) {
        this.A00 = new E1(c3917dL) { // from class: com.facebook.ads.redexgen.X.5y
            @Override // android.widget.RelativeLayout, android.view.View
            public final void onMeasure(int i, int i2) {
                int newWidthSpec = View.MeasureSpec.getMode(i);
                if (newWidthSpec == 1073741824) {
                    i2 = i;
                } else {
                    int newWidthSpec2 = View.MeasureSpec.getMode(i2);
                    if (newWidthSpec2 == 1073741824) {
                        i = i2;
                    }
                }
                super.onMeasure(i, i2);
            }
        };
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        XP.A0I(this.A00);
        addView(this.A00);
        setOnClickListener(new ViewOnClickListenerC3885co(this));
    }

    private void setUpView(C3917dL c3917dL) {
        setUpVideo(c3917dL);
        setUpPlugins(c3917dL);
    }

    public void setVideoURI(String str) {
        setVideoURI(str);
    }

    public void setVolume(float f) {
        setVolume(f);
        this.A03.A09();
    }
}
