package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import com.google.common.util.concurrent.Oo00oOo00o;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.thinkup.expressad.om.o.m;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes5.dex */
public final class zzgbe implements zzfqb {
    private final Context zza;
    private final zzgcx zzb;
    private final String zzc;
    private final long zzd;
    private final long zze;

    public zzgbe(Context context, zzfui zzfuiVar, zzgcx zzgcxVar) {
        this.zza = context;
        this.zzc = zzfuiVar.zzb();
        this.zzd = zzfuiVar.zzj();
        this.zze = zzfuiVar.zzk();
        this.zzb = zzgcxVar;
    }

    public final void zza(Map map) {
        Oo00oOo00o oo00oOo00o;
        zzast zzastVar;
        map.put("v", this.zzc);
        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, new Throwable());
        try {
            oo00oOo00o = (Oo00oOo00o) map.get("gs");
        } catch (ClassCastException | InterruptedException | ExecutionException | TimeoutException unused) {
        }
        String strZzb = (oo00oOo00o == null || (Build.VERSION.SDK_INT >= 31 && !oo00oOo00o.isDone()) || (zzastVar = (zzast) oo00oOo00o.get(this.zzd, TimeUnit.MILLISECONDS)) == null || zzastVar.zzb().length() <= 1) ? ExifInterface.LONGITUDE_EAST : zzastVar.zzb();
        if (strZzb.equals(ExifInterface.LONGITUDE_EAST)) {
            try {
                Oo00oOo00o oo00oOo00o2 = (Oo00oOo00o) map.get(m.no0o);
                if (oo00oOo00o2 != null) {
                    String str = (String) oo00oOo00o2.get(this.zze, TimeUnit.MILLISECONDS);
                    if (!zzghs.zzc(str)) {
                        strZzb = str;
                    }
                }
            } catch (ClassCastException | InterruptedException | ExecutionException | TimeoutException unused2) {
            }
        }
        map.put("int", strZzb);
    }

    @Override // com.google.android.gms.internal.ads.zzfqb
    public final Map zzb() {
        Map mapZzb = this.zzb.zzb();
        zza(mapZzb);
        return mapZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzfqb
    public final Map zzc() {
        Map mapZzc = this.zzb.zzc(this.zza, null);
        zza(mapZzc);
        return mapZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfqb
    public final Map zzd() {
        Map mapZzd = this.zzb.zzd();
        zza(mapZzd);
        return mapZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzfqb
    public final Map zze() {
        HashMap map = new HashMap();
        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, new Throwable());
        return map;
    }
}
