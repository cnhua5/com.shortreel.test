package com.thinkup.core.basead.ui.web;

import android.webkit.WebView;
import com.thinkup.core.common.on.ooo;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class n {
    JSONObject m;
    HashMap<String, Boolean> n = new HashMap<>(3);
    ooo o;

    public n(ooo oooVar) {
        JSONObject jSONObject;
        this.o = oooVar;
        if (oooVar != null) {
            try {
                jSONObject = new JSONObject(oooVar.mnn());
            } catch (Throwable unused) {
                return;
            }
        } else {
            jSONObject = null;
        }
        this.m = jSONObject;
    }

    public final void o(WebView webView, String str) {
        JSONObject jSONObject = this.m;
        if (jSONObject == null) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null && str != null && str.contains(next) && this.n.get(next) == null) {
                    this.n.put(next, Boolean.TRUE);
                    webView.loadUrl(this.m.optString(next));
                }
            }
        } catch (Throwable unused) {
        }
    }
}
