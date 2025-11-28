package com.google.android.gms.internal.ads;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.kuaishou.weapon.p0.t;
import com.thinkup.core.api.TUAdConst;
import com.thinkup.expressad.om.o.m;

/* loaded from: classes5.dex */
public final class zzcns {
    private final zzdsm zza;
    private final zzfcu zzb;

    public zzcns(zzdsm zzdsmVar, zzfcu zzfcuVar) {
        this.zza = zzdsmVar;
        this.zzb = zzfcuVar;
    }

    public final void zza(long j, int i) {
        zzdsl zzdslVarZza = this.zza.zza();
        zzdslVarZza.zza(this.zzb.zzb.zzb);
        zzdslVarZza.zzc("action", "ad_closed");
        zzdslVarZza.zzc("show_time", String.valueOf(j));
        zzdslVarZza.zzc(TUAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, "app_open_ad");
        int i2 = i - 1;
        zzdslVarZza.zzc("acr", i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? t.i : "ac" : "cb" : m.m0 : "bb" : CmcdData.STREAMING_FORMAT_HLS);
        zzdslVarZza.zzd();
    }
}
