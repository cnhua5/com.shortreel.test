package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.kg;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.hm.kg;
import com.bytedance.sdk.openadsdk.multipro.kg.fxn;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.thinkup.expressad.foundation.o0.on;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class yws {
    private static boolean fxn = false;

    /* renamed from: com.bytedance.sdk.openadsdk.core.yws$1 */
    public static class AnonymousClass1 implements kg.InterfaceC0169kg {
        final /* synthetic */ String kg;

        public AnonymousClass1(String str) {
            str = str;
        }

        @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
        public void fxn() throws JSONException {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, 3, (JSONObject) null);
        }

        @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
        public void fxn(Throwable th) throws JSONException {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, -2, (JSONObject) null);
        }
    }

    public static void fxn(boolean z) {
        fxn = z;
    }

    private static com.bytedance.sdk.openadsdk.ckl.fxn.kg fxn(int i, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        com.bytedance.sdk.openadsdk.ckl.fxn.kg kgVar = new com.bytedance.sdk.openadsdk.ckl.fxn.kg();
        kgVar.fxn(kg.fxn.fxn);
        kgVar.fxn(jzVar);
        kgVar.kg(com.bytedance.sdk.openadsdk.utils.qhf.fxn(jzVar));
        kgVar.fxn(i);
        kgVar.fxn(false);
        kgVar.kg(jzVar.lu());
        return kgVar;
    }

    public static boolean fxn(Context context, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i, @Nullable PAGNativeAd pAGNativeAd, @Nullable com.bytedance.sdk.openadsdk.core.hm.fxn fxnVar, String str, @Nullable com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh bhVar, boolean z, int i2) {
        String strFxn;
        com.bytedance.sdk.openadsdk.hm.gff.fxn(fxn(-1, jzVar));
        if (context != null && jzVar != null && i != -1) {
            com.bytedance.sdk.openadsdk.core.model.rlu rluVarVd = jzVar.vd();
            HashMap map = new HashMap();
            if (jzVar.bc() == 0) {
                map.put("dpl_probability_jump", Boolean.valueOf(i2 >= 11));
            }
            if (i2 != 0 && jzVar.ew()) {
                map.put("dsp_click_type", Integer.valueOf(i2));
            }
            if (rluVarVd != null && !TextUtils.isEmpty(rluVarVd.fxn())) {
                if (fxn(context, jzVar, i, str, z, map)) {
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(fxn(2, jzVar));
                    com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
                    return true;
                }
                if (rluVarVd.gff() != 2 || jzVar.pfi() == 5 || jzVar.pfi() == 15) {
                    if (rluVarVd.gff() == 1 && !TextUtils.isEmpty(rluVarVd.kg())) {
                        strFxn = rluVarVd.kg();
                    } else {
                        strFxn = fxn(jzVar);
                    }
                } else if (bhVar != null) {
                    if (!bhVar.fxn(jzVar)) {
                        if (bhVar.hm(jzVar)) {
                            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, "open_fallback_url", map);
                            com.bytedance.sdk.openadsdk.hm.gff.fxn(fxn(3, jzVar));
                            com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
                            return true;
                        }
                        strFxn = fxn(rluVarVd, jzVar);
                        com.bytedance.sdk.openadsdk.hm.gff.fxn(fxn(3, jzVar));
                    } else {
                        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, "open_fallback_url", map);
                        com.bytedance.sdk.openadsdk.hm.gff.fxn(fxn(3, jzVar));
                        com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
                        return true;
                    }
                } else {
                    strFxn = fxn(rluVarVd, jzVar);
                }
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, "open_fallback_url", map);
            } else {
                strFxn = fxn(jzVar);
            }
            String str2 = strFxn;
            if (jzVar.bc() == 0 && !TextUtils.isEmpty(str2) && str2.contains("play.google.com/store")) {
                String strSubstring = str2.substring(str2.indexOf("?id=") + 4);
                com.bytedance.sdk.openadsdk.hm.gff.fxn(fxn(4, jzVar));
                boolean zFxn = com.bytedance.sdk.openadsdk.ud.fxn.fxn.hm.fxn(context, str2, strSubstring, str, jzVar);
                if (zFxn) {
                    com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
                }
                return zFxn;
            }
            boolean zFxn2 = fxn(context, jzVar, i, pAGNativeAd, fxnVar, str, z, str2);
            if (zFxn2) {
                com.bytedance.sdk.openadsdk.utils.rb.fxn(jzVar);
            }
            return zFxn2;
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(fxn(1, jzVar));
        return false;
    }

    private static String fxn(com.bytedance.sdk.openadsdk.core.model.rlu rluVar, com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (!TextUtils.isEmpty(rluVar.kg())) {
            return rluVar.kg();
        }
        return fxn(jzVar);
    }

    private static String fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar) {
        if (jzVar.ew() && jzVar.jpi() != null) {
            return jzVar.jpi().jq();
        }
        return jzVar.rhk();
    }

    public static boolean fxn(Context context, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i, String str, boolean z, Map<String, Object> map) throws JSONException {
        if (jzVar == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.model.rlu rluVarVd = jzVar.vd();
        if (rluVarVd != null && !TextUtils.isEmpty(rluVarVd.fxn())) {
            if (map == null) {
                map = new HashMap<>();
            }
            Map<String, Object> map2 = map;
            String strFxn = rluVarVd.fxn();
            if (com.bytedance.sdk.openadsdk.ud.fxn.fxn.gff.fxn()) {
                return com.bytedance.sdk.openadsdk.ud.fxn.fxn.gff.fxn(context, strFxn, jzVar, i, map2, z);
            }
            Uri uri = Uri.parse(strFxn);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            if (com.bytedance.sdk.openadsdk.utils.qhf.hm(context)) {
                qhf.kg kgVarFxn = com.bytedance.sdk.openadsdk.utils.qhf.fxn(context, intent);
                if (kgVarFxn.kg > 0) {
                    if (rmu.hm().tw()) {
                        com.bytedance.sdk.openadsdk.utils.qhf.fxn(jzVar, str);
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    map2.put("can_query_install", 1);
                    map2.put("matched_count", Integer.valueOf(kgVarFxn.kg));
                    map2.put("url", strFxn);
                    ComponentName componentName = kgVarFxn.fxn;
                    if (componentName != null) {
                        intent.setComponent(componentName);
                    }
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, "open_url_app", map2);
                    try {
                        context.startActivity(intent);
                        com.bytedance.sdk.openadsdk.hm.rlu.fxn().fxn(map2).fxn(jzVar, str);
                        com.bytedance.sdk.openadsdk.hm.gff.fxn("dp_start_act_success", jzVar, str, map2);
                        return true;
                    } catch (Exception e) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put(on.mo, e.getMessage());
                            jSONObject.put("intent", intent.toString());
                            jSONObject.put("can_query_install", 1);
                        } catch (Exception unused) {
                        }
                        hm.fxn(jzVar, str, -4, jSONObject);
                        if (!rmu.hm().tw()) {
                            fxn(context, jzVar.rhk(), jzVar, i, str, z);
                        }
                        return false;
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("intent", intent.toString());
                    jSONObject2.put("can_query_install", 1);
                } catch (Exception unused2) {
                }
                hm.fxn(jzVar, str, -3, jSONObject2);
            } else {
                try {
                    if (rmu.hm().tw()) {
                        com.bytedance.sdk.openadsdk.utils.qhf.fxn(jzVar, str);
                    }
                    if (!(context instanceof Activity)) {
                        intent.addFlags(268435456);
                    }
                    map2.put("can_query_install", 0);
                    com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, "open_url_app", map2);
                    context.startActivity(intent);
                    com.bytedance.sdk.openadsdk.hm.rlu.fxn().fxn(map2).fxn(jzVar, str);
                    return true;
                } catch (Throwable unused3) {
                }
            }
            return false;
        }
        hm.fxn(jzVar, str, rluVarVd == null ? -1 : -2, rluVarVd != null ? rluVarVd.hm() : null);
        return false;
    }

    public static boolean fxn(Context context, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.hm.fxn fxnVar, String str, boolean z, String str2) {
        if (TextUtils.isEmpty(str2) && !com.bytedance.sdk.openadsdk.core.model.ggo.kg(jzVar)) {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(fxn(5, jzVar));
            return false;
        }
        int iLu = jzVar.lu();
        if (iLu != 2 && iLu != 8) {
            com.bytedance.sdk.component.utils.kg.fxn(context, fxn(context, str2, jzVar, i, pAGNativeAd, fxnVar, str, z), null);
            fxn = false;
            return true;
        }
        return com.bytedance.sdk.openadsdk.utils.iwp.fxn(context, str2, jzVar, kg.fxn.fxn);
    }

    public static void fxn(Context context, String str, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i, String str2, boolean z) {
        com.bytedance.sdk.component.utils.kg.fxn(context, fxn(context, str, jzVar, i, (PAGNativeAd) null, (com.bytedance.sdk.openadsdk.core.hm.fxn) null, str2, z), null);
    }

    public static void fxn(Context context, String str, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i, String str2, boolean z, ud udVar) {
        com.bytedance.sdk.component.utils.kg.fxn(context, fxn(context, str, jzVar, i, null, null, str2, z, true, udVar), new kg.InterfaceC0169kg() { // from class: com.bytedance.sdk.openadsdk.core.yws.1
            final /* synthetic */ String kg;

            public AnonymousClass1(String str22) {
                str = str22;
            }

            @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
            public void fxn() throws JSONException {
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, 3, (JSONObject) null);
            }

            @Override // com.bytedance.sdk.component.utils.kg.InterfaceC0169kg
            public void fxn(Throwable th) throws JSONException {
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, -2, (JSONObject) null);
            }
        });
    }

    private static Intent fxn(Context context, String str, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i, @Nullable PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.hm.fxn fxnVar, String str2, boolean z) {
        return fxn(context, str, jzVar, i, pAGNativeAd, fxnVar, str2, z, false, null);
    }

    public static boolean fxn(Context context, com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str, int i, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_countdown_remaining", i2);
            com.bytedance.sdk.openadsdk.hm.gff.bh(jzVar, str, jSONObject);
            Intent intentFxn = fxn(context, jzVar, str, i);
            if (intentFxn == null) {
                return false;
            }
            return com.bytedance.sdk.component.utils.kg.fxn(context, intentFxn, null, false);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Intent fxn(Context context, com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str, int i) {
        if (context == null || jzVar == null || !com.bytedance.sdk.openadsdk.core.model.ggo.kg(jzVar)) {
            return null;
        }
        Intent intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
        intent.putExtra("ad_pending_download", false);
        String strHie = com.bytedance.sdk.openadsdk.core.model.ggo.hie(jzVar);
        if (!TextUtils.isEmpty(strHie)) {
            if (strHie.contains("?")) {
                strHie = strHie + "&orientation=portrait";
            } else {
                strHie = strHie + "?orientation=portrait";
            }
        }
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            intent.putExtra("url", strHie);
            intent.putExtra("event_tag", str);
            intent.putExtra("source", i);
            intent.putExtra("gecko_id", jzVar.wh());
            intent.putExtra("web_title", jzVar.ta());
            intent.putExtra("adid", jzVar.gq());
            intent.putExtra("log_extra", jzVar.yup());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, jzVar.jf().toString());
            return intent;
        }
        jzVar.rb(strHie);
        jzVar.bh(str);
        jzVar.kg(i);
        intent.putExtra("meta_index", zn.fxn().fxn(jzVar));
        return intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Intent fxn(Context context, String str, com.bytedance.sdk.openadsdk.core.model.jz jzVar, int i, @Nullable PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.hm.fxn fxnVar, String str2, boolean z, boolean z2, ud udVar) {
        Intent intent;
        if (!z2 && com.bytedance.sdk.openadsdk.core.model.ggo.kg(jzVar) && (pAGNativeAd != 0 || fxnVar != null)) {
            intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
            boolean zFxn = fxn(jzVar, z);
            intent.putExtra("ad_pending_download", zFxn);
            String strHie = com.bytedance.sdk.openadsdk.core.model.ggo.hie(jzVar);
            if (!TextUtils.isEmpty(strHie)) {
                if (strHie.contains("?")) {
                    str = strHie + "&orientation=portrait";
                } else {
                    str = strHie + "?orientation=portrait";
                }
            }
            jzVar.kg(zFxn);
        } else if (!z2 && jzVar.lu() == 3 && ((jzVar.fe() == 2 || (jzVar.fe() == 1 && fxn)) && !jzVar.qwj())) {
            intent = new Intent(context, (Class<?>) TTVideoLandingPageLink2Activity.class);
        } else {
            intent = new Intent(context, (Class<?>) TTLandingPageActivity.class);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (com.bytedance.sdk.openadsdk.multipro.kg.gff()) {
            intent.putExtra("url", str);
            intent.putExtra("event_tag", str2);
            intent.putExtra("source", i);
            intent.putExtra("gecko_id", jzVar.wh());
            if (!z2 || udVar == null) {
                intent.putExtra("web_title", jzVar.ta());
            } else {
                intent.putExtra("web_title", udVar.kg());
                intent.putExtra("only_loading", udVar.fxn());
            }
            intent.putExtra("adid", jzVar.gq());
            intent.putExtra("log_extra", jzVar.yup());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, jzVar.jf().toString());
        } else {
            if (z2 && udVar != null) {
                jzVar.dx(udVar.kg());
                jzVar.fxn(udVar.fxn());
            }
            jzVar.rb(str);
            jzVar.bh(str2);
            jzVar.kg(i);
            intent.putExtra("meta_index", zn.fxn().fxn(jzVar));
        }
        if (jzVar.pfi() == 5 || jzVar.pfi() == 15 || jzVar.pfi() == 50) {
            com.bytedance.sdk.openadsdk.multipro.kg.fxn fxnVarGff = null;
            if (pAGNativeAd != 0) {
                if (pAGNativeAd instanceof fxn.InterfaceC0223fxn) {
                    fxnVarGff = ((fxn.InterfaceC0223fxn) pAGNativeAd).bh();
                } else if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.fxn.kg.fxn.kg) {
                    fxnVarGff = ((com.bytedance.sdk.openadsdk.fxn.kg.fxn.kg) pAGNativeAd).kg();
                }
                if (fxnVarGff != null) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, fxnVarGff.fxn().toString());
                }
            }
            if (fxnVar != null && fxnVar.kg() && (fxnVarGff = fxnVar.gff()) != null) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, fxnVarGff.fxn().toString());
            }
            if (fxnVarGff != null) {
                intent.putExtra("video_is_auto_play", fxnVarGff.hm);
                if (com.bytedance.sdk.component.utils.ckl.hm()) {
                    fxnVarGff.fxn().toString();
                }
            }
        }
        return intent;
    }

    private static boolean fxn(com.bytedance.sdk.openadsdk.core.model.jz jzVar, boolean z) {
        if (z && jzVar != null && jzVar.lu() == 4) {
            return com.bytedance.sdk.openadsdk.core.model.ggo.kg(jzVar);
        }
        return false;
    }
}
