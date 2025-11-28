package com.facebook.ads.redexgen.core;

import android.os.Looper;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;
import java.util.List;

/* renamed from: com.facebook.ads.redexgen.X.nF */
/* loaded from: assets/audience_network.dex */
public interface InterfaceC4497nF extends InterfaceC28722s, CX, ET, C9Q {

    @MetaExoPlayerCustomization(type = {"TEMPORARY"}, value = "Temporary Noop Implementation until we completely migrate")
    public static final InterfaceC4497nF A00 = new InterfaceC4497nF() { // from class: com.facebook.ads.redexgen.X.9S
        @Override // com.facebook.ads.redexgen.core.InterfaceC28722s
        public final /* synthetic */ void ACv(C4543o0 c4543o0) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC28722s
        public final /* synthetic */ void ACw(List list) {
        }

        @Override // com.facebook.ads.redexgen.core.CX
        public final /* synthetic */ void AD6(int i, C4441mL c4441mL, CG cg) {
        }

        @Override // com.facebook.ads.redexgen.core.CX
        public final /* synthetic */ void ADw(int i, C4441mL c4441mL, CE ce, CG cg) {
        }

        @Override // com.facebook.ads.redexgen.core.CX
        public final /* synthetic */ void ADy(int i, C4441mL c4441mL, CE ce, CG cg, Object obj, Object obj2) {
        }

        @Override // com.facebook.ads.redexgen.core.CX
        public final /* synthetic */ void AE1(int i, C4441mL c4441mL, CE ce, CG cg, IOException iOException, boolean z) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC28722s
        public final /* synthetic */ void AEb(C4578ob c4578ob) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC28722s
        public final /* synthetic */ void AEd(C4580od c4580od) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC28722s
        public final /* synthetic */ void AEf(boolean z, int i) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC28722s
        public final /* synthetic */ void AFB() {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC28722s
        public final /* synthetic */ void AFQ(Timeline timeline, int i) {
            AbstractC28712r.A00(this, timeline, i);
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC28722s
        public final /* synthetic */ void AFU(C4549o6 c4549o6) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC4497nF
        public final void AC5() {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC4497nF
        public final void AIv(InterfaceC28792z interfaceC28792z, Looper looper) {
        }
    };

    void AC5();

    void AIv(InterfaceC28792z interfaceC28792z, Looper looper);
}
