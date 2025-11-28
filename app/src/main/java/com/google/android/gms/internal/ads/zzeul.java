package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.concurrent.Callable;

/* loaded from: classes5.dex */
public final class zzeul implements zzeup {
    private final zzgpd zza;
    private final Context zzb;

    public zzeul(zzgpd zzgpdVar, Context context) {
        this.zza = zzgpdVar;
        this.zzb = context;
    }

    @Override // com.google.android.gms.internal.ads.zzeup
    public final Oo00oOo00o zza() {
        return this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzeuk
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc();
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzeup
    public final int zzb() {
        return 37;
    }

    public final /* synthetic */ zzeuj zzc() {
        return new zzeuj(com.google.android.gms.ads.internal.util.zzac.zzb(this.zzb, (String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzgB)));
    }
}
