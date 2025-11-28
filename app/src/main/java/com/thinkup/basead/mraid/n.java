package com.thinkup.basead.mraid;

import android.util.Base64;
import android.webkit.WebView;
import com.google.android.gms.ads.AdError;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.express.web.BaseWebView;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n {
    private static final String o = "FormatViewCallJS";

    private static void o(WebView webView) {
        om.o();
        com.thinkup.core.express.o0.o.o(webView);
    }

    private static void o(WebView webView, float f, float f2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("startX", f);
            jSONObject.put("startY", f2);
            jSONObject.put(TextureRenderKeys.KEY_IS_SCALE, o0o.m0(o0n.m().on()));
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            om.o();
            com.thinkup.core.express.o0.o.o(webView, "webviewshow", strEncodeToString);
        } catch (Throwable unused) {
        }
    }

    private static void o(WebView webView, int i, int i2) {
        try {
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(webView, i, i2);
        } catch (Throwable unused) {
        }
    }

    public static void o(BaseWebView baseWebView, boolean z) {
        try {
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(baseWebView, z ? "true" : "false");
        } catch (Throwable unused) {
        }
    }

    private static void o(WebView webView, int i, int i2, int i3, int i4) {
        String str;
        try {
            int i5 = o0n.m().on().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            if (i5 == 2) {
                str = "landscape";
            } else {
                str = i5 == 1 ? "portrait" : AdError.UNDEFINED_DOMAIN;
            }
            jSONObject.put("orientation", str);
            jSONObject.put("locked", "true");
            float fOo = o0o.oo(o0n.m().on());
            float fOm = o0o.om(o0n.m().on());
            HashMap mapOn = o0o.on(o0n.m().on());
            int iIntValue = ((Integer) mapOn.get("width")).intValue();
            int iIntValue2 = ((Integer) mapOn.get("height")).intValue();
            HashMap map = new HashMap();
            map.put(com.thinkup.core.express.m.o.o, com.thinkup.core.express.m.o.mn);
            map.put("state", "default");
            map.put(com.thinkup.core.express.m.o.n, "true");
            map.put(com.thinkup.core.express.m.o.o0, jSONObject);
            com.thinkup.core.express.m.o.o();
            float f = i;
            float f2 = i2;
            float f3 = i3;
            float f4 = i4;
            com.thinkup.core.express.m.o.o(webView, f, f2, f3, f4);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(webView, f, f2, f3, f4);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(webView, fOo, fOm);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.n(webView, iIntValue, iIntValue2);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(webView, map);
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.o(webView);
        } catch (Throwable unused) {
        }
    }
}
