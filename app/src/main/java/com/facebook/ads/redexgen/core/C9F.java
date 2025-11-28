package com.facebook.ads.redexgen.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* renamed from: com.facebook.ads.redexgen.X.9F */
/* loaded from: assets/audience_network.dex */
public final class C9F implements InterfaceC4442mM, InterfaceC4443mN {
    public static String[] A06 = {"JXRw8dEnvO1Lr4g7cFUS0dvQrSj2gCrD", "hvHNuBxl", "xmWilmV3z2eIIj1", "UUtHfwhImwRJiupXWlBcpFq10hKf2hZ3", "Gjwbiw3zcCnfnivX0C6Z4KLegMayRhyW", "PFLAFIzQgEofbdrT2htWxpP7W2gVOOgi", "405rypbMY6P", "HWuA8Rz9jBHRgd5bymvhijPSyV36G6mN"};
    public long A00;
    public long A01;
    public long A02;
    public InterfaceC4443mN A03;
    public C4446mQ[] A04 = new C4446mQ[0];
    public final InterfaceC4442mM A05;

    public C9F(InterfaceC4442mM interfaceC4442mM, boolean z, long j, long j2) {
        this.A05 = interfaceC4442mM;
        this.A02 = z ? j : -9223372036854775807L;
        this.A01 = j;
        this.A00 = j2;
    }

    private C7I A00(long j, C7I c7i) {
        long toleranceBeforeUs = AbstractC29064a.A0T(c7i.A01, 0L, j - this.A01);
        long jA0T = AbstractC29064a.A0T(c7i.A00, 0L, this.A00 == Long.MIN_VALUE ? Long.MAX_VALUE : this.A00 - j);
        if (toleranceBeforeUs == c7i.A01) {
            long j2 = c7i.A00;
            if (A06[6].length() != 11) {
                throw new RuntimeException();
            }
            A06[0] = "SySHx2FlEzism2SEaRZKk1Ki9OIwKCgL";
            if (jA0T == j2) {
                return c7i;
            }
        }
        return new C7I(toleranceBeforeUs, jA0T);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3118Cu
    /* renamed from: A01 */
    public final void ACs(InterfaceC4442mM interfaceC4442mM) {
        ((InterfaceC4443mN) C3M.A01(this.A03)).ACs(this);
    }

    public static boolean A02(long j, InterfaceC4404lj[] interfaceC4404ljArr) {
        if (j != 0) {
            for (InterfaceC4404lj interfaceC4404lj : interfaceC4404ljArr) {
                if (interfaceC4404lj != null) {
                    C4594or c4594orA8u = interfaceC4404lj.A8u();
                    if (!AbstractC28612h.A0G(c4594orA8u.A0W, c4594orA8u.A0R)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean A03() {
        return this.A02 != -9223372036854775807L;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3119Cv
    @MetaExoPlayerCustomization("Added in D19760981 for cancel request")
    public final void A4k(long j) {
        this.A05.A4k(j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final boolean A54(long j) {
        return this.A05.A54(j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final void A5s(long j, boolean z) {
        this.A05.A5s(j, z);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final long A6j(long j, C7I c7i) {
        if (j == this.A01) {
            return this.A01;
        }
        return this.A05.A6j(j, A00(j, c7i));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3119Cv
    @MetaExoPlayerCustomization("Added in D9949576 for unstall buffer")
    public final long A6y(long j) {
        return this.A05.A6y(j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final long A70() {
        long jA70 = this.A05.A70();
        if (jA70 == Long.MIN_VALUE || (this.A00 != Long.MIN_VALUE && jA70 >= this.A00)) {
            return Long.MIN_VALUE;
        }
        return jA70;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final long A8T() {
        long jA8T = this.A05.A8T();
        if (jA8T != Long.MIN_VALUE) {
            long nextLoadPositionUs = this.A00;
            if (A06[0].charAt(29) != 'C') {
                throw new RuntimeException();
            }
            A06[0] = "QBPPyRyowan8CCGBQiXIHMf03VOUOCSC";
            if (nextLoadPositionUs == Long.MIN_VALUE || jA8T < this.A00) {
                return jA8T;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final C4431mA A9E() {
        return this.A05.A9E();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final void ABt() throws IOException {
        if (0 == 0) {
            this.A05.ABt();
            return;
        }
        throw null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4443mN
    public final void AEk(InterfaceC4442mM interfaceC4442mM) {
        if (0 != 0) {
            return;
        }
        ((InterfaceC4443mN) C3M.A01(this.A03)).AEk(this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final void AGL(InterfaceC4443mN interfaceC4443mN, long j) {
        this.A03 = interfaceC4443mN;
        this.A05.AGL(this, j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final long AGg() {
        if (A03()) {
            long childDiscontinuityUs = this.A02;
            this.A02 = -9223372036854775807L;
            long jAGg = AGg();
            return jAGg != -9223372036854775807L ? jAGg : childDiscontinuityUs;
        }
        InterfaceC4442mM interfaceC4442mM = this.A05;
        if (A06[2].length() == 0) {
            throw new RuntimeException();
        }
        A06[6] = "ABWUoGiNBoa";
        long jAGg2 = interfaceC4442mM.AGg();
        if (jAGg2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long discontinuityUs = this.A01;
        boolean z = true;
        C3M.A08(jAGg2 >= discontinuityUs);
        if (this.A00 != Long.MIN_VALUE) {
            long discontinuityUs2 = this.A00;
            if (jAGg2 > discontinuityUs2) {
                z = false;
            }
        }
        C3M.A08(z);
        return jAGg2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final void AGm(long j) {
        this.A05.AGm(j);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final long AIO(@MetaExoPlayerCustomization long j, boolean z) {
        this.A02 = -9223372036854775807L;
        boolean z2 = false;
        for (C4446mQ c4446mQ : this.A04) {
            if (c4446mQ != null) {
                c4446mQ.A00();
            }
        }
        long jAIO = this.A05.AIO(j, z);
        if (jAIO == j || (jAIO >= this.A01 && (this.A00 == Long.MIN_VALUE || jAIO <= this.A00))) {
            z2 = true;
        }
        C3M.A08(z2);
        return jAIO;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00a5  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long AIP(com.facebook.ads.redexgen.core.InterfaceC4404lj[] r18, boolean[] r19, com.facebook.ads.redexgen.core.InterfaceC3115Cr[] r20, boolean[] r21, long r22) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.core.C9F.AIP(com.facebook.ads.redexgen.X.lj[], boolean[], com.facebook.ads.redexgen.X.Cr[], boolean[], long):long");
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3119Cv
    @MetaExoPlayerCustomization("Added in D19875605 for error load during pause")
    public final void AIs(boolean z) {
        this.A05.AIs(z);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3119Cv
    @MetaExoPlayerCustomization("Added in D13267633 for lower priority during pause")
    public final void AJq(byte b) {
        this.A05.AJq(b);
    }
}
