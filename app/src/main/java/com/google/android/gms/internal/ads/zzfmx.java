package com.google.android.gms.internal.ads;

import android.os.Build;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.thinkup.expressad.videocommon.oo.m;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class zzfmx {
    private final String zza;
    private zzfnz zzb;
    private long zzc;
    private int zzd;

    public zzfmx(String str) {
        zzp();
        this.zza = str;
        this.zzb = new zzfnz(null);
    }

    public void zza() {
    }

    public void zzb() {
        this.zzb.clear();
    }

    public final void zzc(WebView webView) {
        this.zzb = new zzfnz(webView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView zzd() {
        return (WebView) this.zzb.get();
    }

    public final boolean zze() {
        return this.zzb.get() != 0;
    }

    public final void zzf(boolean z) {
        if (zze()) {
            zzfmo.zza().zzf(zzd(), this.zza, true != z ? "backgrounded" : "foregrounded");
        }
    }

    public final void zzg(boolean z) {
        if (zze()) {
            zzfmo.zza().zzg(zzd(), this.zza, true != z ? "unlocked" : "locked");
        }
    }

    public final void zzh(String str, long j) {
        if (j >= this.zzc) {
            this.zzd = 2;
            zzfmo.zza().zze(zzd(), this.zza, str);
        }
    }

    public final void zzi(String str, long j) {
        if (j < this.zzc || this.zzd == 3) {
            return;
        }
        this.zzd = 3;
        zzfmo.zza().zze(zzd(), this.zza, str);
    }

    public final void zzj(zzflk zzflkVar) {
        zzfmo.zza().zzb(zzd(), this.zza, zzflkVar.zzb());
    }

    public void zzk(zzfln zzflnVar, zzfll zzfllVar) {
        zzl(zzflnVar, zzfllVar, null);
    }

    public final void zzl(zzfln zzflnVar, zzfll zzfllVar, JSONObject jSONObject) {
        String strZzh = zzflnVar.zzh();
        JSONObject jSONObject2 = new JSONObject();
        zzfnd.zzc(jSONObject2, "environment", "app");
        zzfnd.zzc(jSONObject2, "adSessionType", zzfllVar.zzi());
        JSONObject jSONObject3 = new JSONObject();
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 2 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("; ");
        sb.append(str2);
        zzfnd.zzc(jSONObject3, "deviceType", sb.toString());
        zzfnd.zzc(jSONObject3, KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_OSAPIVERSION, Integer.toString(Build.VERSION.SDK_INT));
        zzfnd.zzc(jSONObject3, "os", "Android");
        zzfnd.zzc(jSONObject2, "deviceInfo", jSONObject3);
        zzfnd.zzc(jSONObject2, "deviceCategory", zzfnc.zzb().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        zzfnd.zzc(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject4 = new JSONObject();
        zzfnd.zzc(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, zzfllVar.zzc().zzb());
        zzfnd.zzc(jSONObject4, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, zzfllVar.zzc().zzc());
        zzfnd.zzc(jSONObject2, "omidNativeInfo", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        zzfnd.zzc(jSONObject5, "libraryVersion", "1.5.2-google_20241009");
        zzfnd.zzc(jSONObject5, m.ooo, zzfmm.zza().zzb().getApplicationContext().getPackageName());
        zzfnd.zzc(jSONObject2, "app", jSONObject5);
        if (zzfllVar.zzg() != null) {
            zzfnd.zzc(jSONObject2, "contentUrl", zzfllVar.zzg());
        }
        if (zzfllVar.zzh() != null) {
            zzfnd.zzc(jSONObject2, "customReferenceData", zzfllVar.zzh());
        }
        JSONObject jSONObject6 = new JSONObject();
        Iterator it = zzfllVar.zzd().iterator();
        if (it.hasNext()) {
            throw null;
        }
        zzfmo.zza().zzc(zzd(), strZzh, jSONObject2, jSONObject6, jSONObject);
    }

    public final void zzm() {
        zzfmo.zza().zzd(zzd(), this.zza);
    }

    public final void zzn(@NonNull Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        zzfnd.zzc(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        zzfmo.zza().zzi(zzd(), jSONObject);
    }

    public final void zzo(float f) {
        zzfmo.zza().zzh(zzd(), this.zza, f);
    }

    public final void zzp() {
        this.zzc = System.nanoTime();
        this.zzd = 1;
    }
}
