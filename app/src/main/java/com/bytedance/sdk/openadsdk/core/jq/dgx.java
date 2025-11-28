package com.bytedance.sdk.openadsdk.core.jq;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.thinkup.expressad.foundation.on.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class dgx {
    public static void fxn(String str, int i, String str2, String str3, String str4, com.bytedance.sdk.openadsdk.core.model.jz jzVar) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.openadsdk.core.tw.fxn(i);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_source", str);
            jz.fxn fxnVarHx = jzVar.hx();
            if (fxnVarHx != null) {
                jSONObject.put("tpl_id", fxnVarHx.hm());
                if ("Web".equals(str)) {
                    if (fxnVarHx.mvp()) {
                        jSONObject.put("engine_version", o.mn);
                    } else {
                        jSONObject.put("engine_version", "v1");
                    }
                }
            } else if (jzVar.jt() != null) {
                jSONObject.put("tpl_id", jzVar.jt().fxn());
                if ("Web".equals(str)) {
                    jSONObject.put("engine_version", o.mn);
                }
            }
        } catch (Exception unused) {
        }
        com.bytedance.sdk.openadsdk.ckl.gff.fxn().fxn(com.bytedance.sdk.openadsdk.ckl.fxn.hm.kg().fxn(fxn(str3)).gff(str4).rb(jzVar != null ? jzVar.etc() : "").kg(i).kg(jSONObject.toString()).bh(str2));
    }

    private static int fxn(String str) {
        str.getClass();
        switch (str) {
            case "banner_ad":
                return 1;
            case "rewarded_video":
                return 7;
            case "open_ad":
                return 3;
            case "fullscreen_interstitial_ad":
                return 8;
            case "interaction":
                return 2;
            default:
                return 5;
        }
    }
}
