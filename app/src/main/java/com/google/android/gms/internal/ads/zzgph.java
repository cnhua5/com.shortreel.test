package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes5.dex */
final class zzgph extends zzgoo implements zzgpc {
    private final ScheduledFuture zza;

    public zzgph(Oo00oOo00o oo00oOo00o, ScheduledFuture scheduledFuture) {
        super(oo00oOo00o);
        this.zza = scheduledFuture;
    }

    @Override // com.google.android.gms.internal.ads.zzgon, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zCancel = zza().cancel(z);
        if (zCancel) {
            this.zza.cancel(z);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.zza.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.zza.getDelay(timeUnit);
    }
}
