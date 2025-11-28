package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.os.Looper;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* renamed from: com.facebook.ads.redexgen.X.98, reason: invalid class name */
/* loaded from: assets/audience_network.dex */
public final class AnonymousClass98 extends AbstractC4448mS implements InterfaceC3104Cg {
    public long A00;
    public C5H A01;
    public InterfaceC4270jM<InterfaceExecutorC3175Ez> A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final int A06;
    public final C2Q A07;
    public final C4585oi A08;
    public final InterfaceC29284w A09;
    public final C9U A0A;
    public final InterfaceC3098Ca A0B;
    public final InterfaceC3153Ed A0C;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.jM != com.google.common.base.Supplier<com.facebook.ads.androidx.media3.exoplayer.util.ReleasableExecutor> */
    @MetaExoPlayerCustomization("Allow for passing a new drmSessionManager")
    public AnonymousClass98(C4585oi c4585oi, InterfaceC29284w interfaceC29284w, InterfaceC3098Ca interfaceC3098Ca, C9U c9u, InterfaceC3153Ed interfaceC3153Ed, int i, InterfaceC4270jM<InterfaceExecutorC3175Ez> interfaceC4270jM) {
        this.A07 = (C2Q) C3M.A01(c4585oi.A03);
        this.A08 = c4585oi;
        this.A09 = interfaceC29284w;
        this.A0B = interfaceC3098Ca;
        this.A0A = c9u == null ? C9U.A00 : c9u;
        this.A0C = interfaceC3153Ed;
        this.A06 = i;
        this.A04 = true;
        this.A00 = -9223372036854775807L;
        this.A02 = interfaceC4270jM;
    }

    private void A00() {
        final Timeline anonymousClass97 = new AnonymousClass97(this.A00, this.A05, false, this.A03, null, this.A08);
        if (this.A04) {
            Timeline timeline = new C9C(anonymousClass97) { // from class: com.facebook.ads.redexgen.X.12
                @Override // com.facebook.ads.redexgen.core.C9C, com.facebook.ads.androidx.media3.common.Timeline
                public final C4565oN A0I(int i, C4565oN c4565oN, boolean z) {
                    super.A0I(i, c4565oN, z);
                    c4565oN.A05 = true;
                    return c4565oN;
                }

                @Override // com.facebook.ads.redexgen.core.C9C, com.facebook.ads.androidx.media3.common.Timeline
                public final C4563oL A0L(int i, C4563oL c4563oL, long j) {
                    super.A0L(i, c4563oL, j);
                    c4563oL.A0F = true;
                    return c4563oL;
                }
            };
            anonymousClass97 = timeline;
        }
        A05(anonymousClass97);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC4448mS
    public final void A09() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC4448mS
    public final void A0A(C5H c5h) {
        this.A01 = c5h;
        this.A0A.AGK();
        this.A0A.AIu((Looper) C3M.A01(Looper.myLooper()), A00());
        A00();
    }

    @Override // com.facebook.ads.redexgen.core.CL
    @MetaExoPlayerCustomization("PlayerId needs to be set")
    public final InterfaceC4442mM A5O(C4441mL c4441mL, EO eo, long j) {
        InterfaceExecutorC3175Ez interfaceExecutorC3175Ez;
        InterfaceC4529nl interfaceC4529nlA5A = this.A09.A5A();
        if (this.A01 != null) {
            interfaceC4529nlA5A.A3v(this.A01);
        }
        Uri uri = this.A07.A00;
        InterfaceC3099Cb interfaceC3099CbA5P = this.A0B.A5P(C29967m.A03);
        C9U c9u = this.A0A;
        C9P c9pA01 = A01(c4441mL);
        InterfaceC3153Ed interfaceC3153Ed = this.A0C;
        CW cwA02 = A02(c4441mL);
        String str = this.A07.A04;
        int i = this.A06;
        if (this.A02 != null) {
            interfaceExecutorC3175Ez = this.A02.get();
        } else {
            interfaceExecutorC3175Ez = null;
        }
        return new C9A(uri, interfaceC4529nlA5A, interfaceC3099CbA5P, c9u, c9pA01, interfaceC3153Ed, cwA02, this, eo, str, i, interfaceExecutorC3175Ez);
    }

    @Override // com.facebook.ads.redexgen.core.CL
    public final void ABu() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3104Cg
    public final void AFH(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.A00;
        }
        if (!this.A04 && this.A00 == j && this.A05 == z && this.A03 == z2) {
            return;
        }
        this.A00 = j;
        this.A05 = z;
        this.A03 = z2;
        this.A04 = false;
        A00();
    }

    @Override // com.facebook.ads.redexgen.core.CL
    public final void AH0(InterfaceC4442mM interfaceC4442mM) {
        ((C9A) interfaceC4442mM).A0a();
    }
}
