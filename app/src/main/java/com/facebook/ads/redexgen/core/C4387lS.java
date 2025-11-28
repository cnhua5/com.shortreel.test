package com.facebook.ads.redexgen.core;

/* renamed from: com.facebook.ads.redexgen.X.lS, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C4387lS implements InterfaceC3224Gw {
    public final int A00;
    public final int A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final long A05;
    public final boolean A06;

    public C4387lS(long j, long j2, int i, int i2, boolean z) {
        this.A05 = j;
        this.A04 = j2;
        this.A01 = i2 == -1 ? 1 : i2;
        this.A00 = i;
        this.A06 = z;
        if (j == -1) {
            this.A02 = -1L;
            this.A03 = -9223372036854775807L;
        } else {
            this.A02 = j - j2;
            this.A03 = A01(j, j2, i);
        }
    }

    private long A00(long j) {
        long positionOffset = this.A01;
        long j2 = ((this.A00 * j) / 8000000) / positionOffset;
        long positionOffset2 = this.A01;
        long positionOffset3 = j2 * positionOffset2;
        if (this.A02 != -1) {
            positionOffset3 = Math.min(positionOffset3, this.A02 - this.A01);
        }
        long positionOffset4 = Math.max(positionOffset3, 0L);
        long positionOffset5 = this.A04;
        return positionOffset5 + positionOffset4;
    }

    public static long A01(long j, long j2, int i) {
        return ((Math.max(0L, j - j2) * 8) * 1000000) / i;
    }

    public final long A02(long j) {
        return A01(j, this.A04, this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final long A7l() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final C3223Gv A8t(long j) {
        if (this.A02 == -1 && !this.A06) {
            return new C3223Gv(new C3225Gx(0L, this.A04));
        }
        long jA00 = A00(j);
        long jA02 = A02(jA00);
        C3225Gx seekPoint = new C3225Gx(jA02, jA00);
        if (this.A02 == -1 || jA02 >= j || this.A01 + jA00 >= this.A05) {
            return new C3223Gv(seekPoint);
        }
        long seekTimeUs = this.A01 + jA00;
        long secondSeekPosition = A02(seekTimeUs);
        return new C3223Gv(seekPoint, new C3225Gx(secondSeekPosition, seekTimeUs));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final boolean AAa() {
        return this.A02 != -1 || this.A06;
    }
}
