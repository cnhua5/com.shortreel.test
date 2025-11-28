package com.facebook.ads.redexgen.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import javax.annotation.Nullable;

@MetaExoPlayerCustomization(type = {"NEW_CLASS"}, value = "Encapsulate error info from subtitle decoder")
/* renamed from: com.facebook.ads.redexgen.X.Dp, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public class C3139Dp {

    @Nullable
    public final C4594or A00;
    public final Throwable A01;

    public C3139Dp(@Nullable C4594or c4594or, Throwable th) {
        this.A00 = c4594or;
        this.A01 = th;
    }
}
