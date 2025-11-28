package com.applovin.impl;

import com.applovin.impl.b6;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public abstract class j2 {
    private static boolean a;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.applovin.impl.sdk.k kVar) {
        if (a) {
            return;
        }
        kVar.E().a(c2.E0, "no_ads_loaded");
    }

    public static void b(final com.applovin.impl.sdk.k kVar) {
        Long l = (Long) kVar.a(o3.d8);
        if (l.longValue() <= 0) {
            return;
        }
        kVar.r0().a(new p6(kVar, true, "submitIntegrationErrorReport", new Runnable() { // from class: com.applovin.impl.oO000ǋoO000ٷǋ
            @Override // java.lang.Runnable
            public final void run() {
                j2.a(kVar);
            }
        }), b6.b.OTHER, TimeUnit.SECONDS.toMillis(l.longValue()));
    }

    public static void a() {
        a = true;
    }
}
