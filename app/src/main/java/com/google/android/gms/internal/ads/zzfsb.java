package com.google.android.gms.internal.ads;

import java.util.Map;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes5.dex */
public final class zzfsb {

    @NotNull
    private final zzfrx zza;

    @PublishedApi
    public final /* synthetic */ zzfrz zza() {
        zzhih zzhihVarZzbu = this.zza.zzbu();
        Intrinsics.checkNotNullExpressionValue(zzhihVarZzbu, "build(...)");
        return (zzfrz) zzhihVarZzbu;
    }

    @JvmName(name = "getQueryIdToAdQualityDataMapMap")
    public final /* synthetic */ zzhll zzb() {
        Map mapZzb = this.zza.zzb();
        Intrinsics.checkNotNullExpressionValue(mapZzb, "getQueryIdToAdQualityDataMapMap(...)");
        return new zzhll(mapZzb);
    }

    @JvmName(name = "putQueryIdToAdQualityDataMap")
    public final void zzc(@NotNull zzhll zzhllVar, @NotNull String key, @NotNull zzfrv value) {
        Intrinsics.checkNotNullParameter(zzhllVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.zza.zzc(key, value);
    }

    @JvmName(name = "removeQueryIdToAdQualityDataMap")
    public final /* synthetic */ void zzd(zzhll zzhllVar, String key) {
        Intrinsics.checkNotNullParameter(zzhllVar, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        this.zza.zza(key);
    }
}
