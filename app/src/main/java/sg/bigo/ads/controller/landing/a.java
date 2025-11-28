package sg.bigo.ads.controller.landing;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.os.SystemClock;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import sg.bigo.ads.a.a;
import sg.bigo.ads.api.core.c;
import sg.bigo.ads.core.h.e;

/* loaded from: classes6.dex */
public final class a {

    @NonNull
    final sg.bigo.ads.api.core.c a;

    @NonNull
    public final c.b b;
    public final int c;
    boolean d = false;
    String e = "";
    e f;
    long g;

    /* renamed from: sg.bigo.ads.controller.landing.a$a, reason: collision with other inner class name */
    public interface InterfaceC0828a {
        void a(String str);

        void a(String str, long j, boolean z, int i);
    }

    public a(@NonNull sg.bigo.ads.api.core.c cVar) {
        this.a = cVar;
        c.b bVarN = cVar.N();
        this.b = bVarN;
        this.c = bVarN.f();
    }

    public final void a() {
        sg.bigo.ads.common.t.a.a(0, 3, "Preload", "recycleLandWebView isPreloadWebViewReady=" + this.d);
        e eVar = this.f;
        if (eVar != null) {
            eVar.destroy();
            this.f = null;
        }
    }

    public final boolean b() {
        int i = this.c;
        return i == 3 || i == 4;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void a(Context context, final String str, @NonNull final InterfaceC0828a interfaceC0828a) {
        this.g = SystemClock.elapsedRealtime();
        interfaceC0828a.a(str);
        e eVarA = e.a(context);
        this.f = eVarA;
        if (eVarA == null) {
            return;
        }
        eVarA.setWebChromeClient(new sg.bigo.ads.core.h.c());
        this.f.setWebViewClient(new sg.bigo.ads.core.h.d() { // from class: sg.bigo.ads.controller.landing.a.2
            @Override // sg.bigo.ads.core.h.d
            public final void a(RenderProcessGoneDetail renderProcessGoneDetail) {
                a.this.f = null;
                interfaceC0828a.a(str, SystemClock.elapsedRealtime() - a.this.g, false, 0);
            }

            @Override // sg.bigo.ads.core.h.d, android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str2) {
                super.onPageFinished(webView, str2);
                sg.bigo.ads.common.t.a.a(0, 3, "Preload", "onPageFinished: url=" + webView.getUrl());
                interfaceC0828a.a(str2, SystemClock.elapsedRealtime() - a.this.g, true, 0);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str2, String str3) {
                super.onReceivedError(webView, i, str2, str3);
                sg.bigo.ads.common.t.a.b("Preload", "onReceivedError: " + i + " " + str2);
                interfaceC0828a.a(str, SystemClock.elapsedRealtime() - a.this.g, false, 0);
            }

            @Override // sg.bigo.ads.core.h.d, android.webkit.WebViewClient
            @TargetApi(23)
            public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest.isForMainFrame()) {
                    onReceivedError(webView, webResourceResponse.getStatusCode(), webResourceResponse.getReasonPhrase(), webResourceRequest.getUrl().toString());
                }
            }

            @Override // sg.bigo.ads.core.h.d, android.webkit.WebViewClient
            @TargetApi(23)
            public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest.isForMainFrame()) {
                    onReceivedError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
                }
            }
        });
        this.f.setLeft(0);
        this.f.setTop(0);
        this.f.setRight(sg.bigo.ads.common.utils.e.b(context));
        this.f.setBottom(sg.bigo.ads.common.utils.e.c(context) - sg.bigo.ads.common.utils.e.a(context, 55));
        this.f.loadUrl(str);
    }

    public static /* synthetic */ void a(a aVar, Context context, final String str, int i, final InterfaceC0828a interfaceC0828a) {
        if (i == 0) {
            aVar.a(context, str, interfaceC0828a);
            return;
        }
        if (i != 2) {
            sg.bigo.ads.common.t.a.a(0, "Preload", "PreloadLand: error open type.");
            return;
        }
        aVar.g = SystemClock.elapsedRealtime();
        a.C0743a c0743a = new a.C0743a();
        c0743a.a = str;
        sg.bigo.ads.a.a aVarA = c0743a.a();
        sg.bigo.ads.a.c.a(context, aVarA.a, new a.b() { // from class: sg.bigo.ads.controller.landing.a.1
            @Override // sg.bigo.ads.a.a.b
            public final void a(Context context2, String str2, final int i2, String str3) {
                sg.bigo.ads.common.t.a.a(0, 3, "Preload", "Preload by chrome tabs failed, using webView.");
                a.this.a(context2, str2, new InterfaceC0828a() { // from class: sg.bigo.ads.controller.landing.a.1.1
                    @Override // sg.bigo.ads.controller.landing.a.InterfaceC0828a
                    public final void a(String str4) {
                        InterfaceC0828a interfaceC0828a2 = interfaceC0828a;
                        if (interfaceC0828a2 != null) {
                            interfaceC0828a2.a(str4);
                        }
                    }

                    @Override // sg.bigo.ads.controller.landing.a.InterfaceC0828a
                    public final void a(String str4, long j, boolean z, int i3) {
                        InterfaceC0828a interfaceC0828a2 = interfaceC0828a;
                        if (interfaceC0828a2 != null) {
                            interfaceC0828a2.a(str4, j, z, d.a(i2));
                        }
                    }
                });
            }

            @Override // sg.bigo.ads.a.a.b
            public final void a(String str2, String str3, String str4) {
                InterfaceC0828a interfaceC0828a2 = interfaceC0828a;
                if (interfaceC0828a2 != null) {
                    interfaceC0828a2.a(str, SystemClock.elapsedRealtime() - a.this.g, true, 2);
                }
            }
        });
    }
}
