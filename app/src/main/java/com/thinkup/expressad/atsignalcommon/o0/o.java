package com.thinkup.expressad.atsignalcommon.o0;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o {
    private static int m = 0;
    private static int n = 1;
    private String o;
    private String o0;
    private WindVaneWebView om;
    private String oo;

    /* renamed from: com.thinkup.expressad.atsignalcommon.o0.o$o, reason: collision with other inner class name */
    public static class C0567o {
        static o o = new o(0);

        private C0567o() {
        }
    }

    public /* synthetic */ o(byte b) {
        this();
    }

    private static void m(Object obj) throws JSONException {
        o(obj, new JSONObject());
    }

    public static o o() {
        return C0567o.o;
    }

    private o() {
        this.o = "ShakeCacheManager";
    }

    public final void o(Object obj) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cache", this.oo);
            o(obj, jSONObject);
        } catch (JSONException e) {
            o(obj, e.getMessage(), new JSONObject());
        }
    }

    public final void o(Object obj, WindVaneWebView windVaneWebView, String str, String str2) throws JSONException {
        if ((!TextUtils.isEmpty(this.oo) && this.oo.equals(str)) || (TextUtils.isEmpty(this.oo) && TextUtils.isEmpty(str))) {
            this.oo = str2;
            if (!TextUtils.isEmpty(str2)) {
                try {
                    this.o0 = new JSONObject(str2).optString(CmcdConfiguration.KEY_SESSION_ID);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            this.om = windVaneWebView;
            o(obj, new JSONObject());
            return;
        }
        String str3 = this.oo;
        if (windVaneWebView != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("currentCache", str3);
                o(obj, "cache had changed", jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void o(Object obj, WindVaneWebView windVaneWebView, String str) throws JSONException {
        if (!TextUtils.isEmpty(this.oo) && this.oo.equals(str)) {
            this.oo = "";
            this.om = null;
            o(obj, windVaneWebView);
            o(obj, new JSONObject());
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("currentCache", this.oo);
            o(obj, "cache is exception", jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void o(Object obj, WindVaneWebView windVaneWebView, String str, String str2, String str3) {
        if ((str + str2 + str3).equals(this.o0)) {
            o(obj, windVaneWebView);
        }
    }

    private static void o(Object obj, WindVaneWebView windVaneWebView) {
        if (windVaneWebView != null) {
            m0.o().o(obj, "releaseShake", "");
        }
    }

    private static void o(Object obj, WebView webView, String str, String str2) throws JSONException {
        if (webView != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("currentCache", str);
                o(obj, str2, jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    private static void o(Object obj, JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", m);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "");
            jSONObject2.put("data", jSONObject);
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Exception e) {
            o(obj, e.getMessage(), new JSONObject());
            e.getMessage();
        }
    }

    private static void o(Object obj, String str, JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("code", n);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, str);
            jSONObject2.put("data", jSONObject);
            m0.o().o(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Exception e) {
            e.getMessage();
        }
    }
}
