package com.google.android.gms.internal.ads;

/* loaded from: classes5.dex */
final class zzgxu extends zzgqs {
    private final String zza;
    private final zzhep zzb;

    public /* synthetic */ zzgxu(String str, zzhep zzhepVar, byte[] bArr) {
        this.zza = str;
        this.zzb = zzhepVar;
    }

    public final String toString() {
        String str = this.zza;
        int iOrdinal = this.zzb.ordinal();
        return String.format("(typeUrl=%s, outputPrefixType=%s)", str, iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? "UNKNOWN" : "CRUNCHY" : "RAW" : "LEGACY" : "TINK");
    }

    @Override // com.google.android.gms.internal.ads.zzgqs
    public final boolean zza() {
        return this.zzb != zzhep.RAW;
    }
}
