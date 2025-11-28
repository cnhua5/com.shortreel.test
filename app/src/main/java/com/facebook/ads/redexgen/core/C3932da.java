package com.facebook.ads.redexgen.core;

import android.database.ContentObserver;
import android.os.Handler;

/* renamed from: com.facebook.ads.redexgen.X.da */
/* loaded from: assets/audience_network.dex */
public final class C3932da extends ContentObserver {
    public final C3126Dc A00;

    public C3932da(Handler handler, C3126Dc c3126Dc) {
        super(handler);
        this.A00 = c3126Dc;
    }

    @Override // android.database.ContentObserver
    public final boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.A00.A0f();
    }
}
