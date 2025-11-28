package com.chartboost.sdk.impl;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class jc extends t {
    public WebView g;
    public Long h;
    public final Map<String, fb> i;
    public final String j;

    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
            if (jc.this.h() == webView) {
                Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                jc.this.a((WebView) null);
            }
            webView.destroy();
            return true;
        }
    }

    public class b implements Runnable {
        public final WebView b;

        public b() {
            this.b = jc.this.g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.destroy();
        }
    }

    public jc(String str, Map<String, fb> map, String str2) {
        super(str);
        this.h = null;
        this.i = map;
        this.j = str2;
    }

    @Override // com.chartboost.sdk.impl.t
    public void b() {
        super.b();
        new Handler().postDelayed(new b(), Math.max(4000 - (this.h == null ? 4000L : TimeUnit.MILLISECONDS.convert(id.b() - this.h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.g = null;
    }

    @Override // com.chartboost.sdk.impl.t
    public void j() {
        super.j();
        k();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void k() {
        WebView webView = new WebView(md.b().a());
        this.g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.g.getSettings().setAllowContentAccess(false);
        this.g.getSettings().setAllowFileAccess(false);
        this.g.setWebViewClient(new a());
        a(this.g);
        nd.a().c(this.g, this.j);
        for (String str : this.i.keySet()) {
            nd.a().d(this.g, this.i.get(str).a().toExternalForm(), str);
        }
        this.h = Long.valueOf(id.b());
    }

    @Override // com.chartboost.sdk.impl.t
    public void a(zb zbVar, r rVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map<String, fb> mapD = rVar.d();
        for (String str : mapD.keySet()) {
            vc.a(jSONObject, str, mapD.get(str).d());
        }
        a(zbVar, rVar, jSONObject);
    }
}
