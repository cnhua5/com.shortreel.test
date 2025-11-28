package com.facebook.ads.redexgen.core;

import android.view.View;
import android.view.animation.AlphaAnimation;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;

/* renamed from: com.facebook.ads.redexgen.X.26, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class AnonymousClass26 extends AbstractC3423Or<C3990eX> implements SM {
    public C3917dL A00;
    public boolean A01;

    public AnonymousClass26(C3990eX c3990eX, C3917dL c3917dL) {
        super(c3990eX);
        this.A00 = c3917dL;
        this.A01 = false;
    }

    private void A00(int i) {
        if (!this.A01) {
            this.A00.A0F().A3n(i);
        }
        this.A01 = true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractRunnableC3604Vt
    public final void A07() {
        C3990eX c3990eXA08 = A08();
        int iIntValue = 0;
        if (c3990eXA08 == null) {
            A00(0);
            return;
        }
        View view = c3990eXA08.A0C;
        AbstractC3989eW abstractC3989eW = (AbstractC3989eW) c3990eXA08.A0E.get();
        int i = 1;
        boolean z = view == null;
        if (!z && abstractC3989eW != null) {
            C3991eY c3991eYA0E = C3990eX.A0E(view, c3990eXA08.A0A, this.A00);
            if (c3991eYA0E.A04()) {
                C3990eX.A05(c3990eXA08);
            } else {
                c3990eXA08.A00 = 0;
            }
            boolean z2 = c3990eXA08.A00 > c3990eXA08.A09;
            boolean wasViewable = c3990eXA08.A05 != null && c3990eXA08.A05.A04();
            if (z2 || !c3991eYA0E.A04()) {
                c3990eXA08.A05 = c3991eYA0E;
            }
            String strValueOf = String.valueOf(c3991eYA0E.A01());
            synchronized (c3990eXA08) {
                if (c3990eXA08.A06.containsKey(strValueOf)) {
                    iIntValue = ((Integer) c3990eXA08.A06.get(strValueOf)).intValue();
                }
                c3990eXA08.A06.put(strValueOf, Integer.valueOf(iIntValue + 1));
            }
            if (z2 && !wasViewable) {
                this.A01 = true;
                c3990eXA08.A03 = System.currentTimeMillis();
                if (c3990eXA08.A07) {
                    this.A00.A0F().A3o();
                }
                abstractC3989eW.A03();
                if (BuildConfigApi.isDebug() && AdInternalSettings.isVisibleAnimation()) {
                    AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                    alphaAnimation.setDuration(500L);
                    view.startAnimation(alphaAnimation);
                }
                if (!c3990eXA08.A0F) {
                    return;
                }
            } else if (!z2 && wasViewable) {
                this.A01 = true;
                if (c3990eXA08.A07) {
                    this.A00.A0F().A3K(c3991eYA0E.A02());
                }
                abstractC3989eW.A00();
            } else {
                abstractC3989eW.A02();
                if (!this.A01 && c3990eXA08.A07) {
                    this.A00.A0F().A3m(c3991eYA0E.A02());
                }
                this.A01 = true;
            }
            if (!c3990eXA08.A08 && c3990eXA08.A04 != null) {
                c3990eXA08.A0B.postDelayed(c3990eXA08.A04, c3990eXA08.A02);
                return;
            }
            return;
        }
        if (c3990eXA08.A07) {
            if (!z) {
                i = 2;
            }
            A00(i);
        }
    }

    @Override // com.facebook.ads.redexgen.core.SM
    public final C3917dL A6e() {
        return this.A00;
    }
}
