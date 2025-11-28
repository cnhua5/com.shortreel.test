package com.kuaishou.security.kste.logic.report;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.kuaishou.security.kste.logic.report.KVGuardPerf;
import com.kuaishou.security.kste.logic.util.KWLog;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class LogProxy {
    public static void nativeReport(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", i);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        KWLog.debug("native report here " + jSONObject);
        KVGuardPerf.error(KVGuardPerf.RType.ALL, jSONObject.toString(), 999);
    }
}
