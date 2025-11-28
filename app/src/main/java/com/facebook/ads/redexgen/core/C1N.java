package com.facebook.ads.redexgen.core;

import android.media.AudioAttributes;

/* renamed from: com.facebook.ads.redexgen.X.1N */
/* loaded from: assets/audience_network.dex */
public final class C1N {
    public final AudioAttributes A00;

    public C1N(C4600oy c4600oy) {
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c4600oy.A02).setFlags(c4600oy.A03).setUsage(c4600oy.A05);
        if (AbstractC29064a.A02 >= 29) {
            C1L.A00(usage, c4600oy.A01);
        }
        if (AbstractC29064a.A02 >= 32) {
            C1M.A00(usage, c4600oy.A04);
        }
        this.A00 = usage.build();
    }

    public /* synthetic */ C1N(C4600oy c4600oy, C1K c1k) {
        this(c4600oy);
    }
}
