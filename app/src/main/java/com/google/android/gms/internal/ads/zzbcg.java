package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.ConditionVariable;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class zzbcg implements SharedPreferences.OnSharedPreferenceChangeListener {
    private Context zzg;
    private final Object zzb = new Object();
    private final ConditionVariable zzc = new ConditionVariable();
    private volatile boolean zzd = false;

    @VisibleForTesting
    volatile boolean zza = false;

    @Nullable
    private SharedPreferences zze = null;
    private Bundle zzf = new Bundle();
    private JSONObject zzh = new JSONObject();
    private boolean zzi = false;
    private boolean zzj = false;

    private final void zzg(final SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            try {
                this.zzh = new JSONObject((String) zzbck.zza(new zzght() { // from class: com.google.android.gms.internal.ads.zzbcd
                    @Override // com.google.android.gms.internal.ads.zzght
                    public final /* synthetic */ Object zza() {
                        return sharedPreferences.getString("flag_configuration", JsonUtils.EMPTY_JSON);
                    }
                }));
            } catch (JSONException unused) {
            }
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            zzg(sharedPreferences);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x00a9 A[Catch: all -> 0x0058, TRY_ENTER, TryCatch #0 {all -> 0x0058, blocks: (B:119:0x0046, B:122:0x0050, B:128:0x005d, B:131:0x0068, B:132:0x0070, B:134:0x0076, B:136:0x0086, B:138:0x009b, B:143:0x00a9, B:145:0x00ad, B:147:0x00bd, B:149:0x00d2, B:152:0x00db, B:162:0x011a, B:166:0x0123, B:168:0x0130, B:170:0x013e, B:171:0x0147, B:173:0x0155, B:175:0x0159, B:176:0x015c, B:155:0x00ec, B:157:0x00fa, B:159:0x0102, B:160:0x010d), top: B:186:0x0046, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00db A[Catch: all -> 0x0058, TRY_ENTER, TryCatch #0 {all -> 0x0058, blocks: (B:119:0x0046, B:122:0x0050, B:128:0x005d, B:131:0x0068, B:132:0x0070, B:134:0x0076, B:136:0x0086, B:138:0x009b, B:143:0x00a9, B:145:0x00ad, B:147:0x00bd, B:149:0x00d2, B:152:0x00db, B:162:0x011a, B:166:0x0123, B:168:0x0130, B:170:0x013e, B:171:0x0147, B:173:0x0155, B:175:0x0159, B:176:0x015c, B:155:0x00ec, B:157:0x00fa, B:159:0x0102, B:160:0x010d), top: B:186:0x0046, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x011e A[Catch: all -> 0x000f, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x000f, blocks: (B:104:0x0009, B:106:0x000d, B:110:0x0012, B:112:0x0017, B:113:0x0019, B:115:0x002b, B:116:0x002f, B:117:0x0031, B:139:0x009f, B:140:0x00a3, B:141:0x00a6, B:150:0x00d6, B:164:0x011e, B:177:0x0163, B:178:0x016a, B:180:0x016c, B:181:0x0173, B:119:0x0046, B:122:0x0050, B:128:0x005d, B:131:0x0068, B:132:0x0070, B:134:0x0076, B:136:0x0086, B:138:0x009b, B:143:0x00a9, B:145:0x00ad, B:147:0x00bd, B:149:0x00d2, B:152:0x00db, B:162:0x011a, B:166:0x0123, B:168:0x0130, B:170:0x013e, B:171:0x0147, B:173:0x0155, B:175:0x0159, B:176:0x015c, B:155:0x00ec, B:157:0x00fa, B:159:0x0102, B:160:0x010d), top: B:191:0x0009, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0123 A[Catch: all -> 0x0058, TRY_ENTER, TryCatch #0 {all -> 0x0058, blocks: (B:119:0x0046, B:122:0x0050, B:128:0x005d, B:131:0x0068, B:132:0x0070, B:134:0x0076, B:136:0x0086, B:138:0x009b, B:143:0x00a9, B:145:0x00ad, B:147:0x00bd, B:149:0x00d2, B:152:0x00db, B:162:0x011a, B:166:0x0123, B:168:0x0130, B:170:0x013e, B:171:0x0147, B:173:0x0155, B:175:0x0159, B:176:0x015c, B:155:0x00ec, B:157:0x00fa, B:159:0x0102, B:160:0x010d), top: B:186:0x0046, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzbcg.zza(android.content.Context):void");
    }

    public final boolean zzb() {
        return this.zzi;
    }

    public final boolean zzc() {
        return this.zzj;
    }

    public final Object zzd(final zzbbz zzbbzVar) {
        if (!this.zzc.block(5000L)) {
            synchronized (this.zzb) {
                try {
                    if (!this.zza) {
                        throw new IllegalStateException("Flags.initialize() was not called!");
                    }
                } finally {
                }
            }
        }
        if (!this.zzd || this.zze == null || this.zzj) {
            synchronized (this.zzb) {
                if (this.zzd && this.zze != null && !this.zzj) {
                }
                return zzbbzVar.zzf();
            }
        }
        if (zzbbzVar.zzm() != 2) {
            return (zzbbzVar.zzm() == 1 && this.zzh.has(zzbbzVar.zze())) ? zzbbzVar.zzc(this.zzh) : zzbck.zza(new zzght() { // from class: com.google.android.gms.internal.ads.zzbcf
                @Override // com.google.android.gms.internal.ads.zzght
                public final /* synthetic */ Object zza() {
                    return this.zza.zzf(zzbbzVar);
                }
            });
        }
        Bundle bundle = this.zzf;
        return bundle == null ? zzbbzVar.zzf() : zzbbzVar.zza(bundle);
    }

    public final Object zze(zzbbz zzbbzVar) {
        return (this.zzd || this.zza) ? zzd(zzbbzVar) : zzbbzVar.zzf();
    }

    public final /* synthetic */ Object zzf(zzbbz zzbbzVar) {
        return zzbbzVar.zzd(this.zze);
    }
}
