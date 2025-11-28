package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.concurrent.Callable;

/* loaded from: classes5.dex */
public final class zzens implements zzeup {
    private final zzgpd zza;
    private final zzfdc zzb;
    private final zzbyz zzc;

    public zzens(zzgpd zzgpdVar, zzfdc zzfdcVar, zzbyz zzbyzVar) {
        this.zza = zzgpdVar;
        this.zzb = zzfdcVar;
        this.zzc = zzbyzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeup
    public final Oo00oOo00o zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzenr
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzeup
    public final int zzb() {
        return 9;
    }

    public final /* synthetic */ zzent zzc() {
        return new zzent(this.zzb.zzk, this.zzc.zzl());
    }
}
