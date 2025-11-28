package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.concurrent.Executor;

/* loaded from: classes5.dex */
final class zzezx {
    private final zzfer zza;
    private final zzcuz zzb;
    private final Executor zzc;
    private zzezv zzd;

    public zzezx(zzfer zzferVar, zzcuz zzcuzVar, Executor executor) {
        this.zza = zzferVar;
        this.zzb = zzcuzVar;
        this.zzc = executor;
    }

    @Deprecated
    /* renamed from: zze */
    public final zzffb zzb() {
        zzfdc zzfdcVarZzb = this.zzb.zzb();
        return this.zza.zzd(zzfdcVarZzb.zzd, zzfdcVarZzb.zzg, zzfdcVarZzb.zzk);
    }

    public final Oo00oOo00o zza() {
        Oo00oOo00o oo00oOo00oZza;
        zzezv zzezvVar = this.zzd;
        if (zzezvVar != null) {
            return zzgot.zza(zzezvVar);
        }
        if (((Boolean) zzbep.zza.zze()).booleanValue()) {
            zzgol zzgolVarZzw = zzgol.zzw(this.zzb.zza().zze(this.zza.zze()));
            zzezu zzezuVar = new zzezu(this);
            Executor executor = this.zzc;
            oo00oOo00oZza = (zzgol) zzgot.zzg((zzgol) zzgot.zzk(zzgolVarZzw, zzezuVar, executor), zzdzk.class, new zzezt(this), executor);
        } else {
            zzezv zzezvVar2 = new zzezv(null, zzb(), null);
            this.zzd = zzezvVar2;
            oo00oOo00oZza = zzgot.zza(zzezvVar2);
        }
        return zzgot.zzk(oo00oOo00oZza, zzezw.zza, this.zzc);
    }

    public final /* synthetic */ zzezv zzc() {
        return this.zzd;
    }

    public final /* synthetic */ void zzd(zzezv zzezvVar) {
        this.zzd = zzezvVar;
    }
}
