package com.bytedance.sdk.openadsdk.ud.fxn.fxn;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.hm.rlu;
import com.bytedance.sdk.openadsdk.utils.qhf;
import com.thinkup.expressad.foundation.o0.on;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class fxn extends hm {
    public fxn(Context context, String str) {
        super(context, str);
    }

    @Override // com.bytedance.sdk.openadsdk.ud.fxn.fxn.hm, com.bytedance.sdk.openadsdk.ud.fxn.fxn.bh
    public boolean fxn(jz jzVar) {
        com.bytedance.sdk.openadsdk.core.model.bh bhVarBz;
        HashMap map;
        if (jzVar == null || (bhVarBz = jzVar.bz()) == null) {
            return false;
        }
        if (jzVar.bc() == 0) {
            map = new HashMap();
            map.put("dpl_probability_jump", Boolean.valueOf(this.hm >= 11));
        } else {
            map = null;
        }
        return fxn(jzVar, bhVarBz.gff(), fxn(), this.fxn, map);
    }

    @Override // com.bytedance.sdk.openadsdk.ud.fxn.fxn.hm
    public boolean kg(jz jzVar) {
        com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, this.fxn, 1, null);
        if (jzVar.vd() != null) {
            HashMap map = new HashMap();
            if (jzVar.bc() == 0) {
                map.put("dpl_probability_jump", Boolean.valueOf(this.hm >= 11));
            }
            if (fxn(jzVar.vd().fxn(), fxn(), this.fxn, jzVar, map)) {
                return true;
            }
            if (!this.kg || this.gff.get()) {
                this.kg = true;
                fxn(jzVar, map);
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, this.fxn, "open_fallback_url", map);
            }
        } else {
            com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, this.fxn, -1, null);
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
            fxn(jzVar, map);
            com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str2, "click_open", map);
            return true;
        } catch (Throwable unused) {
        }
        return false;
    }

    private static void fxn(jz jzVar, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        if (jzVar != null && jzVar.bc() == 0) {
            map.put("auto_click", Boolean.valueOf(!jzVar.ckl()));
        }
        map.put("can_query_install", 0);
    }

    public static boolean fxn(String str, Context context, String str2, jz jzVar, Map<String, Object> map) throws JSONException {
        Intent intent = null;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (!TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            Intent intent2 = new Intent("android.intent.action.VIEW");
            try {
                intent2.setData(uri);
                if (!(context instanceof Activity)) {
                    intent2.addFlags(268435456);
                }
                if (map == null) {
                    map = new HashMap<>();
                }
                fxn(jzVar, map);
                map.put("url", str);
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str2, "open_url_app", map);
                context.startActivity(intent2);
                rlu.fxn().fxn(map).fxn(jzVar, str2);
                com.bytedance.sdk.openadsdk.hm.gff.fxn("dp_start_act_success", jzVar, str2, map);
                return true;
            } catch (Throwable th2) {
                th = th2;
                intent = intent2;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(on.mo, th.getMessage());
                    if (intent != null) {
                        jSONObject.put("intent", intent.toString());
                    }
                    jSONObject.put("can_query_install", 0);
                } catch (Exception unused) {
                }
                com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, str2, -4, jSONObject);
                return false;
            }
        }
        com.bytedance.sdk.openadsdk.core.hm.fxn(jzVar, str2, -2, null);
        return false;
    }
}
