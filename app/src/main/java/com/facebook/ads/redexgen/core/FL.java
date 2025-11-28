package com.facebook.ads.redexgen.core;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import java.util.Arrays;
import java.util.HashMap;

/* loaded from: assets/audience_network.dex */
public final class FL extends FrameLayout implements InterfaceC3649Xo {
    public static byte[] A0B;
    public static final RelativeLayout.LayoutParams A0C;
    public R0 A00;
    public Intent A01;
    public Bundle A02;
    public InterfaceC3649Xo A03;
    public final AbstractC4192hy A04;
    public final AbstractC4192hy A05;
    public final R0 A06;
    public final C3917dL A07;
    public final US A08;
    public final XC A09;
    public final InterfaceC3648Xn A0A;

    public static String A08(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A0B = new byte[]{117, 105, 100, 102, 96, 104, 96, 107, 113};
    }

    static {
        A0A();
        A0C = new RelativeLayout.LayoutParams(-1, -1);
    }

    public FL(C3917dL c3917dL, US us, AbstractC4192hy abstractC4192hy, AbstractC4192hy abstractC4192hy2, InterfaceC3648Xn interfaceC3648Xn, R0 r0) {
        super(c3917dL);
        this.A07 = c3917dL;
        this.A08 = us;
        this.A05 = abstractC4192hy;
        this.A04 = abstractC4192hy2;
        this.A0A = interfaceC3648Xn;
        this.A06 = r0;
        this.A09 = new XC(this);
        this.A09.A05(XB.A02);
    }

    public C3333Lc A05(C3896cz c3896cz, YY yy) {
        return new C3333Lc(this.A07, this.A08, this.A0A, this.A04, this.A04.A1A(), yy, true, c3896cz);
    }

    private C28973r A06() {
        if (this.A04.A20().A0H().A07() != null) {
            this.A05.A1M(this.A04.A20().A0H().A07().A0N());
            this.A05.A1N(this.A04.A20().A0H().A07().A0P());
        }
        LX lx = new LX();
        C3896cz c3896czA07 = A07(lx, this.A04);
        C28973r c28973r = new C28973r(this.A07, lx, this.A08, this.A05, new SF(this.A07), this.A0A);
        c28973r.setVideoLeadingPlayableAdListener(new FM(this, c3896czA07, lx));
        return c28973r;
    }

    private C3896cz A07(YY yy, AbstractC4192hy abstractC4192hy) {
        NB nbA07 = abstractC4192hy.A20().A0H().A07();
        if (nbA07 == null || !nbA07.A0M()) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(A08(0, 9, 37), yy.A8d());
        return new C3896cz(this.A07, abstractC4192hy, nbA07, this.A08, null, map);
    }

    public void A09() {
        if (this.A03 != null) {
            this.A03.onDestroy();
            if (this.A03 instanceof View) {
                ((View) this.A03).setVisibility(8);
                removeView((View) this.A03);
            }
        }
    }

    private final void A0B(Intent intent, Bundle bundle, R0 r0) {
        this.A03 = A06();
        this.A03.AAl(intent, bundle, r0);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3649Xo
    public final void AAl(Intent intent, Bundle bundle, R0 r0) {
        this.A01 = intent;
        this.A02 = bundle;
        this.A00 = r0;
        this.A0A.A3x(this, A0C);
        A0B(intent, bundle, r0);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3649Xo
    public final void AEV(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3649Xo
    public final void AF0(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3649Xo
    public final void AIB(Bundle bundle) {
    }

    public InterfaceC3649Xo getContentView() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3649Xo
    public String getCurrentClientToken() {
        return this.A05.A25();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3649Xo
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3649Xo
    public final void onDestroy() {
    }

    public void setListener(InterfaceC3648Xn interfaceC3648Xn) {
    }
}
