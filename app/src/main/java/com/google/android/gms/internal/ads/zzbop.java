package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.Oo00oOo00o;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class zzbop implements zzgob {
    private final String zza = "google.afma.activeView.handleUpdate";
    private final Oo00oOo00o zzb;

    public zzbop(Oo00oOo00o oo00oOo00o, String str, zzbnw zzbnwVar, zzbnv zzbnvVar) {
        this.zzb = oo00oOo00o;
    }

    @Override // com.google.android.gms.internal.ads.zzgob
    public final Oo00oOo00o zza(Object obj) throws Exception {
        return zzb(obj);
    }

    public final Oo00oOo00o zzb(final Object obj) {
        return zzgot.zzj(this.zzb, new zzgob() { // from class: com.google.android.gms.internal.ads.zzboo
            @Override // com.google.android.gms.internal.ads.zzgob
            public final /* synthetic */ Oo00oOo00o zza(Object obj2) {
                return this.zza.zzc(obj, (zzbnq) obj2);
            }
        }, zzbzh.zzg);
    }

    public final /* synthetic */ Oo00oOo00o zzc(Object obj, zzbnq zzbnqVar) throws JSONException {
        zzbzm zzbzmVar = new zzbzm();
        com.google.android.gms.ads.internal.zzt.zzc();
        String string = UUID.randomUUID().toString();
        zzbjk.zzo.zzb(string, new zzbon(this, zzbzmVar));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", string);
        jSONObject.put("args", (JSONObject) obj);
        zzbnqVar.zzb(this.zza, jSONObject);
        return zzbzmVar;
    }
}
