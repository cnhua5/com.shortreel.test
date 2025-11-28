package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;

/* loaded from: classes5.dex */
final class zzgnj extends zzgnl {
    public zzgnj(Oo00oOo00o oo00oOo00o, Class cls, zzgob zzgobVar) {
        super(oo00oOo00o, cls, zzgobVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgnl
    public final /* synthetic */ void zze(Object obj) {
        zzk((Oo00oOo00o) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgnl
    public final /* bridge */ /* synthetic */ Object zzf(Object obj, Throwable th) throws Exception {
        zzgob zzgobVar = (zzgob) obj;
        Oo00oOo00o oo00oOo00oZza = zzgobVar.zza(th);
        zzghc.zzl(oo00oOo00oZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgobVar);
        return oo00oOo00oZza;
    }
}
