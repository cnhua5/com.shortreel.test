package com.google.android.gms.internal.common;

/* loaded from: classes5.dex */
final class zzag extends zzab {
    private final zzaj zza;

    public zzag(zzaj zzajVar, int i) {
        super(zzajVar.size(), i);
        this.zza = zzajVar;
    }

    @Override // com.google.android.gms.internal.common.zzab
    public final Object zza(int i) {
        return this.zza.get(i);
    }
}
