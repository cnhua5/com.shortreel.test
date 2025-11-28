package com.google.android.gms.internal.ads;

@Deprecated
/* loaded from: classes5.dex */
public final class zzhno extends zzhih implements zzhjt {
    private static final zzhno zze;
    private static volatile zzhka zzf;
    private int zza;
    private int zzb;
    private zzhnn zzc;
    private zzhnn zzd;

    static {
        zzhno zzhnoVar = new zzhno();
        zze = zzhnoVar;
        zzhih.zzbu(zzhno.class, zzhnoVar);
    }

    private zzhno() {
    }

    @Override // com.google.android.gms.internal.ads.zzhih
    public final Object zzdh(zzhig zzhigVar, Object obj, Object obj2) {
        zzhka zzhicVar;
        int iOrdinal = zzhigVar.ordinal();
        if (iOrdinal == 0) {
            return (byte) 1;
        }
        if (iOrdinal == 2) {
            return zzhih.zzbv(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zza", "zzb", zzhnl.zza, "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzhno();
        }
        if (iOrdinal == 4) {
            return new zzhnk(null);
        }
        if (iOrdinal == 5) {
            return zze;
        }
        if (iOrdinal != 6) {
            throw null;
        }
        zzhka zzhkaVar = zzf;
        if (zzhkaVar != null) {
            return zzhkaVar;
        }
        synchronized (zzhno.class) {
            try {
                zzhicVar = zzf;
                if (zzhicVar == null) {
                    zzhicVar = new zzhic(zze);
                    zzf = zzhicVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzhicVar;
    }
}
