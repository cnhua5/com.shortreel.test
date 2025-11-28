package com.bytedance.sdk.openadsdk.core.dgx.bh;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.dx;
import com.bytedance.sdk.openadsdk.core.model.jz;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class tw {
    public void fxn(String str, jz jzVar, String str2, Map<String, String> map) {
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                String str3 = map.get("label");
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                String strYup = jzVar.yup();
                if (!"sendLogExtra".equals(str) || TextUtils.isEmpty(strYup)) {
                    jSONObject.put("log_extra", strYup);
                } else {
                    JSONObject jSONObject2 = new JSONObject(strYup);
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        if (!"label".equals(entry.getKey())) {
                            jSONObject2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject.put("log_extra", jSONObject2.toString());
                }
                JSONObject jSONObject3 = new JSONObject();
                if ("sendAdExtra".equals(str)) {
                    for (Map.Entry<String, String> entry2 : map.entrySet()) {
                        if (!"label".equals(entry2.getKey())) {
                            jSONObject3.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                }
                jSONObject.put("ad_extra_data", jSONObject3.toString());
                jSONObject.putOpt("ua_policy", Integer.valueOf(jzVar.fqm()));
                com.bytedance.sdk.openadsdk.hm.gff.fxn(jzVar, "app_union", str2, str3, Long.parseLong(jzVar.gq()), 0L, jSONObject, dx.sg(jzVar));
            } catch (Throwable unused) {
            }
        }
    }
}
