package com.bytedance.sdk.openadsdk.core.dgx.bh;

import android.content.Context;
import com.bytedance.sdk.component.utils.dx;
import com.bytedance.sdk.openadsdk.core.je;
import com.bytedance.sdk.openadsdk.core.model.jz;
import com.bytedance.sdk.openadsdk.utils.qhf;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class bh {
    private final String fxn = "UGenV3OpenLinks";
    private final String kg = "landingStyle";
    private final String gff = "url";
    private final String hm = "fallbackUrl";

    public void fxn(Context context, boolean z, jz jzVar, String str, Map<String, String> map, com.bytedance.sdk.openadsdk.core.widget.rb rbVar) {
        if (map == null || map.isEmpty()) {
            return;
        }
        try {
            if (fxn(Integer.parseInt(map.get("landingStyle")), map.get("url"), map.get("fallbackUrl"))) {
                je.fxn(context, z, fxn(map), jzVar, str, qhf.fxn(str), null, rbVar);
            }
        } catch (Throwable th) {
            dx.gff("UGenV3OpenLinks", th.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean fxn(int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L1f
            r2 = 2
            if (r4 == r2) goto Lb
            r6 = 3
            if (r4 == r6) goto L1f
            goto L26
        Lb:
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            if (r4 == 0) goto L18
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 == 0) goto L18
            return r0
        L18:
            boolean r4 = com.bytedance.sdk.component.utils.je.fxn(r6)
            if (r4 != 0) goto L26
            return r0
        L1f:
            boolean r4 = com.bytedance.sdk.component.utils.je.fxn(r5)
            if (r4 != 0) goto L26
            return r0
        L26:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.dgx.bh.bh.fxn(int, java.lang.String, java.lang.String):boolean");
    }

    private JSONObject fxn(Map<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }
}
