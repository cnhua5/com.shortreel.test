package com.google.android.gms.internal.ads;

import androidx.concurrent.futures.oOooOoOooO;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes5.dex */
final class zzgnx extends zzgnw {
    private static final AtomicReferenceFieldUpdater zza = AtomicReferenceFieldUpdater.newUpdater(zzgnz.class, Set.class, "seenExceptionsField");
    private static final AtomicIntegerFieldUpdater zzb = AtomicIntegerFieldUpdater.newUpdater(zzgnz.class, "remainingField");

    private zzgnx() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgnw
    public final void zza(zzgnz zzgnzVar, Set set, Set set2) {
        oOooOoOooO.m4791oOooOoOooO(zza, zzgnzVar, null, set2);
    }

    @Override // com.google.android.gms.internal.ads.zzgnw
    public final int zzb(zzgnz zzgnzVar) {
        return zzb.decrementAndGet(zzgnzVar);
    }

    public /* synthetic */ zzgnx(byte[] bArr) {
        super(null);
    }
}
