package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;

/* loaded from: classes5.dex */
public abstract class zzgnp extends AbstractExecutorService implements zzgpd {
    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return zzgps.zze(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgpd
    public final /* synthetic */ Future submit(Runnable runnable) {
        return (Oo00oOo00o) super.submit(runnable);
    }

    @Override // com.google.android.gms.internal.ads.zzgpd
    /* renamed from: zza */
    public final Oo00oOo00o submit(Runnable runnable) {
        return (Oo00oOo00o) super.submit(runnable);
    }

    @Override // com.google.android.gms.internal.ads.zzgpd
    /* renamed from: zzb */
    public final Oo00oOo00o submit(Runnable runnable, Object obj) {
        return (Oo00oOo00o) super.submit(runnable, obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgpd
    /* renamed from: zzc */
    public final Oo00oOo00o submit(Callable callable) {
        return (Oo00oOo00o) super.submit(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        return new zzgps(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgpd
    public final /* synthetic */ Future submit(Runnable runnable, Object obj) {
        return (Oo00oOo00o) super.submit(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgpd
    public final /* synthetic */ Future submit(Callable callable) {
        return (Oo00oOo00o) super.submit(callable);
    }
}
