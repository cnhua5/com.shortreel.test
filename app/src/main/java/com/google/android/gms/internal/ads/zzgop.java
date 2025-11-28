package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* loaded from: classes5.dex */
public abstract class zzgop extends zzgon implements Oo00oOo00o {
    @Override // com.google.common.util.concurrent.Oo00oOo00o
    public final void addListener(Runnable runnable, Executor executor) {
        zzc().addListener(runnable, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzgon
    public /* bridge */ /* synthetic */ Future zza() {
        throw null;
    }

    public abstract Oo00oOo00o zzc();
}
