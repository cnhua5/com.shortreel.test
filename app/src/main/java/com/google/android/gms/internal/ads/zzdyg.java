package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.Oo00oOo00o;
import java.io.InputStreamReader;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* loaded from: classes5.dex */
public final class zzdyg implements zzdzj {
    private static final Pattern zzh = Pattern.compile("Received error HTTP response code: (.*)");
    private final zzdxh zza;
    private final zzgpd zzb;
    private final zzfdc zzc;
    private final ScheduledExecutorService zzd;
    private final zzebk zze;
    private final zzfib zzf;
    private final Context zzg;

    public zzdyg(Context context, zzfdc zzfdcVar, zzdxh zzdxhVar, zzgpd zzgpdVar, ScheduledExecutorService scheduledExecutorService, zzebk zzebkVar, zzfib zzfibVar) {
        this.zzg = context;
        this.zzc = zzfdcVar;
        this.zza = zzdxhVar;
        this.zzb = zzgpdVar;
        this.zzd = scheduledExecutorService;
        this.zze = zzebkVar;
        this.zzf = zzfibVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdzj
    public final Oo00oOo00o zza(zzbuv zzbuvVar) {
        Context context = this.zzg;
        Oo00oOo00o oo00oOo00oZza = this.zza.zza(zzbuvVar);
        zzfhr zzfhrVarZzn = zzfhr.zzn(context, 11);
        zzfia.zzb(oo00oOo00oZza, zzfhrVarZzn);
        Oo00oOo00o oo00oOo00oZzj = zzgot.zzj(oo00oOo00oZza, new zzgob() { // from class: com.google.android.gms.internal.ads.zzdyf
            @Override // com.google.android.gms.internal.ads.zzgob
            public final /* synthetic */ Oo00oOo00o zza(Object obj) {
                return this.zza.zzb((zzdzl) obj);
            }
        }, this.zzb);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzgb)).booleanValue()) {
            oo00oOo00oZzj = zzgot.zzh(zzgot.zzi(oo00oOo00oZzj, ((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbci.zzgc)).intValue(), TimeUnit.SECONDS, this.zzd), TimeoutException.class, zzdye.zza, zzbzh.zzg);
        }
        zzfia.zzd(oo00oOo00oZzj, this.zzf, zzfhrVarZzn);
        zzgot.zzq(oo00oOo00oZzj, new zzdyd(this), zzbzh.zzg);
        return oo00oOo00oZzj;
    }

    public final /* synthetic */ Oo00oOo00o zzb(zzdzl zzdzlVar) {
        return zzgot.zza(new zzfcu(new zzfcr(this.zzc), zzfct.zza(new InputStreamReader(zzdzlVar.zza()), zzdzlVar.zzb().zzm)));
    }

    public final /* synthetic */ zzebk zzc() {
        return this.zze;
    }
}
