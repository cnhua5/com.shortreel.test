package com.bytedance.sdk.openadsdk.ud.fxn.fxn;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.webkit.ProxyConfig;
import com.bytedance.sdk.component.tw.tw;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.ckl;
import com.bytedance.sdk.openadsdk.core.jq;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.model.rlu;
import com.bytedance.sdk.openadsdk.core.model.zn;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.yws;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.iwp;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class rb implements bh {
    public static Boolean fxn;
    protected int gff;
    private final WeakReference<Context> hm;
    protected String kg;

    public rb(Context context, String str) {
        this.hm = new WeakReference<>(context);
        this.kg = str;
        "====tag===".concat(String.valueOf(str));
        if (rmu.fxn() == null) {
            rmu.kg(context);
        }
    }

    private static boolean kg() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh
    public void fxn(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh
    public void gff(jz jzVar) {
        if (fxn() == null || jzVar == null) {
            return;
        }
        if (kg(jzVar)) {
            jzVar.rb(true);
            com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
            return;
        }
        if (fxn(jzVar)) {
            jzVar.rb(true);
            com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
            return;
        }
        if (fxn(jzVar, false)) {
            com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
            return;
        }
        if (hm(jzVar)) {
            jzVar.rb(true);
            com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
        } else {
            if (jzVar.bz() != null || jzVar.rhk() == null) {
                return;
            }
            yws.fxn(fxn(), jzVar.rhk(), jzVar, qhf.fxn(this.kg), this.kg, true);
            jzVar.rb(true);
            com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh
    public boolean hm(jz jzVar) {
        com.bytedance.sdk.openadsdk.core.model.bh bhVarBz;
        if (jzVar == null || (bhVarBz = jzVar.bz()) == null) {
            return false;
        }
        return fxn(fxn(), jzVar, bhVarBz.fxn(), bhVarBz.gff());
    }

    public static boolean fxn(Context context, String str, String str2, String str3, jz jzVar) {
        if (!TextUtils.isEmpty(str3) && str3.contains("_landingpage")) {
            str3 = str3.replace("_landingpage", "");
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                context.startActivity(intent);
                com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, str3, "store_open", (JSONObject) null);
                com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
                return true;
            } catch (Throwable unused) {
            }
        }
        if (context != null && str2 != null && !TextUtils.isEmpty(str2)) {
            try {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                Uri uri = Uri.parse("market://details?id=".concat(str2));
                intent2.setData(uri);
                Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intent2, 65536).iterator();
                while (it.hasNext()) {
                    if (it.next().activityInfo.packageName.equals("com.android.vending") && context.getPackageManager().getLaunchIntentForPackage("com.android.vending") != null) {
                        Intent intent3 = new Intent("android.intent.action.VIEW");
                        intent3.setData(uri);
                        intent3.setPackage("com.android.vending");
                        if (!(context instanceof Activity)) {
                            intent3.setFlags(268435456);
                        }
                        context.startActivity(intent3);
                        com.bytedance.sdk.openadsdk.hm.gff.kg(jzVar, str3, "store_open", (JSONObject) null);
                        com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                ApmHelper.reportCustomError("gotoGooglePlayByPackageNameAndUrl error", "gotoGooglePlay", th);
            }
        }
        return false;
    }

    public boolean kg(jz jzVar) {
        com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, this.kg, 1, null);
        rlu rluVarVd = jzVar.vd();
        if (rluVarVd == null) {
            com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, this.kg, -1, null);
            return false;
        }
        HashMap map = new HashMap();
        fxn(jzVar, map);
        if (gff.fxn(fxn(), rluVarVd.fxn(), jzVar, qhf.kg(jzVar), map, true)) {
            return true;
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, this.kg, "open_fallback_url", map);
        return false;
    }

    public static boolean kg(jz jzVar, Context context, boolean z) {
        String strGff;
        IPMiBroadcastReceiver iPMiBroadcastReceiverFxn;
        if (jzVar != null && context != null) {
            try {
                zn znVarAe = jzVar.ae();
                if (znVarAe != null && !TextUtils.isEmpty(znVarAe.jq())) {
                    if (znVarAe.tw() && fxn(jzVar, context, z)) {
                        return true;
                    }
                    if (znVarAe.sg()) {
                        if (jzVar.zu() == 1) {
                            strGff = znVarAe.fxn();
                        } else {
                            strGff = (jzVar.bz() == null || TextUtils.isEmpty(jzVar.bz().gff())) ? null : jzVar.bz().gff();
                        }
                        if (!TextUtils.isEmpty(strGff) && (iPMiBroadcastReceiverFxn = IPMiBroadcastReceiver.fxn(context)) != null) {
                            iPMiBroadcastReceiverFxn.fxn(strGff, jzVar);
                        }
                    }
                    final boolean zFxn = gff.fxn(context, znVarAe.jq(), jzVar, qhf.kg(jzVar), fxn(jzVar, z, znVarAe), true);
                    com.bytedance.sdk.openadsdk.utils.yws.kg(new tw("task_oem_store") { // from class: com.bytedance.sdk.openadsdk.ud.fxn.fxn.rb.3
                        @Override // java.lang.Runnable
                        public void run() throws JSONException {
                            if (zFxn) {
                                jq.fxn("oem_store", "1");
                            } else {
                                jq.fxn("oem_store", PerfUtils.RANDOM_ID);
                            }
                        }
                    });
                    return zFxn;
                }
            } catch (Throwable th) {
                dx.gff("GPDownLoader", th.getMessage());
            }
        }
        return false;
    }

    public static boolean fxn(jz jzVar, String str, Context context, String str2, Map<String, Object> map) {
        Intent intentFxn;
        if (jzVar != null && jzVar.wb() == 0) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(str) || (intentFxn = qhf.fxn(context, str)) == null) {
                return false;
            }
            intentFxn.putExtra("START_ONLY_FOR_ANDROID", true);
            if (!(context instanceof Activity)) {
                intentFxn.addFlags(268435456);
            }
            context.startActivity(intentFxn);
            if (map == null) {
                map = new HashMap<>();
            }
            if (jzVar != null && jzVar.bc() == 0) {
                map.put("auto_click", Boolean.valueOf(!jzVar.ckl()));
            }
            map.put("can_query_install", Integer.valueOf(kg() ? 1 : 0));
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh
    public void fxn(int i) {
        this.gff = i;
    }

    public boolean fxn(Context context, jz jzVar, String str, String str2) {
        return fxn(context, str, str2, this.kg, jzVar);
    }

    public Context fxn() {
        WeakReference<Context> weakReference = this.hm;
        return (weakReference == null || weakReference.get() == null) ? rmu.fxn() : this.hm.get();
    }

    private void fxn(jz jzVar, Map<String, Object> map) {
        if (jzVar != null && jzVar.bc() == 0) {
            map.put("auto_click", Boolean.valueOf(!jzVar.ckl()));
        }
        if (jzVar != null && jzVar.bc() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(this.gff >= 11));
        }
        map.put("can_query_install", Integer.valueOf(kg() ? 1 : 0));
    }

    @Override // com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh
    public boolean fxn(jz jzVar) {
        com.bytedance.sdk.openadsdk.core.model.bh bhVarBz;
        if (jzVar == null || (bhVarBz = jzVar.bz()) == null || jzVar.wb() == 0) {
            return false;
        }
        String strGff = bhVarBz.gff();
        if (TextUtils.isEmpty(strGff)) {
            return false;
        }
        return fxn(jzVar, strGff, fxn(), this.kg, new HashMap());
    }

    public boolean fxn(jz jzVar, boolean z) {
        return kg(jzVar, fxn(), z);
    }

    private static void fxn(final JSONObject jSONObject, jz jzVar, String str, final int i) {
        try {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), jzVar, str, "gp_mini_card_status", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.ud.fxn.fxn.rb.1
                @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                public JSONObject fxn() {
                    try {
                        jSONObject.put("status", i);
                    } catch (Throwable unused) {
                    }
                    return jSONObject;
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static boolean fxn(jz jzVar, Context context, boolean z) {
        if (jzVar != null && jzVar.ae() != null && jzVar.ae().tw() && !TextUtils.isEmpty(jzVar.ae().jq()) && context != null) {
            try {
                zn znVarAe = jzVar.ae();
                String strFxn = qhf.fxn(jzVar);
                final JSONObject jSONObjectHie = znVarAe.hie();
                jSONObjectHie.put("from_web", z ? 1 : 0);
                jSONObjectHie.put("is_w2a", jzVar.zu());
                com.bytedance.sdk.openadsdk.hm.gff.fxn(System.currentTimeMillis(), jzVar, strFxn, "gp_mini_card_status", new com.bytedance.sdk.openadsdk.ckl.gff.fxn() { // from class: com.bytedance.sdk.openadsdk.ud.fxn.fxn.rb.2
                    @Override // com.bytedance.sdk.openadsdk.ckl.gff.fxn, com.bytedance.sdk.openadsdk.ckl.gff.kg
                    public JSONObject fxn() {
                        try {
                            jSONObjectHie.put("status", 0);
                        } catch (Throwable unused) {
                        }
                        return jSONObjectHie;
                    }
                });
                Intent intentFxn = fxn(context, znVarAe);
                if (intentFxn == null) {
                    fxn(jSONObjectHie, jzVar, strFxn, -2);
                    return false;
                }
                if (context instanceof Activity) {
                    if (!iwp.fxn((Activity) context)) {
                        context = null;
                    }
                } else {
                    Activity activityKg = ckl.fxn().rb().kg();
                    if (activityKg != null && iwp.fxn(activityKg)) {
                        context = activityKg;
                    }
                }
                if (!(context instanceof Activity)) {
                    fxn(jSONObjectHie, jzVar, strFxn, -5);
                    return false;
                }
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && intentFxn.resolveActivity(packageManager) != null) {
                    try {
                        ((Activity) context).startActivityForResult(intentFxn, 0);
                        fxn(jSONObjectHie, jzVar, strFxn, 1);
                        return true;
                    } catch (Throwable unused) {
                        fxn(jSONObjectHie, jzVar, strFxn, -3);
                        return false;
                    }
                }
                fxn(jSONObjectHie, jzVar, strFxn, -4);
                return false;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return false;
    }

    private static Intent fxn(Context context, zn znVar) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            String strHm = znVar.hm();
            if (!TextUtils.isEmpty(strHm)) {
                intent.setPackage(strHm);
            } else {
                intent.setPackage("com.android.vending");
            }
            intent.setData(Uri.parse(znVar.jq()));
            boolean z = true;
            if (znVar.kg() != 1) {
                z = false;
            }
            intent.putExtra("overlay", z);
            if (TextUtils.isEmpty(znVar.gff())) {
                intent.putExtra("callerId", context.getPackageName());
            } else {
                intent.putExtra("callerId", znVar.gff());
            }
            znVar.fxn(intent);
            return intent;
        } catch (Throwable th) {
            th.getMessage();
            return null;
        }
    }

    @NonNull
    private static Map<String, Object> fxn(jz jzVar, boolean z, zn znVar) {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("oem_vendor_type", znVar.bh());
            jSONObject.put("from_web", z ? 1 : 0);
            jSONObject.put("is_w2a", jzVar.zu());
            map.put("pag_json_data", jSONObject.toString());
        } catch (Throwable unused) {
        }
        return map;
    }

    public static boolean fxn(String str, jz jzVar) {
        String queryParameter;
        if (str != null && !str.isEmpty()) {
            try {
                Uri uri = Uri.parse(str);
                String scheme = uri.getScheme();
                String host = uri.getHost();
                if ("market".equals(scheme) && "details".equals(host)) {
                    return true;
                }
                if ((!ProxyConfig.MATCH_HTTP.equals(scheme) && !"https".equals(scheme)) || (!"play.google.com".equals(host) && !"market.android.com".equals(host))) {
                    if ("market".equals(scheme) && "webstoreredirect".equals(host) && (queryParameter = uri.getQueryParameter(VideoThumbInfo.KEY_URI)) != null) {
                        return fxn(queryParameter, jzVar);
                    }
                }
                return true;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return false;
    }

    public static boolean fxn(jz jzVar, String str) {
        if (jzVar == null || jzVar.ae() == null) {
            return false;
        }
        String strRb = jzVar.ae().rb();
        if (TextUtils.isEmpty(strRb)) {
            return false;
        }
        return Pattern.compile(strRb).matcher(str).matches();
    }
}
