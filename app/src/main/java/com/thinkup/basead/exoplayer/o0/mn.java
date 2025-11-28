package com.thinkup.basead.exoplayer.o0;

import android.annotation.TargetApi;
import android.media.MediaCrypto;

@TargetApi(16)
/* loaded from: classes7.dex */
public final class mn implements mo {
    private final boolean m;
    private final MediaCrypto o;

    private mn(MediaCrypto mediaCrypto) {
        this(mediaCrypto, false);
    }

    public final MediaCrypto o() {
        return this.o;
    }

    public mn(MediaCrypto mediaCrypto, boolean z) {
        this.o = (MediaCrypto) com.thinkup.basead.exoplayer.mn.o.o(mediaCrypto);
        this.m = z;
    }

    @Override // com.thinkup.basead.exoplayer.o0.mo
    public final boolean o(String str) {
        return !this.m && this.o.requiresSecureDecoderComponent(str);
    }
}
