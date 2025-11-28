package com.facebook.ads.redexgen.core;

import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;

/* renamed from: com.facebook.ads.redexgen.X.7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C30037t implements InterfaceC4356kk {
    public long A00;
    public final long A01;
    public final AnonymousClass45 A03 = new AnonymousClass45();
    public final AnonymousClass45 A02 = new AnonymousClass45();

    public C30037t(long j, long j2, long j3) {
        this.A00 = j;
        this.A01 = j3;
        this.A03.A04(0L);
        this.A02.A04(j2);
    }

    public final void A00(long j) {
        this.A00 = j;
    }

    public final void A01(long j, long j2) {
        if (A02(j)) {
            return;
        }
        this.A03.A04(j);
        this.A02.A04(j2);
    }

    public final boolean A02(long j) {
        long lastIndexedTimeUs = this.A03.A03(this.A03.A02() - 1);
        return j - lastIndexedTimeUs < SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4356kk
    public final long A7b() {
        return this.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final long A7l() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final C3223Gv A8t(long j) {
        int iA0C = AbstractC29064a.A0C(this.A03, j, true, true);
        C3225Gx c3225Gx = new C3225Gx(this.A03.A03(iA0C), this.A02.A03(iA0C));
        if (c3225Gx.A01 != j) {
            int targetIndex = this.A03.A02();
            if (iA0C != targetIndex - 1) {
                int targetIndex2 = iA0C + 1;
                long jA03 = this.A03.A03(targetIndex2);
                int targetIndex3 = iA0C + 1;
                C3225Gx nextSeekPoint = new C3225Gx(jA03, this.A02.A03(targetIndex3));
                return new C3223Gv(c3225Gx, nextSeekPoint);
            }
        }
        return new C3223Gv(c3225Gx);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC4356kk
    public final long A99(long j) {
        return this.A03.A03(AbstractC29064a.A0C(this.A02, j, true, true));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3224Gw
    public final boolean AAa() {
        return true;
    }
}
