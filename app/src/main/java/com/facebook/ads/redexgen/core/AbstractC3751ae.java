package com.facebook.ads.redexgen.core;

import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.camera.video.AudioStats;
import java.util.HashMap;

/* renamed from: com.facebook.ads.redexgen.X.ae */
/* loaded from: assets/audience_network.dex */
public abstract class AbstractC3751ae extends RelativeLayout {
    public C3380My A00;
    public boolean A01;
    public final C3917dL A02;
    public final US A03;
    public final KE A04;
    public final C3737aQ A05;
    public final C3755ai A06;
    public static final int A07 = (int) (AbstractC3620Wl.A02 * 16.0f);
    public static final int A08 = (int) (AbstractC3620Wl.A02 * 28.0f);
    public static final int A0B = (int) (AbstractC3620Wl.A02 * 2.0f);
    public static final int A0E = (int) (AbstractC3620Wl.A02 * 4.0f);
    public static final int A0I = (int) (AbstractC3620Wl.A02 * 8.0f);
    public static final int A09 = (int) (AbstractC3620Wl.A02 * 12.0f);
    public static final int A0A = (int) (AbstractC3620Wl.A02 * 16.0f);
    public static final int A0C = (int) (AbstractC3620Wl.A02 * 20.0f);
    public static final int A0D = (int) (AbstractC3620Wl.A02 * 24.0f);
    public static final int A0F = (int) (AbstractC3620Wl.A02 * 44.0f);
    public static final int A0G = (int) (AbstractC3620Wl.A02 * 48.0f);
    public static final int A0H = (int) (AbstractC3620Wl.A02 * 64.0f);
    public static final int A0J = (int) (AbstractC3620Wl.A02 * 32.0f);

    public abstract boolean A1M();

    public AbstractC3751ae(C3755ai c3755ai, boolean z) {
        C3380My c3380MyA00;
        super(c3755ai.A06());
        this.A06 = c3755ai;
        this.A02 = c3755ai.A06();
        this.A03 = c3755ai.A07();
        if (c3755ai.A00() == 1) {
            c3380MyA00 = c3755ai.A05().A1z().A01();
        } else {
            c3380MyA00 = c3755ai.A05().A1z().A00();
        }
        this.A00 = c3380MyA00;
        this.A01 = z;
        this.A04 = new KE(c3755ai.A06(), c3755ai.A05(), this.A00, c3755ai.A07(), c3755ai.A0D(), c3755ai.A0G(), c3755ai.A0A(), c3755ai.A09());
        this.A04.setRoundedCornersEnabled(A01());
        this.A04.setViewShowsOverMedia(A0C());
        XP.A0E(1001, this.A04);
        this.A05 = new C3737aQ(this.A02, this.A00, this.A01, A02(), A0D());
        XP.A0I(this.A05);
    }

    public final ImageView A00(C3917dL c3917dL, AbstractC4192hy abstractC4192hy, C3560Ua c3560Ua, Z5 z5, InterfaceC3648Xn interfaceC3648Xn, Handler handler) {
        ImageView imageViewA01 = Z9.A01(c3917dL, c3560Ua, abstractC4192hy, z5, interfaceC3648Xn, handler);
        XP.A0I(imageViewA01);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(A0A, 0, 0, A0A);
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        imageViewA01.setLayoutParams(layoutParams);
        return imageViewA01;
    }

    public boolean A01() {
        return true;
    }

    public boolean A02() {
        return true;
    }

    public final boolean A03() {
        return this.A06.A05().A1m() || this.A06.A05().A1o();
    }

    public boolean A0C() {
        return true;
    }

    public boolean A0D() {
        return true;
    }

    public ME A1A(String str) {
        return getCtaButton().A0E(str);
    }

    public void A1B() {
    }

    public void A1C() {
    }

    public void A1D() {
    }

    public void A1E() {
    }

    public void A1F() {
    }

    public void A1G(C3371Mp c3371Mp, String str, double d, Bundle bundle) {
        this.A05.A04(c3371Mp.A0I().A0E(), c3371Mp.A0I().A04(), null, false, !A1M() && d > AudioStats.AUDIO_AMPLITUDE_NONE && d < 1.0d);
        this.A04.setCta(c3371Mp.A0J(), str, new HashMap());
    }

    public void A1H(C28833d c28833d) {
    }

    public void A1I(DO r1) {
    }

    public void A1J(C3Q c3q, int i) {
    }

    public boolean A1K() {
        return false;
    }

    public boolean A1L() {
        return true;
    }

    public boolean A1N(boolean z) {
        return false;
    }

    public C3917dL getAdContextWrapper() {
        return this.A02;
    }

    public US getAdEventManager() {
        return this.A03;
    }

    public int getCloseButtonStyle() {
        return 0;
    }

    public C3380My getColors() {
        return this.A00;
    }

    public KE getCtaButton() {
        return this.A04;
    }

    public C3737aQ getTitleDescContainer() {
        return this.A05;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C3380My c3380MyA00;
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 1) {
            c3380MyA00 = this.A06.A05().A1z().A01();
        } else {
            c3380MyA00 = this.A06.A05().A1z().A00();
        }
        this.A00 = c3380MyA00;
        this.A04.setViewShowsOverMedia(A0C());
        this.A04.setUpButtonColors(this.A00);
        this.A05.A03(this.A00, this.A01);
    }

    public void setAccidentalClickCappingListener(MF mf) {
        getCtaButton().getCtaActionHelper().A07(mf);
    }

    public void setChainedWatchAndBrowseSkippableStatus(boolean z) {
    }
}
