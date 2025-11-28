package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.Oo00oOo00o;

/* loaded from: classes5.dex */
public final class zzehc extends zzegz {
    private final zzcgv zza;
    private final zzcva zzb;
    private final zzejp zzc;
    private final zzdbs zzd;
    private final zzdgy zze;
    private final zzcyt zzf;

    @Nullable
    private final ViewGroup zzg;

    @Nullable
    private final zzday zzh;
    private final zzehk zzi;
    private final zzeee zzj;

    public zzehc(zzcgv zzcgvVar, zzcva zzcvaVar, zzejp zzejpVar, zzdbs zzdbsVar, zzdgy zzdgyVar, zzcyt zzcytVar, @Nullable ViewGroup viewGroup, @Nullable zzday zzdayVar, zzehk zzehkVar, zzeee zzeeeVar) {
        this.zza = zzcgvVar;
        this.zzb = zzcvaVar;
        this.zzc = zzejpVar;
        this.zzd = zzdbsVar;
        this.zze = zzdgyVar;
        this.zzf = zzcytVar;
        this.zzg = viewGroup;
        this.zzh = zzdayVar;
        this.zzi = zzehkVar;
        this.zzj = zzeeeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzegz
    public final Oo00oOo00o zzc(zzfdc zzfdcVar, Bundle bundle, zzfcj zzfcjVar, zzfcu zzfcuVar) {
        zzcva zzcvaVar = this.zzb;
        zzcvaVar.zzb(zzfdcVar);
        zzcvaVar.zzc(bundle);
        zzcvaVar.zzd(new zzcut(zzfcuVar, zzfcjVar, this.zzi));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzdZ)).booleanValue()) {
            zzcvaVar.zzg(this.zzj);
        }
        zzcpo zzcpoVarZzg = this.zza.zzg();
        zzcpoVarZzg.zzl(zzcvaVar.zze());
        zzcpoVarZzg.zzm(this.zzd);
        zzcpoVarZzg.zzk(this.zzc);
        zzcpoVarZzg.zzd(this.zze);
        zzcpoVarZzg.zzg(new zzcqk(this.zzf, this.zzh));
        zzcpoVarZzg.zze(new zzcoh(this.zzg));
        zzcrw zzcrwVarZzc = zzcpoVarZzg.zzh().zzc();
        return zzcrwVarZzc.zzc(zzcrwVarZzc.zzb());
    }
}
