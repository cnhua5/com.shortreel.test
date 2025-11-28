package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.Objects;

/* loaded from: classes5.dex */
final class zzbwv implements zzgoq {
    final /* synthetic */ Oo00oOo00o zza;

    public zzbwv(zzbxa zzbxaVar, Oo00oOo00o oo00oOo00o) {
        this.zza = oo00oOo00o;
        Objects.requireNonNull(zzbxaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgoq
    public final void zza(Throwable th) {
        zzbxa.zzc.remove(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgoq
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzbxa.zzc.remove(this.zza);
    }
}
