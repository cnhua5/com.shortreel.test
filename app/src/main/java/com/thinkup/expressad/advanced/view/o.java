package com.thinkup.expressad.advanced.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.webkit.ProxyConfig;
import com.bytedance.applog.util.WebViewJsUtil;
import com.ss.ttvideoengine.model.VideoThumbInfo;
import com.thinkup.core.common.ooo.mom;
import com.thinkup.core.common.ooo.omm;
import com.thinkup.core.common.res.o0;
import com.thinkup.core.express.web.m;
import com.thinkup.expressad.advanced.js.NativeAdvancedJSBridgeImpl;
import com.thinkup.expressad.advanced.o0.n;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.vungle.ads.internal.model.AdPayload;
import java.io.FileInputStream;
import java.net.URLDecoder;
import java.util.HashMap;

/* loaded from: classes7.dex */
public final class o extends m {
    com.thinkup.expressad.advanced.o0.o m;
    String o;
    private n o0;
    private final String n = "NativeAdvancedWebViewClient";
    private final String oo = com.thinkup.core.express.o.o.m("YkRXhr5AWBPfNgzuH7JQ+2Ha");
    private final String om = com.thinkup.core.express.o.o.m("Y+xgWkl2");

    /* renamed from: com.thinkup.expressad.advanced.view.o$1 */
    public class AnonymousClass1 implements ValueCallback<String> {
        public AnonymousClass1() {
        }

        private static void o() {
        }

        @Override // android.webkit.ValueCallback
        public final /* bridge */ /* synthetic */ void onReceiveValue(String str) {
        }
    }

    public o(String str, com.thinkup.expressad.advanced.o0.o oVar, n nVar) {
        this.o = str;
        this.m = oVar;
        this.o0 = nVar;
    }

    private WebResourceResponse o(WebView webView, String str) {
        Uri uri;
        String scheme;
        if (!TextUtils.isEmpty(str) && this.o0 != null) {
            try {
                String strReplace = str.startsWith("file") ? str.replace(AdPayload.FILE_SCHEME, "") : "";
                if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null && (scheme = uri.getScheme()) != null && !TextUtils.isEmpty(scheme) && (scheme.equals(this.om) || scheme.equals("mb-h5"))) {
                    strReplace = this.o0.o(URLDecoder.decode(Uri.parse(str).getQueryParameter(VideoThumbInfo.KEY_URI)));
                }
                Context context = webView.getContext();
                if (context == null) {
                    context = com.thinkup.expressad.foundation.m.m.n().oo();
                }
                boolean zO = mom.o(strReplace, o0.o(context).o(4));
                boolean z = com.thinkup.expressad.m.o;
                if (!TextUtils.isEmpty(strReplace) && zO && !strReplace.contains("127.0.0.1") && !strReplace.startsWith(ProxyConfig.MATCH_HTTP)) {
                    HashMap map = new HashMap();
                    map.put("Access-Control-Allow-Origin", ProxyConfig.MATCH_ALL_SCHEMES);
                    WebResourceResponse webResourceResponse = new WebResourceResponse("video/mp4", com.thinkup.expressad.foundation.on.o.moo0, new FileInputStream(strReplace));
                    webResourceResponse.setResponseHeaders(map);
                    return webResourceResponse;
                }
                return null;
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        return null;
    }

    public final void m() {
        if (this.o0 != null) {
            this.o0 = null;
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        try {
            webView.evaluateJavascript(WebViewJsUtil.JS_URL_PREFIX + omm.o().m(), new ValueCallback<String>() { // from class: com.thinkup.expressad.advanced.view.o.1
                public AnonymousClass1() {
                }

                private static void o() {
                }

                @Override // android.webkit.ValueCallback
                public final /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                }
            });
        } catch (Throwable unused) {
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return o(webView, str);
    }

    @Override // com.thinkup.core.express.web.m, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        try {
            try {
                WindVaneWebView windVaneWebView = (WindVaneWebView) webView;
                if (System.currentTimeMillis() - windVaneWebView.lastTouchTime > com.thinkup.expressad.m.n.o.n) {
                    com.thinkup.expressad.foundation.o0.o0 o0Var = ((NativeAdvancedJSBridgeImpl) windVaneWebView.getObject()).getmCampaignList().get(0);
                    windVaneWebView.getUrl();
                    com.thinkup.expressad.m.n.o.o(o0Var);
                    return false;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            com.thinkup.expressad.advanced.o0.o oVar = this.m;
            if (oVar == null) {
                return true;
            }
            oVar.o(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return o(webView, webResourceRequest.getUrl().toString());
    }

    private boolean o(String str) {
        Uri uri;
        String scheme;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || (scheme = uri.getScheme()) == null || TextUtils.isEmpty(scheme)) {
            return false;
        }
        return scheme.equals(this.om) || scheme.equals("mb-h5");
    }
}
