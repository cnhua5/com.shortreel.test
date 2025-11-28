package com.facebook.ads.redexgen.core;

import android.content.Context;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderImpl;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;

/* renamed from: com.facebook.ads.redexgen.X.Wt */
/* loaded from: assets/audience_network.dex */
public final class C3628Wt implements SS {
    public static C3628Wt A07;
    public static byte[] A08;
    public LL A00;
    public SJ A01;
    public SR A02;
    public InterfaceC3516Sh A03;
    public TP A04;
    public InterfaceC3564Ue A05;
    public InterfaceC3087Bn A06;

    static {
        A07();
    }

    public static String A06(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 118);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A08 = new byte[]{15, 13, 13, 18, 13, 17, 14, 58, 13, 31, 45, 45, 35, 41, 40, -38, 30, 27, 46, 27, -38, 35, 40, 35, 46, 35, 27, 38, 35, 52, 31, 30, 28, 15, 26, 25, 28, 30, -3, 15, 29, 29, 19, 25, 24, -18, 11, 30, 11, -13, 24, 19, 30, 19, 11, 22, 19, 36, 15, 14};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0C(C3891cu c3891cu) {
        if (this.A06 != null) {
            return;
        }
        this.A03 = A01(c3891cu);
        this.A06 = A05(c3891cu, this.A03, A03(c3891cu));
        A09(c3891cu, A00(c3891cu, this.A06));
        A0A(c3891cu, this.A06);
        A0B(c3891cu, this.A06);
        if (this.A06 != null) {
            this.A06.A6V();
        }
    }

    public static InterfaceC3493Rj A00(C3891cu c3891cu, InterfaceC3087Bn interfaceC3087Bn) {
        if (!U7.A1m(c3891cu) || interfaceC3087Bn == null) {
            return null;
        }
        return AbstractC3494Rk.A00().A00(interfaceC3087Bn);
    }

    public static InterfaceC3516Sh A01(C3891cu c3891cu) {
        return AbstractC3517Si.A00().A00(c3891cu, new YJ());
    }

    public static synchronized C3628Wt A02() {
        if (A07 == null) {
            A07 = new C3628Wt();
        }
        return A07;
    }

    public static InterfaceC3996ed A03(C3891cu c3891cu) {
        if (!U7.A1i(c3891cu)) {
            return null;
        }
        return C4014ev.A01(c3891cu);
    }

    @Override // com.facebook.ads.redexgen.core.SS
    /* renamed from: A04 */
    public final synchronized InterfaceC3087Bn A97() {
        return this.A06;
    }

    public static InterfaceC3087Bn A05(C3891cu c3891cu, InterfaceC3516Sh interfaceC3516Sh, InterfaceC3996ed interfaceC3996ed) {
        if (!U7.A2e(c3891cu) || interfaceC3996ed == null || ProcessUtils.isRemoteRenderingProcess()) {
            return null;
        }
        return AbstractC4036fI.A00().A00(c3891cu, interfaceC3516Sh, interfaceC3996ed, VZ.A04(c3891cu), new X8(new VR(c3891cu, A06(0, 0, 9), null, V6.A08, 0, new VB(), X7.A01(U7.A0N(c3891cu)), null, null, new C4149hB()), c3891cu), C4034fG.A00().A00());
    }

    public static void A08() {
        VF.A05(A06(32, 28, 52), A06(8, 24, 68), A06(0, 8, 99));
    }

    public static void A09(C3891cu c3891cu, InterfaceC3493Rj interfaceC3493Rj) {
        if (!U7.A1m(c3891cu) || interfaceC3493Rj == null) {
            return;
        }
        AbstractC3491Rh.A00().A00(interfaceC3493Rj, c3891cu);
    }

    public static void A0A(C3891cu c3891cu, InterfaceC3087Bn interfaceC3087Bn) {
        if (!U7.A0m(c3891cu) || interfaceC3087Bn == null) {
            return;
        }
        new S4(c3891cu, interfaceC3087Bn, new S5(), DynamicLoaderImpl.getBidderTokenProviderApi().A00());
    }

    public static void A0B(C3891cu c3891cu, InterfaceC3087Bn interfaceC3087Bn) {
        if (interfaceC3087Bn == null) {
            return;
        }
        UB.A00(c3891cu, interfaceC3087Bn);
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final US A6f(C3891cu c3891cu) {
        return VG.A01(c3891cu);
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized SR A6w(SQ sq) {
        if (this.A02 == null) {
            this.A02 = new XI(this);
        }
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized SJ A78() {
        if (this.A01 == null) {
            this.A01 = new C3940di();
        }
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized InterfaceC3516Sh A7d(SQ sq) {
        if (this.A03 == null) {
            this.A03 = A01(sq.A02());
        }
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized InterfaceC3529Su A7f(SQ sq) {
        return new C3690Zd(sq);
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized ST A7p(final SQ sq) {
        return new YI(sq) { // from class: com.facebook.ads.redexgen.X.6K
            @Override // com.facebook.ads.redexgen.core.ST
            public final boolean A9e() {
                return CM.A09();
            }

            @Override // com.facebook.ads.redexgen.core.ST
            public final void ABq() {
                TK.A06(RB.A09(super.A00));
            }

            @Override // com.facebook.ads.redexgen.core.ST
            public final void ACE() {
                TK.A07(RB.A09(super.A00));
            }

            @Override // com.facebook.ads.redexgen.core.ST
            public final void ACe(C3891cu c3891cu) {
                AbstractC3393Nl.A01(c3891cu);
            }
        };
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized LL A84(SQ sq) {
        if (!U7.A13(sq)) {
            return null;
        }
        if (this.A00 == null) {
            this.A00 = LM.A00().A00(new YH(sq));
        }
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized SV A8q(SQ sq) {
        return new XN(sq);
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final C3891cu A8r(Context context) {
        C3891cu sdkContext = SP.A00();
        if (sdkContext == null) {
            C3891cu sdkContext2 = new C3891cu(context, this);
            SP.A01(sdkContext2);
            return sdkContext2;
        }
        return sdkContext;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized InterfaceC3564Ue A8s(C3891cu c3891cu) {
        if (this.A05 == null) {
            this.A05 = new VO(c3891cu);
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.core.SS
    public final synchronized TP A8y() {
        if (this.A04 == null) {
            this.A04 = new TP();
            A08();
        }
        return this.A04;
    }
}
