package com.bytedance.sdk.openadsdk.ud.fxn.fxn;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.core.rmu;
import com.bytedance.sdk.openadsdk.core.yws;
import com.bytedance.sdk.openadsdk.hm.rlu;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.thinkup.expressad.foundation.o0.on;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class gff {
    public static boolean fxn() {
        return com.bytedance.sdk.openadsdk.ums.fxn.fxn("deeplink_utils_new", 0) == 1;
    }

    public static boolean fxn(Context context, String str, jz jzVar, int i, Map<String, Object> map, boolean z) throws JSONException {
        Map<String, Object> map2 = map;
        String strFxn = qhf.fxn(jzVar);
        com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, strFxn, 1, null);
        Intent intentFxn = fxn(context, str, jzVar);
        if (TextUtils.isEmpty(str) || intentFxn == null) {
            com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, strFxn, -2, jzVar.vd().hm());
            return false;
        }
        boolean zHm = qhf.hm(context);
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        Map<String, Object> map3 = map2;
        if (jzVar != null && jzVar.bc() == 0) {
            map3.put("auto_click", Boolean.valueOf(!jzVar.ckl()));
        }
        map3.put("can_query_install", Integer.valueOf(zHm ? 1 : 0));
        map3.put("url", str);
        if (zHm) {
            qhf.kg kgVarFxn = qhf.fxn(context, intentFxn);
            if (kgVarFxn.kg <= 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("intent", intentFxn.toString());
                    jSONObject.put("can_query_install", 1);
                } catch (Exception unused) {
                }
                com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, strFxn, -3, jSONObject);
                return false;
            }
            try {
                fxn(context, jzVar, map3);
                map3.put("matched_count", Integer.valueOf(kgVarFxn.kg));
                ComponentName componentName = kgVarFxn.fxn;
                if (componentName != null) {
                    intentFxn.setComponent(componentName);
                }
            } catch (Throwable th) {
                dx.gff("DeepLinkUtils", th.getMessage());
            }
        }
        if (rmu.hm().tw()) {
            qhf.fxn(jzVar, strFxn);
        }
        try {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, strFxn, "open_url_app", map3);
            context.startActivity(intentFxn);
            rlu.fxn().fxn(map3).fxn(jzVar, strFxn);
            com.bytedance.sdk.openadsdk.hm.gff.fxn("dp_start_act_success", jzVar, strFxn, map3);
            return true;
        } catch (Throwable th2) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(on.mo, th2.getMessage());
                jSONObject2.put("intent", intentFxn.toString());
                jSONObject2.put("can_query_install", zHm ? 1 : 0);
            } catch (Exception unused2) {
            }
            com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, strFxn, -4, jSONObject2);
            if (zHm && !rmu.hm().tw()) {
                yws.fxn(context, jzVar.rhk(), jzVar, i, strFxn, z);
            }
            return false;
        }
    }

    private static Intent fxn(Context context, String str, jz jzVar) {
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            if (jzVar != null && jzVar.ae() != null && !TextUtils.isEmpty(jzVar.ae().hm())) {
                intent.setPackage(jzVar.ae().hm());
            }
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            return intent;
        } catch (Throwable th) {
            dx.gff("DeepLinkUtils", th.getMessage());
            return null;
        }
    }

    private static void fxn(Context context, jz jzVar, Map<String, Object> map) {
        if (jzVar != null && jzVar.bc() == 0) {
            map.put("auto_click", Boolean.valueOf(!jzVar.ckl()));
        }
        map.put("can_query_install", Integer.valueOf(qhf.hm(context) ? 1 : 0));
    }
}
