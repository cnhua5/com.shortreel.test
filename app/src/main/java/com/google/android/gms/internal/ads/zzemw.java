package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public final class zzemw implements zzeup {
    private final Oo00oOo00o zza;
    private final Executor zzb;
    private final ScheduledExecutorService zzc;

    public zzemw(Oo00oOo00o oo00oOo00o, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = oo00oOo00o;
        this.zzb = executor;
        this.zzc = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzeup
    public final Oo00oOo00o zza() {
        Oo00oOo00o oo00oOo00o = this.zza;
        zzemv zzemvVar = zzemv.zza;
        Executor executor = this.zzb;
        Oo00oOo00o oo00oOo00oZzj = zzgot.zzj(oo00oOo00o, zzemvVar, executor);
        if (((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zznn)).intValue() > 0) {
            oo00oOo00oZzj = zzgot.zzi(oo00oOo00oZzj, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(r1)).intValue(), TimeUnit.MILLISECONDS, this.zzc);
        }
        return zzgot.zzh(oo00oOo00oZzj, Throwable.class, zzemu.zza, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzeup
    public final int zzb() {
        return 6;
    }
}
