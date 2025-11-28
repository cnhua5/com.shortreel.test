package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ai {
    public static JSONObject a(Context context) throws JSONException, NumberFormatException {
        try {
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = PerfUtils.NATIVE_SECURITY_SESSION_ID;
            }
            int i = Integer.parseInt(property2);
            if (TextUtils.isEmpty(property) || i == -1) {
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CmcdData.STREAMING_FORMAT_HLS, property);
            jSONObject.put("p", i);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }
}
