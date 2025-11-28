package com.thinkup.expressad.mbbanner.o.o;

import android.util.Base64;
import android.webkit.WebView;
import com.google.android.gms.ads.AdError;
import com.ss.texturerender.TextureRenderKeys;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.oom;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class o {
    private static final String o = "BannerCallJS";

    private static void m(WebView webView) {
        m0.o();
        com.thinkup.core.express.o0.o.o(webView);
    }

    private static void o(WebView webView) {
        m0.o();
        com.thinkup.core.express.o0.o.o(webView);
    }

    private static void o(WebView webView, float f, float f2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("startX", f);
            jSONObject.put("startY", f2);
            jSONObject.put(TextureRenderKeys.KEY_IS_SCALE, oom.n(o0n.m().on()));
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            m0.o();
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

    private static void o(WindVaneWebView windVaneWebView, boolean z) {
        try {
            com.thinkup.core.express.m.o.o();
            com.thinkup.core.express.m.o.m(windVaneWebView, z ? "true" : "false");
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
            float fOm = nm.om(o0n.m().on());
            float fOn = nm.on(o0n.m().on());
            HashMap mapM0 = nm.m0(o0n.m().on());
            int iIntValue = ((Integer) mapM0.get("width")).intValue();
            int iIntValue2 = ((Integer) mapM0.get("height")).intValue();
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
            com.thinkup.core.express.m.o.m(webView, fOm, fOn);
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
