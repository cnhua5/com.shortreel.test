package com.thinkup.expressad.video.bt.o;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.video.bt.o.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m {
    private static final String n = "HandlerH5MessageManager";
    int m;
    int o;
    private String o0;

    public static final class o {
        private static m o = new m(0);

        private o() {
        }
    }

    public /* synthetic */ m(byte b) {
        this();
    }

    public static m o() {
        return o.o;
    }

    private m() {
        this.o0 = "handlerNativeResult";
        this.o = 0;
        this.m = 1;
    }

    public final void o(Object obj, JSONObject jSONObject) {
        try {
            if (TextUtils.isEmpty(jSONObject.toString())) {
                o(this.m, "params is null", obj);
                return;
            }
            String strOptString = jSONObject.optString("uniqueIdentifier");
            String strOptString2 = jSONObject.optString("name");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                jSONObject.optJSONArray("parameters");
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.toString())) {
                    jSONObjectOptJSONObject.optInt("type", 0);
                }
                o(this.o, "receivedMessage", obj);
                if (strOptString.equalsIgnoreCase("reporter") || !strOptString.equalsIgnoreCase("MediaPlayer")) {
                    return;
                }
                com.thinkup.expressad.video.bt.o.o unused = o.C0591o.o;
                return;
            }
            o(this.m, "module or method is null", obj);
        } catch (Exception e) {
            e.getMessage();
            o(this.m, e.getMessage(), obj);
        } catch (Throwable th) {
            th.getMessage();
            o(this.m, th.getMessage(), obj);
        }
    }

    private static void o(int i, String str, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            m0.o().o(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e) {
            e.getMessage();
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
