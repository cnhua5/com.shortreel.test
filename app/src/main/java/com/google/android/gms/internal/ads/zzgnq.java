package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;

/* loaded from: classes5.dex */
final class zzgnq extends zzgns {
    public zzgnq(Oo00oOo00o oo00oOo00o, zzgob zzgobVar) {
        super(oo00oOo00o, zzgobVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgns
    public final /* synthetic */ void zze(Object obj) {
        zzk((Oo00oOo00o) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgns
    public final /* bridge */ /* synthetic */ Object zzf(Object obj, Object obj2) throws Exception {
        zzgob zzgobVar = (zzgob) obj;
        Oo00oOo00o oo00oOo00oZza = zzgobVar.zza(obj2);
        zzghc.zzl(oo00oOo00oZza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzgobVar);
        return oo00oOo00oZza;
    }
}
