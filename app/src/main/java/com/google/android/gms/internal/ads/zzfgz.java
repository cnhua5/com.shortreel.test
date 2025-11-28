package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: classes5.dex */
public abstract class zzfgz {
    private static final Oo00oOo00o zza = zzgot.zza(null);
    private final zzgpd zzb;
    private final ScheduledExecutorService zzc;
    private final zzfha zzd;

    public zzfgz(zzgpd zzgpdVar, ScheduledExecutorService scheduledExecutorService, zzfha zzfhaVar) {
        this.zzb = zzgpdVar;
        this.zzc = scheduledExecutorService;
        this.zzd = zzfhaVar;
    }

    public final zzfgy zza(Object obj, Oo00oOo00o oo00oOo00o) {
        return new zzfgy(this, obj, null, oo00oOo00o, Collections.singletonList(oo00oOo00o), oo00oOo00o, null);
    }

    public final zzfgq zzb(Object obj, Oo00oOo00o... oo00oOo00oArr) {
        return new zzfgq(this, obj, Arrays.asList(oo00oOo00oArr), null);
    }

    public abstract String zzc(Object obj);

    public final /* synthetic */ zzgpd zze() {
        return this.zzb;
    }

    public final /* synthetic */ ScheduledExecutorService zzf() {
        return this.zzc;
    }

    public final /* synthetic */ zzfha zzg() {
        return this.zzd;
    }
}
