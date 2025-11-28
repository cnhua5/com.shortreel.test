package com.facebook.ads.redexgen.core;

import java.io.File;

/* renamed from: com.facebook.ads.redexgen.X.jQ, reason: case insensitive filesystem */
/* loaded from: assets/audience_network.dex */
public final class C4274jQ implements InterfaceC3323Ks<File> {
    @Override // com.facebook.ads.redexgen.core.InterfaceC3323Ks
    public final C3322Kr<File> A3p(File file, LA la) {
        if (file.exists()) {
            return new C3322Kr<>(true, file);
        }
        return new C3322Kr<>(false, null);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3323Ks
    public final void A55(File file, LA la) {
    }
}
