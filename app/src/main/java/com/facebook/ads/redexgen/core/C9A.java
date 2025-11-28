package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.os.Handler;
import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.ads.androidx.media3.extractor.metadata.icy.IcyHeaders;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* renamed from: com.facebook.ads.redexgen.X.9A */
/* loaded from: assets/audience_network.dex */
public final class C9A implements InterfaceC4442mM, GY, InterfaceC3156Eg<C4440mK>, InterfaceC3160Ek, InterfaceC3111Cn {
    public static byte[] A0e;
    public static String[] A0f = {"o2fAJH6DTExx5HfWJCXs", "", "TsjJo55j6Kq128TfeQrvBtnORCvXohBg", "QpymssT", "p1Azi7mByqrjPk9ZTQVOCdIp8WANOiZ", "P8K3es9juVbjT7QsA9zjw4fZ7CWDxkC3", "f2TCNbDOQ", "8xae32DDfRwM"};
    public static final C4594or A0g;
    public static final Map<String, String> A0h;
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public long A05;
    public InterfaceC4443mN A06;
    public C3106Ci A07;
    public InterfaceC3224Gw A08;
    public IcyHeaders A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public C3105Ch[] A0K;
    public C4434mE[] A0L;
    public final long A0M;
    public final Uri A0N;
    public final Handler A0O;
    public final C3W A0P;
    public final InterfaceC4529nl A0Q;
    public final C9P A0R;
    public final C9U A0S;
    public final CW A0T;
    public final InterfaceC3099Cb A0U;
    public final InterfaceC3104Cg A0V;
    public final EO A0W;
    public final InterfaceC3153Ed A0X;
    public final C4397lc A0Y;
    public final Runnable A0Z;
    public final Runnable A0a;
    public final String A0b;
    public final boolean A0c;

    @MetaExoPlayerCustomization(type = {"NEW_CLASS_ARG"})
    public final boolean A0d;

    public static String A0B(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0e, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 68);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0I() {
        A0e = new byte[]{-76, -81, -55, -33, -109, -77, -53, -38, -57, -86, -57, -38, -57, -29, 6, -8, -5, -4, 9, -47, -25, 9, 6, -2, 9, -4, 10, 10, 0, 13, -4, -28, -4, -5, 0, -8, -25, -4, 9, 0, 6, -5, -62, -27, -41, -38, -33, -28, -35, -106, -36, -33, -28, -33, -23, -34, -37, -38, -106, -40, -37, -36, -27, -24, -37, -106, -26, -24, -37, -26, -41, -24, -41, -22, -33, -27, -28, -106, -33, -23, -106, -39, -27, -29, -26, -30, -37, -22, -37, -92, -49, -14, -28, -25, -20, -15, -22, -93, -23, -20, -15, -20, -10, -21, -24, -25, -93, -27, -24, -23, -14, -11, -24, -93, -13, -11, -24, -13, -28, -11, -28, -9, -20, -14, -15, -93, -20, -10, -93, -26, -14, -16, -13, -17, -24, -9, -24, -79, -93, -40, -43, -52, -67, -93, -12, 3, 3, -1, -4, -10, -12, 7, -4, 2, 1, -62, 11, -64, -4, -10, 12, -6, -12, 10, 47, 54, 45, 45};
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x003a, code lost:
    
        throw new java.lang.RuntimeException();
     */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0044  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long AIP(com.facebook.ads.redexgen.core.InterfaceC4404lj[] r15, boolean[] r16, com.facebook.ads.redexgen.core.InterfaceC3115Cr[] r17, boolean[] r18, long r19) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.core.C9A.AIP(com.facebook.ads.redexgen.X.lj[], boolean[], com.facebook.ads.redexgen.X.Cr[], boolean[], long):long");
    }

    static {
        A0I();
        A0h = A0D();
        A0g = new C2D().A0y(A0B(161, 3, 77)).A11(A0B(144, 17, 79)).A14();
    }

