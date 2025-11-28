package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.thinkup.core.common.n.mo;
import java.util.Map;

/* loaded from: classes5.dex */
public final class zzdnk implements zzbjl {

    @Nullable
    private final zzbha zza;
    private final zzdnx zzb;
    private final zzhpr zzc;

    public zzdnk(zzdje zzdjeVar, zzdiu zzdiuVar, zzdnx zzdnxVar, zzhpr zzhprVar) {
        this.zza = zzdjeVar.zzg(zzdiuVar.zzS());
        this.zzb = zzdnxVar;
        this.zzc = zzhprVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjl
    public final void zza(Object obj, Map map) {
        String str = (String) map.get("asset");
        try {
            this.zza.zze((zzbgq) this.zzc.zzb(), str);
        } catch (RemoteException e) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40);
            sb.append("Failed to call onCustomClick for asset ");
            sb.append(str);
            sb.append(mo.on0);
            String string = sb.toString();
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj(string, e);
        }
    }

    public final void zzb() {
        if (this.zza == null) {
            return;
        }
        this.zzb.zzd("/nativeAdCustomClick", this);
    }
}
