package com.facebook.ads.redexgen.core;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.camera.video.AudioStats;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Jp, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C3294Jp extends AbstractC3751ae implements Wf {
    public static byte[] A05;
    public static final int A06;
    public final AbstractC4192hy A00;
    public final C3616Wh A01;
    public final InterfaceC3648Xn A02;
    public final C3783bA A03;
    public final C3883cm A04;

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 86);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{38, 42, 30, 36, 34};
    }

    static {
        A01();
        A06 = Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    public C3294Jp(C3755ai c3755ai, boolean z) {
        int id;
        int iA01;
        super(c3755ai, z);
        this.A02 = c3755ai.A0D();
        this.A00 = c3755ai.A05();
        this.A03 = new C3783bA(c3755ai.A06(), c3755ai.A02());
        this.A03.A01(getTitleDescContainer(), z);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        layoutParams.setMargins(AbstractC3751ae.A07, AbstractC3751ae.A07, AbstractC3751ae.A07, AbstractC3751ae.A07);
        getCtaButton().setLayoutParams(layoutParams);
        if (c3755ai.A0I()) {
            this.A04 = new C3883cm(c3755ai.A06());
            this.A04.setPageDetails(c3755ai.A05().A23());
            XP.A0E(1007, this.A04);
            RelativeLayout.LayoutParams pageDetailsParams = new RelativeLayout.LayoutParams(-2, -2);
            pageDetailsParams.addRule(2, getCtaButton().getId());
            pageDetailsParams.setMargins(AbstractC3751ae.A07, AbstractC3751ae.A07 - (AbstractC3751ae.A07 / 2), AbstractC3751ae.A07, 0);
            this.A04.setLayoutParams(pageDetailsParams);
            id = this.A04.getId();
            iA01 = c3755ai.A01() - (AbstractC3751ae.A07 / 2);
        } else {
            id = getCtaButton().getId();
            iA01 = c3755ai.A01();
            this.A04 = null;
        }
        FrameLayout insideContainerLayout = new FrameLayout(c3755ai.A06());
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(10);
        layoutParams2.addRule(2, id);
        layoutParams2.setMargins(0, iA01, 0, 0);
        insideContainerLayout.setLayoutParams(layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.gravity = 17;
        layoutParams3.setMargins(AbstractC3751ae.A07, 0, AbstractC3751ae.A07, 0);
        insideContainerLayout.addView(this.A03, layoutParams3);
        addView(insideContainerLayout);
        if (this.A04 != null) {
            addView(this.A04);
        }
        addView(getCtaButton());
        getCtaButton().A0F(c3755ai.A05(), c3755ai.A0C());
        View viewA02 = c3755ai.A02();
        this.A01 = C3616Wh.A00(c3755ai.A06(), this.A00, this);
        C3615Wg c3615WgA02 = this.A01.A02(this.A00);
        c3755ai.A06().A0H().A00(c3615WgA02.A01);
        getCtaButton().setCreativeAsCtaLoggingHelper(this.A01);
        if (viewA02 != null && c3615WgA02.A00) {
            viewA02.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.redexgen.X.ao
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.A00.A1O(view);
                }
            });
        } else if (viewA02 != null && U7.A1I(getAdContextWrapper())) {
            AbstractC3705Zs.A00(viewA02, U7.A1J(getAdContextWrapper()), new ViewOnClickListenerC3762ap(this));
        }
        if (U7.A17(c3755ai.A06())) {
            getTitleDescContainer().setCTAClickListener(getCtaButton());
            if (c3755ai.A0C() != null) {
                c3755ai.A0C().setCTAClickListener(getCtaButton());
            }
        }
        if (this.A04 != null && U7.A18(c3755ai.A06())) {
            this.A04.setOnClickListener(getCtaButton());
        }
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
    public final void A1B() {
        super.A1B();
        this.A01.A03();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final void A1G(C3371Mp c3371Mp, String str, double d, Bundle bundle) {
        super.A1G(c3371Mp, str, d, bundle);
        if (d > AudioStats.AUDIO_AMPLITUDE_NONE) {
            int mediaHeight = (int) ((A06 - (AbstractC3751ae.A07 * 2)) / d);
            this.A03.A00(mediaHeight);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3751ae
    public final boolean A1M() {
        return false;
    }

    public final /* synthetic */ void A1O(View view) {
        getCtaButton().A0E(A00(0, 5, 103));
    }
}
