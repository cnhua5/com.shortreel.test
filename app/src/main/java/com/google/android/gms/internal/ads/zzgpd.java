package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* loaded from: classes5.dex */
public interface zzgpd extends ExecutorService {
    @Override // java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgpd
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    Oo00oOo00o submit(Runnable runnable);

    @Override // java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgpd
    /* renamed from: zzb, reason: merged with bridge method [inline-methods] */
    Oo00oOo00o submit(Runnable runnable, Object obj);

    @Override // java.util.concurrent.ExecutorService, com.google.android.gms.internal.ads.zzgpd
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    Oo00oOo00o submit(Callable callable);
}
