package com.google.android.gms.internal.ads;

/* loaded from: classes5.dex */
public final class zzhcx extends zzhih implements zzhjt {
    private static final zzhcx zzb;
    private static volatile zzhka zzc;
    private int zza;

    static {
        zzhcx zzhcxVar = new zzhcx();
        zzb = zzhcxVar;
        zzhih.zzbu(zzhcx.class, zzhcxVar);
    }

    private zzhcx() {
    }

    public static zzhcw zzb() {
        return (zzhcw) zzb.zzbn();
    }

    public static zzhcx zzc() {
        return zzb;
    }

    public final int zza() {
        return this.zza;
    }

    public final /* synthetic */ void zzd(int i) {
        this.zza = i;
    }

    @Override // com.google.android.gms.internal.ads.zzhih
    public final Object zzdh(zzhig zzhigVar, Object obj, Object obj2) {
        zzhka zzhicVar;
        int iOrdinal = zzhigVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhih.zzbv(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zza"});
        }
        if (iOrdinal == 3) {
            return new zzhcx();
        }
        if (iOrdinal == 4) {
            return new zzhcw(null);
        }
        if (iOrdinal == 5) {
            return zzb;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhka zzhkaVar = zzc;
        if (zzhkaVar != null) {
            return zzhkaVar;
        }
        synchronized (zzhcx.class) {
            try {
                zzhicVar = zzc;
                if (zzhicVar == null) {
                    zzhicVar = new zzhic(zzb);
                    zzc = zzhicVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzhicVar;
    }
}
