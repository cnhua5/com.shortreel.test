package com.bytedance.sdk.openadsdk.ud.fxn.fxn;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.hm.rlu;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.thinkup.expressad.foundation.o0.on;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class kg {
    public static boolean fxn(Context context, String str, jz jzVar) throws JSONException {
        String strFxn = qhf.fxn(jzVar);
        com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, strFxn, 1, null);
        Intent intentFxn = fxn(context, str);
        if (TextUtils.isEmpty(str) || intentFxn == null) {
            com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, strFxn, -2, jzVar.vd().hm());
            return false;
        }
        boolean zHm = qhf.hm(context);
        HashMap map = new HashMap();
        map.put("url", str);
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
                fxn(context, jzVar, map);
                map.put("matched_count", Integer.valueOf(kgVarFxn.kg));
                ComponentName componentName = kgVarFxn.fxn;
                if (componentName != null) {
                    intentFxn.setComponent(componentName);
                }
            } catch (Throwable th) {
                dx.gff("DeepLinkUtils", th.getMessage());
            }
        }
        try {
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, strFxn, "open_url_app", map);
            context.startActivity(intentFxn);
            rlu.fxn().fxn(map).fxn(jzVar, strFxn);
            com.bytedance.sdk.openadsdk.hm.gff.fxn("dp_start_act_success", jzVar, strFxn, map);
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
            return false;
        }
    }

    private static Intent fxn(Context context, String str) {
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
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
