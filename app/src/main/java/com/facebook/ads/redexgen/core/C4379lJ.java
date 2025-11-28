package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.lJ, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C4379lJ implements InterfaceC3224Gw {
    public final long A00;
    public final boolean A01;
    public final long[] A02;
    public final long[] A03;

    public C4379lJ(long[] jArr, long[] jArr2, long j) {
        C3M.A07(jArr.length == jArr2.length);
        int length = jArr2.length;
        this.A01 = length > 0;
        if (this.A01 && jArr2[0] > 0) {
            int length2 = length + 1;
            this.A02 = new long[length2];
            int length3 = length + 1;
            this.A03 = new long[length3];
            System.arraycopy(jArr, 0, this.A02, 1, length);
            System.arraycopy(jArr2, 0, this.A03, 1, length);
        } else {
            this.A02 = jArr;
            this.A03 = jArr2;
        }
        this.A00 = j;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final long A7l() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final C3223Gv A8t(long j) {
        if (!this.A01) {
            return new C3223Gv(C3225Gx.A04);
        }
        int iA0L = AbstractC29064a.A0L(this.A03, j, true, true);
        C3225Gx c3225Gx = new C3225Gx(this.A03[iA0L], this.A02[iA0L]);
        if (c3225Gx.A01 != j) {
            int targetIndex = this.A03.length;
            if (iA0L != targetIndex - 1) {
                int targetIndex2 = iA0L + 1;
                long j2 = this.A03[targetIndex2];
                int targetIndex3 = iA0L + 1;
                C3225Gx rightSeekPoint = new C3225Gx(j2, this.A02[targetIndex3]);
                return new C3223Gv(c3225Gx, rightSeekPoint);
            }
        }
        return new C3223Gv(c3225Gx);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final boolean AAa() {
        return this.A01;
    }
}
