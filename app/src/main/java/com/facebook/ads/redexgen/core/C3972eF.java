package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.view.Surface;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.eF */
/* loaded from: assets/audience_network.dex */
public final class C3972eF {
    public static byte[] A02;
    public final C9V A00;
    public final C4400lf A01 = new C4400lf();

    static {
        A02();
    }

    public static String A00(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 50);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{-64, -54, -66, -64, 1, -1, 19, 17, 3, -64, -66, -40, -66, -64, -74, -64, -76, -74, 6, -7, 2, -8, -7, 6, -7, 6, -35, 2, -8, -7, 12, -74, -76, -50, -76, -74, -54, 37, -9, -6, 9, 16, -73, 2, -6, 8, 8, -10, -4, -6, -73, -75, -49, -75, -73, -75, 92, -82, -77, -86, -97, 92, 90, 116, 90, 92};
    }

    public C3972eF(C3917dL c3917dL) {
        EA trackSelectionFactory = new C4426m5(this.A01);
        AnonymousClass92 anonymousClass92 = new AnonymousClass92(trackSelectionFactory);
        C6S loadControl = new C4513nV();
        this.A00 = AbstractC29575z.A00(new C4510nS(c3917dL), anonymousClass92, loadControl, this.A01);
    }

    public static String A01(C4580od c4580od) {
        boolean z = c4580od instanceof C9Y;
        String strA00 = A00(36, 2, 118);
        String strA002 = A00(0, 14, 108);
        if (z) {
            C9Y c9y = (C9Y) c4580od;
            return A00(55, 11, 8) + c9y.A03 + A00(14, 22, 98) + c9y.A02 + strA002 + c9y.getCause() + strA00;
        }
        return A00(41, 14, 99) + c4580od.getMessage() + strA002 + c4580od.getCause() + strA00;
    }

    public static boolean A03() {
        return true;
    }

    public final int A04() {
        return this.A00.A0I();
    }

    public final int A05() {
        return this.A00.A00();
    }

    public final long A06() {
        return this.A00.A7W();
    }

    public final long A07() {
        return this.A00.A7k();
    }

    public final C3970eD A08() {
        C4594or vf = this.A00.A0K();
        if (vf == null) {
            return null;
        }
        return new C3970eD(vf.A0L, vf.A0A);
    }

    public final void A09() {
        this.A00.A0L();
    }

    public final void A0A() {
        this.A00.A02();
    }

    public final void A0B() {
        this.A00.A01();
    }

    public final void A0C(float f) {
        this.A00.A0M(f);
    }

    public final void A0D(long j) {
        this.A00.A04(j);
    }

    public final void A0E(Surface surface) {
        this.A00.A0N(surface);
    }

    public final void A0F(C3891cu c3891cu, Uri uri) {
        if (U7.A2r(c3891cu, A03())) {
            C3976eJ cacheManager = C3976eJ.A06(c3891cu);
            InterfaceC29284w cachedDataSourceFactory = cacheManager.A0H(c3891cu);
            this.A00.A0Q(new AnonymousClass99(cachedDataSourceFactory).A04(uri));
            return;
        }
        CL mediaSource = new AnonymousClass99(new C4528nk(c3891cu, AbstractC29064a.A0j(c3891cu, A00(38, 3, 100)), this.A01)).A04(uri);
        this.A00.A0Q(mediaSource);
    }

    public final void A0G(InterfaceC3969eC interfaceC3969eC) {
        this.A00.A0O(new CR(this, interfaceC3969eC));
    }

    public final void A0H(final InterfaceC3971eE interfaceC3971eE) {
        this.A00.A0P(new InterfaceC4499nH() { // from class: com.facebook.ads.redexgen.X.27
            @Override // com.facebook.ads.redexgen.core.InterfaceC29154j
            public final void AFq(int i, int i2, int i3, float f) {
                interfaceC3971eE.AFq(i, i2, i3, f);
            }
        });
    }

    public final void A0I(boolean z) {
        this.A00.A0S(z);
    }

    public final boolean A0J() {
        return this.A00.A0T();
    }

    public final boolean A0K() {
        return this.A00.A0J() != null;
    }
}
