package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.concurrent.Callable;

/* loaded from: classes5.dex */
public final class zzewk implements zzeup {
    public zzewk(zzbyk zzbykVar, zzgpd zzgpdVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzeup
    public final Oo00oOo00o zza() {
        final Oo00oOo00o oo00oOo00oZza = zzgot.zza(null);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzgn)).booleanValue()) {
            oo00oOo00oZza = zzgot.zza(null);
        }
        final Oo00oOo00o oo00oOo00oZza2 = zzgot.zza(null);
        return zzgot.zzn(oo00oOo00oZza, oo00oOo00oZza2).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzewj
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new zzewl((String) oo00oOo00oZza.get(), (String) oo00oOo00oZza2.get());
            }
        }, zzbzh.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzeup
    public final int zzb() {
        return 47;
    }
}
