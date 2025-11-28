package com.google.android.gms.internal.measurement;

import com.google.common.base.InterfaceC5165OOoOOOoO;
import com.google.common.base.Oo00oOo00o;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* loaded from: classes5.dex */
public final class zzrb implements InterfaceC5165OOoOOOoO {
    private static final zzrb zza = new zzrb();
    private final InterfaceC5165OOoOOOoO zzb = Oo00oOo00o.m10726oOooooOooo(new zzrd());

    @SideEffectFree
    public static boolean zza() {
        zza.get().zza();
        return true;
    }

    @SideEffectFree
    public static boolean zzb() {
        return zza.get().zzb();
    }

    @Override // com.google.common.base.InterfaceC5165OOoOOOoO
    /* renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzrc get() {
        return (zzrc) this.zzb.get();
    }
}
