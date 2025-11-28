package com.thinkup.basead.exoplayer.o0;

import android.util.Log;
import com.thinkup.basead.exoplayer.mn.m00;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
final class o {
    private static final String o = "ClearKeyUtil";

    private o() {
    }

    private static byte[] m(byte[] bArr) {
        return m00.o >= 27 ? bArr : m00.n(m00.o(bArr).replace('+', '-').replace('/', '_'));
    }

    public static byte[] o(byte[] bArr) throws JSONException {
        if (m00.o >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(m00.o(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i = 0; i < jSONArray.length(); i++) {
                if (i != 0) {
                    sb.append(",");
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                sb.append("{\"k\":\"");
                sb.append(m(jSONObject2.getString("k")));
                sb.append("\",\"kid\":\"");
                sb.append(m(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return m00.n(sb.toString());
        } catch (JSONException e) {
            Log.e(o, "Failed to adjust response data: " + m00.o(bArr), e);
            return bArr;
        }
    }

    private static String m(String str) {
        return str.replace('-', '+').replace('_', '/');
    }

    private static String o(String str) {
        return str.replace('+', '-').replace('/', '_');
    }
}
