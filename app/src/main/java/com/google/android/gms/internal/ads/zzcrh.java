package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
public final class zzcrh {
    private final Executor zza;
    private final ScheduledExecutorService zzb;
    private final Oo00oOo00o zzc;
    private volatile boolean zzd = true;

    public zzcrh(Executor executor, ScheduledExecutorService scheduledExecutorService, Oo00oOo00o oo00oOo00o) {
        this.zza = executor;
        this.zzb = scheduledExecutorService;
        this.zzc = oo00oOo00o;
    }

    public final void zza(zzgoq zzgoqVar) {
        zzgot.zzq(this.zzc, new zzcrb(this, zzgoqVar), this.zza);
    }

    public final boolean zzb() {
        return this.zzd;
    }

    public final /* synthetic */ Oo00oOo00o zzc(zzgoq zzgoqVar, Oo00oOo00o oo00oOo00o, zzcqs zzcqsVar) {
        if (zzcqsVar != null) {
            zzgoqVar.zzb(zzcqsVar);
        }
        return zzgot.zzi(oo00oOo00o, ((Long) zzbew.zza.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzb);
    }

    public final /* synthetic */ void zzd() {
        this.zzd = false;
    }

    public final /* synthetic */ void zze(List list, final zzgoq zzgoqVar) {
        if (list == null || list.isEmpty()) {
            this.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcrg
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzgoqVar.zza(new zzdwz(3));
                }
            });
            return;
        }
        Oo00oOo00o oo00oOo00oZza = zzgot.zza(null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final Oo00oOo00o oo00oOo00o = (Oo00oOo00o) it.next();
            zzgob zzgobVar = new zzgob() { // from class: com.google.android.gms.internal.ads.zzcrd
                @Override // com.google.android.gms.internal.ads.zzgob
                public final /* synthetic */ Oo00oOo00o zza(Object obj) {
                    zzgoqVar.zza((Throwable) obj);
                    return zzgot.zza(null);
                }
            };
            Executor executor = this.zza;
            oo00oOo00oZza = zzgot.zzj(zzgot.zzh(oo00oOo00oZza, Throwable.class, zzgobVar, executor), new zzgob() { // from class: com.google.android.gms.internal.ads.zzcre
                @Override // com.google.android.gms.internal.ads.zzgob
                public final /* synthetic */ Oo00oOo00o zza(Object obj) {
                    return this.zza.zzc(zzgoqVar, oo00oOo00o, (zzcqs) obj);
                }
            }, executor);
        }
        zzgot.zzq(oo00oOo00oZza, new zzcrc(this, zzgoqVar), this.zza);
    }

    public final /* synthetic */ void zzf() {
        zzbzh.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcrf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzd();
            }
        });
    }
}
