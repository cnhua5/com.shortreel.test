package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.io.File;

/* loaded from: classes5.dex */
final class zzgch implements zzgcg {
    private final zzfvl zza;
    private final zzfvl zzb;
    private final zzhpr zzc;
    private final zzgea zzd;

    public zzgch(zzfvl zzfvlVar, zzfvl zzfvlVar2, zzhpr zzhprVar, zzgea zzgeaVar) {
        this.zza = zzfvlVar;
        this.zzb = zzfvlVar2;
        this.zzc = zzhprVar;
        this.zzd = zzgeaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgcg
    public final Oo00oOo00o zza() {
        Oo00oOo00o oo00oOo00oZzb = this.zza.zzb();
        this.zzd.zze(15302, oo00oOo00oZzb);
        return oo00oOo00oZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgcg
    public final Oo00oOo00o zzb(zzfwm zzfwmVar) {
        Oo00oOo00o oo00oOo00oZzc = this.zza.zzc(zzfwmVar);
        this.zzd.zze(15303, oo00oOo00oZzc);
        return oo00oOo00oZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgcg
    public final Oo00oOo00o zzc(byte[] bArr) {
        Oo00oOo00o oo00oOo00oZzc = this.zzb.zzc(bArr);
        this.zzd.zze(15305, oo00oOo00oZzc);
        return oo00oOo00oZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgcg
    public final File zzd() {
        return this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgcg
    public final Oo00oOo00o zze(byte[] bArr) {
        Oo00oOo00o oo00oOo00oZzc = ((zzfvl) this.zzc.zzb()).zzc(bArr);
        this.zzd.zze(15307, oo00oOo00oZzc);
        return oo00oOo00oZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzgcg
    public final File zzf() {
        return ((zzfvl) this.zzc.zzb()).zza();
    }
}
