package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.google.common.util.concurrent.Oo00oOo00o;

/* loaded from: classes5.dex */
final class zzepa {
    public final Oo00oOo00o zza;
    private final long zzb;
    private final Clock zzc;

    public zzepa(Oo00oOo00o oo00oOo00o, long j, Clock clock) {
        this.zza = oo00oOo00o;
        this.zzc = clock;
        this.zzb = clock.elapsedRealtime() + j;
    }

    public final boolean zza() {
        return this.zzb < this.zzc.elapsedRealtime();
    }
}
