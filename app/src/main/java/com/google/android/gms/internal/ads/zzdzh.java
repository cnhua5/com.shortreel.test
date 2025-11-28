package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.Map;

/* loaded from: classes5.dex */
public final class zzdzh implements zzdzj {
    private final Map zza;
    private final zzgpd zzb;
    private final zzcyw zzc;

    public zzdzh(Map map, zzgpd zzgpdVar, zzcyw zzcywVar) {
        this.zza = map;
        this.zzb = zzgpdVar;
        this.zzc = zzcywVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdzj
    public final Oo00oOo00o zza(final zzbuv zzbuvVar) {
        this.zzc.zzdT(zzbuvVar);
        Oo00oOo00o oo00oOo00oZzc = zzgot.zzc(new zzdwz(3));
        for (String str : ((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zziW)).split(",")) {
            final zzhqm zzhqmVar = (zzhqm) this.zza.get(str.trim());
            if (zzhqmVar != null) {
                oo00oOo00oZzc = zzgot.zzh(oo00oOo00oZzc, zzdwz.class, new zzgob() { // from class: com.google.android.gms.internal.ads.zzdzg
                    @Override // com.google.android.gms.internal.ads.zzgob
                    public final /* synthetic */ Oo00oOo00o zza(Object obj) {
                        return ((zzdzj) zzhqmVar.zzb()).zza(zzbuvVar);
                    }
                }, this.zzb);
            }
        }
        zzgot.zzq(oo00oOo00oZzc, new zzdzf(this), zzbzh.zzg);
        return oo00oOo00oZzc;
    }

    public final /* synthetic */ zzcyw zzb() {
        return this.zzc;
    }
}