    public C9A(Uri uri, InterfaceC4529nl interfaceC4529nl, InterfaceC3099Cb interfaceC3099Cb, C9U c9u, C9P c9p, InterfaceC3153Ed interfaceC3153Ed, CW cw, InterfaceC3104Cg interfaceC3104Cg, EO eo, String str, int i, InterfaceExecutorC3175Ez interfaceExecutorC3175Ez) {
        C4397lc c4397lc;
        this.A0N = uri;
        this.A0Q = interfaceC4529nl;
        this.A0S = c9u;
        this.A0R = c9p;
        this.A0X = interfaceC3153Ed;
        this.A0T = cw;
        this.A0V = interfaceC3104Cg;
        this.A0W = eo;
        this.A0b = str;
        this.A0M = i;
        if (interfaceExecutorC3175Ez != null) {
            c4397lc = new C4397lc(interfaceExecutorC3175Ez);
        } else {
            c4397lc = new C4397lc(A0B(13, 29, 83));
        }
        this.A0Y = c4397lc;
        this.A0U = interfaceC3099Cb;
        this.A0P = new C3W();
        this.A0Z = new Runnable() { // from class: com.facebook.ads.redexgen.X.Ce
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0F();
            }
        };
        this.A0a = new Runnable() { // from class: com.facebook.ads.redexgen.X.Cf
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0b();
            }
        };
        this.A0O = AbstractC29064a.A0Y();
        this.A0K = new C3105Ch[0];
        this.A0L = new C4434mE[0];
        this.A05 = -9223372036854775807L;
        this.A03 = -9223372036854775807L;
        this.A00 = 1;
        this.A0d = MetaExoPlayerUpgradeConfig.A03(EnumC4193i2.A0d) || MetaExoPlayerUpgradeConfig.A03(EnumC4193i2.A0e) || MetaExoPlayerUpgradeConfig.A03(EnumC4193i2.A1f);
        this.A0c = MetaExoPlayerUpgradeConfig.A03(EnumC4193i2.A0g);
    }

    private int A00() {
        int i = 0;
        for (C4434mE c4434mE : this.A0L) {
            int extractedSamplesCount = c4434mE.A0P();
            i += extractedSamplesCount;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long A03(boolean r8) {
        /*
            r7 = this;
            r1 = -9223372036854775808
            r5 = 0
        L3:
            com.facebook.ads.redexgen.X.mE[] r0 = r7.A0L
            int r0 = r0.length
            if (r5 >= r0) goto L4b
            if (r8 != 0) goto L36
            com.facebook.ads.redexgen.X.Ci r0 = r7.A07
            java.lang.Object r6 = com.facebook.ads.redexgen.core.C3M.A01(r0)
            java.lang.String[] r4 = com.facebook.ads.redexgen.core.C9A.A0f
            r0 = 6
            r3 = r4[r0]
            r0 = 7
            r0 = r4[r0]
            int r3 = r3.length()
            int r0 = r0.length()
            if (r3 == r0) goto L45
            java.lang.String[] r4 = com.facebook.ads.redexgen.core.C9A.A0f
            java.lang.String r3 = "FDopTuaFs"
            r0 = 6
            r4[r0] = r3
            java.lang.String r3 = "ze95XzERDUjm"
            r0 = 7
            r4[r0] = r3
            com.facebook.ads.redexgen.X.Ci r6 = (com.facebook.ads.redexgen.core.C3106Ci) r6
            boolean[] r0 = r6.A01
            boolean r0 = r0[r5]
            if (r0 == 0) goto L42
        L36:
            com.facebook.ads.redexgen.X.mE[] r0 = r7.A0L
            r0 = r0[r5]
            long r3 = r0.A0T()
            long r1 = java.lang.Math.max(r1, r3)
        L42:
            int r5 = r5 + 1
            goto L3
        L45:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>()
            throw r0
        L4b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.core.C9A.A03(boolean):long");
    }

    private C4434mE A06(C3105Ch c3105Ch) {
        int length = this.A0L.length;
        for (int i = 0; i < length; i++) {
            if (c3105Ch.equals(this.A0K[i])) {
                return this.A0L[i];
            }
        }
        C4434mE c4434mEA0B = C4434mE.A0B(this.A0W, this.A0S, this.A0R);
        c4434mEA0B.A0d(this);
        int trackCount = length + 1;
        C3105Ch[] c3105ChArr = (C3105Ch[]) Arrays.copyOf(this.A0K, trackCount);
        c3105ChArr[length] = c3105Ch;
        this.A0K = (C3105Ch[]) AbstractC29064a.A1H(c3105ChArr);
        int trackCount2 = length + 1;
        C4434mE[] c4434mEArr = (C4434mE[]) Arrays.copyOf(this.A0L, trackCount2);
        c4434mEArr[length] = c4434mEA0B;
        this.A0L = (C4434mE[]) AbstractC29064a.A1H(c4434mEArr);
        return c4434mEA0B;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3156Eg
    /* renamed from: A07 */
    public final C3157Eh AE0(C4440mK c4440mK, long j, long j2, IOException iOException, int i) {
        C3157Eh c3157EhA01;
        C30249b c30249b = c4440mK.A08;
        CE ce = new CE(c4440mK.A05, c4440mK.A01, c30249b.A01(), c30249b.A02(), j, j2, c30249b.A00());
        long jA8m = this.A0X.A8m(new C3152Ec(ce, new CG(1, -1, null, 0, null, AbstractC29064a.A0P(c4440mK.A00), AbstractC29064a.A0P(this.A03)), iOException, i));
        if (jA8m == -9223372036854775807L) {
            c3157EhA01 = C4397lc.A06;
        } else {
            int iA00 = A00();
            boolean z = iA00 > this.A02;
            if (A0U(c4440mK, iA00)) {
                c3157EhA01 = C4397lc.A01(z, jA8m);
            } else {
                c3157EhA01 = C4397lc.A05;
            }
        }
        this.A0T.A07(ce, 1, -1, null, 0, null, c4440mK.A00, this.A03, iOException, !c3157EhA01.A02());
        return c3157EhA01;
    }

    public static Map<String, String> A0D() {
        HashMap map = new HashMap();
        map.put(A0B(1, 12, 34), A0B(0, 1, 63));
        Map<String, String> headers = Collections.unmodifiableMap(map);
        return headers;
    }

    @EnsuresNonNull({"trackState", "seekMap"})
    private void A0E() {
        C3M.A08(this.A0G);
        C3M.A01(this.A07);
        C3M.A01(this.A08);
    }

    public void A0F() {
        Metadata metadataA05;
        if (this.A0H || this.A0G) {
            return;
        }
        boolean z = this.A0I;
        String[] strArr = A0f;
        if (strArr[1].length() == strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0f;
        strArr2[2] = "grMxxjGjFdBhxw9MDZtvFg4OZy35nlzN";
        strArr2[5] = "E38rNlujzeckGRbn7d7aukKxtTtuF9Uw";
        if (!z || this.A08 == null) {
            return;
        }
        for (C4434mE c4434mE : this.A0L) {
            if (c4434mE.A0U() == null) {
                return;
            }
        }
        this.A0P.A02();
        int length = this.A0L.length;
        C4560oH[] c4560oHArr = new C4560oH[length];
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            C4594or c4594orA14 = (C4594or) C3M.A01(this.A0L[i].A0U());
            String str = c4594orA14.A0W;
            boolean zA0C = AbstractC28612h.A0C(str);
            boolean z2 = zA0C || AbstractC28612h.A0F(str);
            zArr[i] = z2;
            this.A0A |= z2;
            IcyHeaders icyHeaders = this.A09;
            if (icyHeaders != null) {
                if (zA0C || this.A0K[i].A01) {
                    Metadata metadata = c4594orA14.A0P;
                    if (metadata == null) {
                        metadataA05 = new Metadata(icyHeaders);
                    } else {
                        metadataA05 = metadata.A05(icyHeaders);
                    }
                    C2D c2dA0v = c4594orA14.A07().A0v(metadataA05);
                    if (A0f[0].length() != 20) {
                        throw new RuntimeException();
                    }
                    String[] strArr3 = A0f;
                    strArr3[2] = "WsODqr3j7Qd6qKAaI5Z8JETVOkriGcMH";
                    strArr3[5] = "rCf1buyjz0YjJBdswvkAeWhqIr4TjJn3";
                    c4594orA14 = c2dA0v.A14();
                }
                if (zA0C) {
                    int trackCount = c4594orA14.A04;
                    if (trackCount == -1) {
                        int trackCount2 = c4594orA14.A0D;
                        if (trackCount2 == -1) {
                            int trackCount3 = icyHeaders.A00;
                            if (trackCount3 != -1) {
                                C2D c2dA07 = c4594orA14.A07();
                                int trackCount4 = icyHeaders.A00;
                                c4594orA14 = c2dA07.A0a(trackCount4).A14();
                            }
                        }
                    }
                }
            }
            c4560oHArr[i] = new C4560oH(c4594orA14);
        }
        this.A07 = new C3106Ci(new C4431mA(c4560oHArr), zArr);
        this.A0G = true;
        ((InterfaceC4443mN) C3M.A01(this.A06)).AEk(this);
    }

    public void A0G() {
        this.A0O.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Cd
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0c();
            }
        });
    }

    private void A0H() {
        C4440mK c4440mK = new C4440mK(this, this.A0N, this.A0Q, this.A0U, this, this.A0P);
        if (this.A0G) {
            C3M.A08(A0S());
            if (this.A03 != -9223372036854775807L && this.A05 >= this.A03) {
                this.A0D = true;
                this.A05 = -9223372036854775807L;
                return;
            }
            c4440mK.A04(((InterfaceC3224Gw) C3M.A01(this.A08)).A8t(this.A05).A00.A00, this.A05);
            for (C4434mE c4434mE : this.A0L) {
                c4434mE.A0b(this.A05);
            }
            this.A05 = -9223372036854775807L;
        }
        this.A02 = A00();
        this.A0T.A06(new CE(c4440mK.A05, c4440mK.A01, this.A0Y.A08(c4440mK, this, this.A0X.A8R(this.A00))), 1, -1, null, 0, null, c4440mK.A00, this.A03, 0);
    }

    private final void A0J() throws IOException {
        this.A0Y.A0B(this.A0X.A8R(this.A00));
    }

    private void A0K(int i) {
        A0E();
        boolean[] zArr = this.A07.A03;
        if (!zArr[i]) {
            C4594or c4594orA08 = this.A07.A00.A05(i).A08(0);
            this.A0T.A03(AbstractC28612h.A01(c4594orA08.A0W), c4594orA08, 0, null, this.A04);
            zArr[i] = true;
        }
    }

    private void A0L(int i) {
        A0E();
        boolean[] zArr = this.A07.A02;
        if (this.A0F && zArr[i]) {
            if (this.A0L[i].A0g(false)) {
                return;
            }
            this.A05 = 0L;
            this.A0F = false;
            this.A0E = true;
            this.A04 = 0L;
            this.A02 = 0;
            for (C4434mE c4434mE : this.A0L) {
                c4434mE.A0Z();
            }
            ((InterfaceC4443mN) C3M.A01(this.A06)).ACs(this);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3156Eg
    /* renamed from: A0M */
    public final void ADz(C4440mK c4440mK, long j, long j2) {
        long largestQueuedTimestampUs;
        if (this.A03 == -9223372036854775807L && this.A08 != null) {
            boolean zAAa = this.A08.AAa();
            long jA03 = A03(true);
            String[] strArr = A0f;
            if (strArr[1].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0f;
            strArr2[6] = "VBgm4XD5c";
            strArr2[7] = "eM9hzsMViOdm";
            if (jA03 == Long.MIN_VALUE) {
                largestQueuedTimestampUs = 0;
            } else {
                largestQueuedTimestampUs = 10000 + jA03;
            }
            this.A03 = largestQueuedTimestampUs;
            this.A0V.AFH(this.A03, zAAa, this.A0C);
        }
        C30249b c30249b = c4440mK.A08;
        this.A0T.A08(new CE(c4440mK.A05, c4440mK.A01, c30249b.A01(), c30249b.A02(), j, j2, c30249b.A00()), 1, -1, null, 0, null, c4440mK.A00, this.A03, c4440mK, null);
        this.A0D = true;
        ((InterfaceC4443mN) C3M.A01(this.A06)).ACs(this);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3156Eg
    /* renamed from: A0N */
    public final void AE3(C4440mK c4440mK, long j, long j2, int i) {
        CE ce;
        C30249b dataSource = c4440mK.A08;
        if (i == 0) {
            ce = new CE(c4440mK.A05, c4440mK.A01, j);
        } else {
            ce = new CE(c4440mK.A05, c4440mK.A01, dataSource.A01(), dataSource.A02(), j, j2, dataSource.A00());
        }
        this.A0T.A06(ce, 1, -1, null, 0, null, c4440mK.A00, this.A03, i);
        String[] strArr = A0f;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0f;
        strArr2[6] = "RSQzFltms";
        strArr2[7] = "MablvJN0SXK9";
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3156Eg
    /* renamed from: A0O */
    public final void ADx(C4440mK c4440mK, long j, long j2, boolean z) {
        C30249b dataSource = c4440mK.A08;
        this.A0T.A05(new CE(c4440mK.A05, c4440mK.A01, dataSource.A01(), dataSource.A02(), j, j2, dataSource.A00()), 1, -1, null, 0, null, c4440mK.A00, this.A03);
        if (!z) {
            for (C4434mE c4434mE : this.A0L) {
                c4434mE.A0Z();
            }
            if (this.A01 > 0) {
                ((InterfaceC4443mN) C3M.A01(this.A06)).ACs(this);
            }
        }
    }

    /* renamed from: A0R */
    public void A0e(InterfaceC3224Gw interfaceC3224Gw) {
        this.A08 = interfaceC3224Gw;
        this.A03 = interfaceC3224Gw.A7l();
        this.A0C = !this.A0B && interfaceC3224Gw.A7l() == -9223372036854775807L;
        this.A00 = this.A0C ? 7 : 1;
        this.A0V.AFH(this.A03, interfaceC3224Gw.AAa(), this.A0C);
        if (!this.A0G) {
            A0F();
        }
    }

    private boolean A0S() {
        return this.A05 != -9223372036854775807L;
    }

    private boolean A0T() {
        return this.A0E || A0S();
    }

    private boolean A0U(C4440mK c4440mK, int i) {
        if (this.A0B || (this.A08 != null && this.A08.A7l() != -9223372036854775807L)) {
            this.A02 = i;
            return true;
        }
        if (this.A0G && !A0T()) {
            this.A0F = true;
            return false;
        }
        this.A0E = this.A0G;
        this.A04 = 0L;
        this.A02 = 0;
        for (C4434mE c4434mE : this.A0L) {
            c4434mE.A0Z();
        }
        c4440mK.A04(0L, 0L);
        return true;
    }

    private boolean A0V(boolean[] zArr, long j) {
        int length = this.A0L.length;
        for (int i = 0; i < length; i++) {
            if (!this.A0L[i].A0f(j, false) && (zArr[i] || !this.A0A)) {
                return false;
            }
        }
        return true;
    }

    public final int A0X(int i, long j) {
        if (A0T()) {
            return 0;
        }
        A0K(i);
        C4434mE c4434mE = this.A0L[i];
        int iA0Q = c4434mE.A0Q(j, this.A0D);
        c4434mE.A0a(iA0Q);
        if (iA0Q == 0) {
            A0L(i);
        }
        return iA0Q;
    }

    public final int A0Y(int i, C6N c6n, C4516nY c4516nY, int i2) {
        if (A0T()) {
            return -3;
        }
        A0K(i);
        int result = this.A0L[i].A0R(c6n, c4516nY, i2, this.A0D);
        if (result == -3) {
            A0L(i);
        }
        return result;
    }

    public final H1 A0Z() {
        return A06(new C3105Ch(0, true));
    }

    public final void A0a() {
        if (this.A0G) {
            for (C4434mE c4434mE : this.A0L) {
                c4434mE.A0X();
            }
        }
        this.A0Y.A0C(this);
        this.A0O.removeCallbacksAndMessages(null);
        this.A06 = null;
        this.A0H = true;
    }

    public final /* synthetic */ void A0b() {
        if (!this.A0H) {
            ((InterfaceC4443mN) C3M.A01(this.A06)).ACs(this);
        }
    }

    public final /* synthetic */ void A0c() {
        this.A0B = true;
    }

    public final void A0d(int i) throws IOException {
        this.A0L[i].A0W();
        A0J();
    }

    public final boolean A0f(int i) {
        return !A0T() && this.A0L[i].A0g(this.A0D);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3119Cv
    @MetaExoPlayerCustomization("Added in D19760981 for cancel request")
    public final void A4k(long j) {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final boolean A54(long j) {
        if (this.A0D || this.A0Y.A0D() || this.A0F) {
            return false;
        }
        if (this.A0G && this.A01 == 0) {
            return false;
        }
        boolean zA04 = this.A0P.A04();
        boolean continuedLoading = this.A0Y.A0E();
        if (!continuedLoading) {
            A0H();
            return true;
        }
        return zA04;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final void A5s(long j, boolean z) {
        A0E();
        if (A0S()) {
            return;
        }
        boolean[] zArr = this.A07.A01;
        int length = this.A0L.length;
        for (int i = 0; i < length; i++) {
            C4434mE[] c4434mEArr = this.A0L;
            String[] strArr = A0f;
            String str = strArr[6];
            String str2 = strArr[7];
            int trackCount = str.length();
            if (trackCount == str2.length()) {
                throw new RuntimeException();
            }
            A0f[0] = "xFMIvf7swbs88yH1ASsn";
            c4434mEArr[i].A0c(j, z, zArr[i]);
        }
    }

    @Override // com.facebook.ads.redexgen.core.GY
    public final void A6G() {
        this.A0I = true;
        this.A0O.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final long A6j(long j, C7I c7i) {
        A0E();
        if (!this.A08.AAa()) {
            return 0L;
        }
        C3223Gv c3223GvA8t = this.A08.A8t(j);
        long j2 = c3223GvA8t.A00.A01;
        String[] strArr = A0f;
        if (strArr[6].length() == strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0f;
        strArr2[2] = "A6SKS5Ejxr3dBguC5asmpR7Eo1U8ekaX";
        strArr2[5] = "H67kjT3j1V6FB1MougrbLEHHMAKkStlF";
        return c7i.A00(j, j2, c3223GvA8t.A01.A01);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3119Cv
    @MetaExoPlayerCustomization(type = {"NEW_METHOD"}, value = "Added in D9949576 for unstall buffer")
    public final long A6y(long j) {
        if (this.A0d && !this.A0G) {
            return 0L;
        }
        if (this.A0D) {
            return this.A03 - j;
        }
        return A70() - j;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0080  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long A70() {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.ads.redexgen.core.C9A.A70():long");
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final long A8T() {
        return A70();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final C4431mA A9E() {
        A0E();
        return this.A07.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final void ABt() throws IOException {
        A0J();
        if (this.A0D && !this.A0G) {
            if (this.A0c) {
                throw C28622i.A01(A0B(90, 54, 63) + (this.A0N != null ? this.A0N.toString() : A0B(164, 4, 125)), null);
            }
            throw C28622i.A01(A0B(42, 48, 50), null);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3160Ek
    public final void AE4() {
        for (C4434mE c4434mE : this.A0L) {
            c4434mE.A0Y();
        }
        this.A0U.AGr();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3111Cn
    public final void AFb(C4594or c4594or) {
        this.A0O.post(this.A0Z);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final void AGL(InterfaceC4443mN interfaceC4443mN, long j) {
        this.A06 = interfaceC4443mN;
        this.A0P.A04();
        A0H();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final long AGg() {
        if (!this.A0E) {
            return -9223372036854775807L;
        }
        boolean z = this.A0D;
        if (A0f[0].length() == 20) {
            String[] strArr = A0f;
            strArr[1] = "";
            strArr[4] = "OLDtf0M6xpFiQAaUF2mFzXoKXa03XjZ";
            if (z || A00() > this.A02) {
                this.A0E = false;
                long j = this.A04;
                if (A0f[0].length() == 20) {
                    String[] strArr2 = A0f;
                    strArr2[6] = "30bUCuPdV";
                    strArr2[7] = "qvk1tPvPLdJz";
                    return j;
                }
            } else {
                return -9223372036854775807L;
            }
        }
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final void AGm(long j) {
    }

    @Override // com.facebook.ads.redexgen.core.GY
    public final void AIN(final InterfaceC3224Gw interfaceC3224Gw) {
        this.A0O.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Cc
            @Override // java.lang.Runnable
            public final void run() {
                this.A00.A0e(interfaceC3224Gw);
            }
        });
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4442mM
    public final long AIO(@MetaExoPlayerCustomization long j, boolean z) {
        A0E();
        boolean[] zArr = this.A07.A02;
        if (!this.A08.AAa()) {
            j = 0;
        }
        int i = 0;
        this.A0E = false;
        this.A04 = j;
        if (A0S()) {
            this.A05 = j;
            return j;
        }
        if (this.A00 != 7 && A0V(zArr, j)) {
            return j;
        }
        this.A0F = false;
        this.A05 = j;
        this.A0D = false;
        if (this.A0Y.A0E()) {
            C4434mE[] c4434mEArr = this.A0L;
            int length = c4434mEArr.length;
            while (i < length) {
                c4434mEArr[i].A0V();
                String[] strArr = A0f;
                if (strArr[6].length() == strArr[7].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0f;
                strArr2[2] = "OrOS7Vhjp4VBbz175mMxq2SuFvjpl5bQ";
                strArr2[5] = "EAKZg7yj0ctHJiN4FHg90oFZJxg2ecfG";
                i++;
            }
            this.A0Y.A09();
            return j;
        }
        this.A0Y.A0A();
        C4434mE[] c4434mEArr2 = this.A0L;
        int length2 = c4434mEArr2.length;
        while (i < length2) {
            c4434mEArr2[i].A0Z();
            String[] strArr3 = A0f;
            if (strArr3[2].charAt(7) != strArr3[5].charAt(7)) {
                throw new RuntimeException();
            }
            String[] strArr4 = A0f;
            strArr4[6] = "p5drqiHAR";
            strArr4[7] = "h8TdfbRbJweW";
            i++;
        }
        return j;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3119Cv
    @MetaExoPlayerCustomization("Added in D19875605 for error load during pause")
    public final void AIs(boolean z) {
    }

    @Override // com.facebook.ads.redexgen.core.GY
    public final H1 AJh(int i, int i2) {
        return A06(new C3105Ch(i, false));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3119Cv
    @MetaExoPlayerCustomization("Added in D13267633 for lower priority during pause")
    public final void AJq(byte b) {
    }
}
