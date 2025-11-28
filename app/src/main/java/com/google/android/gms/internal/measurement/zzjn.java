package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.base.InterfaceC5165OOoOOOoO;

/* loaded from: classes5.dex */
final class zzjn extends zzkh {
    private final Context zza;
    private final InterfaceC5165OOoOOOoO zzb;

    public zzjn(Context context, InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO) {
        this.zza = context;
        this.zzb = interfaceC5165OOoOOOoO;
    }

    public final boolean equals(Object obj) {
        InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzkh) {
            zzkh zzkhVar = (zzkh) obj;
            if (this.zza.equals(zzkhVar.zza()) && ((interfaceC5165OOoOOOoO = this.zzb) != null ? interfaceC5165OOoOOOoO.equals(zzkhVar.zzb()) : zzkhVar.zzb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        InterfaceC5165OOoOOOoO interfaceC5165OOoOOOoO = this.zzb;
        return (iHashCode * 1000003) ^ (interfaceC5165OOoOOOoO == null ? 0 : interfaceC5165OOoOOOoO.hashCode());
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder(length + 45 + strValueOf.length() + 1);
        sb.append("FlagsContext{context=");
        sb.append(string);
        sb.append(", hermeticFileOverrides=");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.zzkh
    public final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzkh
    public final InterfaceC5165OOoOOOoO zzb() {
        return this.zzb;
    }
}
