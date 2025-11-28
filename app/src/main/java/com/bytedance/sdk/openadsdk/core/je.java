package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.hm.kg;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class je {
    public static void fxn(Context context, boolean z, JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.jz jzVar, String str, int i, WebView webView, com.bytedance.sdk.openadsdk.core.widget.rb rbVar) {
        int iOptInt = jSONObject.optInt("landingStyle");
        String strOptString = jSONObject.optString("url");
        String strOptString2 = jSONObject.optString("fallback_url");
        String strOptString3 = jSONObject.optString("title", "");
        boolean z2 = false;
        boolean z3 = jSONObject.optInt("only_loading", 0) == 1;
        try {
            jSONObject.put("is_activity", z);
        } catch (JSONException unused) {
        }
        com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, 1, jSONObject);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        if (iOptInt == 0) {
            if (webView != null) {
                webView.loadUrl(strOptString);
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, 2, (JSONObject) null);
            } else {
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, -1, (JSONObject) null);
            }
        } else if (iOptInt == 1 || iOptInt == 8) {
            com.bytedance.sdk.openadsdk.ckl.fxn.kg kgVar = new com.bytedance.sdk.openadsdk.ckl.fxn.kg();
            kgVar.fxn(kg.fxn.kg);
            kgVar.fxn(jzVar);
            kgVar.kg(str);
            kgVar.fxn(-1);
            kgVar.fxn(false);
            kgVar.kg(jzVar.lu());
            com.bytedance.sdk.openadsdk.hm.gff.fxn(kgVar);
            com.bytedance.sdk.openadsdk.utils.iwp.fxn(context, strOptString, jzVar, kg.fxn.kg);
        } else {
            if (iOptInt != 2) {
                if (iOptInt == 3) {
                    ud udVar = new ud(jzVar);
                    udVar.fxn(strOptString3);
                    udVar.fxn(z3);
                    yws.fxn(context, strOptString, jzVar, i, str, false, udVar);
                }
                if (rbVar == null && z2) {
                    rbVar.fxn();
                    return;
                }
            }
            if (!com.bytedance.sdk.openadsdk.utils.iwp.kg(context, strOptString, jzVar, str)) {
                com.bytedance.sdk.openadsdk.ckl.fxn.kg kgVar2 = new com.bytedance.sdk.openadsdk.ckl.fxn.kg();
                kgVar2.fxn(kg.fxn.kg);
                kgVar2.fxn(jzVar);
                kgVar2.kg(str);
                kgVar2.fxn(-1);
                kgVar2.fxn(false);
                kgVar2.kg(jzVar.lu());
                com.bytedance.sdk.openadsdk.hm.gff.fxn(kgVar2);
                HashMap map = new HashMap();
                map.put("deeplink_url", strOptString);
                map.put("fallback_url", strOptString2);
                map.put("jsb_deeplink", 1);
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, str, "open_fallback_url", map);
                com.bytedance.sdk.openadsdk.utils.iwp.fxn(context, strOptString2, jzVar, kg.fxn.kg);
            }
        }
        z2 = true;
        if (rbVar == null) {
        }
    }
}
