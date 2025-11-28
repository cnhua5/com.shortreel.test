package com.thinkup.basead.mraid;

import android.net.http.SslError;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;
import java.io.File;

/* loaded from: classes7.dex */
public class mo {
    public static String o = "mo";

    /* renamed from: com.thinkup.basead.mraid.mo$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ ooo m;
        final /* synthetic */ String m0;
        final /* synthetic */ int n;
        final /* synthetic */ boolean o0;
        final /* synthetic */ o om;
        final /* synthetic */ MraidWebView on;
        final /* synthetic */ String oo;

        /* renamed from: com.thinkup.basead.mraid.mo$1$1 */
        public class C04911 extends m {
            boolean m = false;

            public C04911() {
            }

            @Override // com.thinkup.basead.mraid.m, com.thinkup.core.express.web.n
            public final void onPageFinished(WebView webView, String str) {
                if (this.m) {
                    return;
                }
                this.m = true;
                if ("about:blank".equals(str)) {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    String str2 = str;
                    o oVar = oVar;
                    if (oVar != null) {
                        oVar.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.nn, com.thinkup.basead.o0.on.mmo));
                        return;
                    }
                    return;
                }
                om.o();
                com.thinkup.core.express.o0.o.o(webView);
                AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                MraidWebView mraidWebView = mraidWebView;
                if (mraidWebView != null) {
                    com.thinkup.basead.m.n.o0.o(str, mraidWebView);
                }
                AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                String str3 = str;
                o oVar2 = oVar;
                if (oVar2 != null) {
                    oVar2.o();
                }
            }

            @Override // com.thinkup.basead.mraid.m, com.thinkup.core.express.web.n
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                if (this.m) {
                    return;
                }
                this.m = true;
                super.onReceivedError(webView, i, str, str2);
                com.thinkup.basead.o0.om omVarO = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, i + "_" + str);
                String str3 = str;
                omVarO.n();
                o oVar = oVar;
                if (oVar != null) {
                    oVar.o(omVarO);
                }
            }

            @Override // com.thinkup.basead.mraid.m, com.thinkup.core.express.web.n
            public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                if (this.m) {
                    return;
                }
                this.m = true;
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                com.thinkup.basead.o0.om omVarO = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, sslError != null ? sslError.toString() : "onReceivedSslError");
                String str = str;
                omVarO.n();
                o oVar = oVar;
                if (oVar != null) {
                    oVar.o(omVarO);
                }
            }
        }

        public AnonymousClass1(ooo oooVar, int i, boolean z, String str, o oVar, MraidWebView mraidWebView, String str2) {
            oooVar = oooVar;
            i = i;
            z = z;
            str = str;
            oVar = oVar;
            mraidWebView = mraidWebView;
            str = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.thinkup.core.common.oo0.oo.o(oomVar, oooVar, i, z);
            String str = mo.o;
            o0 o0Var = new o0();
            mn mnVar = new mn(str);
            mnVar.o(new m() { // from class: com.thinkup.basead.mraid.mo.1.1
                boolean m = false;

                public C04911() {
                }

                @Override // com.thinkup.basead.mraid.m, com.thinkup.core.express.web.n
                public final void onPageFinished(WebView webView, String str2) {
                    if (this.m) {
                        return;
                    }
                    this.m = true;
                    if ("about:blank".equals(str2)) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        String str22 = str;
                        o oVar = oVar;
                        if (oVar != null) {
                            oVar.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.nn, com.thinkup.basead.o0.on.mmo));
                            return;
                        }
                        return;
                    }
                    om.o();
                    com.thinkup.core.express.o0.o.o(webView);
                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                    MraidWebView mraidWebView = mraidWebView;
                    if (mraidWebView != null) {
                        com.thinkup.basead.m.n.o0.o(str, mraidWebView);
                    }
                    AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                    String str3 = str;
                    o oVar2 = oVar;
                    if (oVar2 != null) {
                        oVar2.o();
                    }
                }

                @Override // com.thinkup.basead.mraid.m, com.thinkup.core.express.web.n
                public final void onReceivedError(WebView webView, int i, String str2, String str22) {
                    if (this.m) {
                        return;
                    }
                    this.m = true;
                    super.onReceivedError(webView, i, str2, str22);
                    com.thinkup.basead.o0.om omVarO = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, i + "_" + str2);
                    String str3 = str;
                    omVarO.n();
                    o oVar = oVar;
                    if (oVar != null) {
                        oVar.o(omVarO);
                    }
                }

                @Override // com.thinkup.basead.mraid.m, com.thinkup.core.express.web.n
                public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (this.m) {
                        return;
                    }
                    this.m = true;
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    com.thinkup.basead.o0.om omVarO = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, sslError != null ? sslError.toString() : "onReceivedSslError");
                    String str2 = str;
                    omVarO.n();
                    o oVar = oVar;
                    if (oVar != null) {
                        oVar.o(omVarO);
                    }
                }
            });
            mraidWebView.setWebViewClient(mnVar);
            mraidWebView.setObject(o0Var);
            mraidWebView.loadUrl(str);
        }
    }

    public interface o {
        void o();

        void o(com.thinkup.basead.o0.om omVar);
    }

    public static String o(oom oomVar, ooo oooVar) {
        ooo oooVar2;
        if (!TextUtils.isEmpty(oooVar.o00())) {
            if (com.thinkup.basead.mm.om.o().o(oooVar, oomVar)) {
                oooVar2 = oooVar;
                com.thinkup.core.common.oo0.oo.o(oomVar, oooVar2, com.thinkup.basead.mm.om.o().n(), "1", false, "1", "can not inject omsdk js into offer_url");
            } else {
                oooVar2 = oooVar;
            }
            return oooVar2.o00();
        }
        if (TextUtils.isEmpty(oooVar.nn())) {
            return "";
        }
        File fileM = com.thinkup.core.common.res.o0.o(o0n.m().on()).m(oomVar, oooVar);
        if (fileM == null) {
            Log.e(o, "loadMraidResource: html no exists: ");
            return com.thinkup.core.common.res.o0.o(o0n.m().on()).o(com.thinkup.basead.mm.om.o().o(oooVar.nn(), oooVar, oomVar), oomVar, oooVar);
        }
        Log.e(o, "loadMraidResource: html exists: " + fileM.toURI().toString());
        return fileM.toURI().toString();
    }

    public static void o(String str, String str2, MraidWebView mraidWebView, o oVar, ooo oooVar, oom oomVar, int i, boolean z) {
        if (mraidWebView == null) {
            return;
        }
        o0n.m().m(new Runnable() { // from class: com.thinkup.basead.mraid.mo.1
            final /* synthetic */ ooo m;
            final /* synthetic */ String m0;
            final /* synthetic */ int n;
            final /* synthetic */ boolean o0;
            final /* synthetic */ o om;
            final /* synthetic */ MraidWebView on;
            final /* synthetic */ String oo;

            /* renamed from: com.thinkup.basead.mraid.mo$1$1 */
            public class C04911 extends m {
                boolean m = false;

                public C04911() {
                }

                @Override // com.thinkup.basead.mraid.m, com.thinkup.core.express.web.n
                public final void onPageFinished(WebView webView, String str2) {
                    if (this.m) {
                        return;
                    }
                    this.m = true;
                    if ("about:blank".equals(str2)) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        String str22 = str;
                        o oVar = oVar;
                        if (oVar != null) {
                            oVar.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.nn, com.thinkup.basead.o0.on.mmo));
                            return;
                        }
                        return;
                    }
                    om.o();
                    com.thinkup.core.express.o0.o.o(webView);
                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                    MraidWebView mraidWebView = mraidWebView;
                    if (mraidWebView != null) {
                        com.thinkup.basead.m.n.o0.o(str, mraidWebView);
                    }
                    AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                    String str3 = str;
                    o oVar2 = oVar;
                    if (oVar2 != null) {
                        oVar2.o();
                    }
                }

                @Override // com.thinkup.basead.mraid.m, com.thinkup.core.express.web.n
                public final void onReceivedError(WebView webView, int i, String str2, String str22) {
                    if (this.m) {
                        return;
                    }
                    this.m = true;
                    super.onReceivedError(webView, i, str2, str22);
                    com.thinkup.basead.o0.om omVarO = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, i + "_" + str2);
                    String str3 = str;
                    omVarO.n();
                    o oVar = oVar;
                    if (oVar != null) {
                        oVar.o(omVarO);
                    }
                }

                @Override // com.thinkup.basead.mraid.m, com.thinkup.core.express.web.n
                public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (this.m) {
                        return;
                    }
                    this.m = true;
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    com.thinkup.basead.o0.om omVarO = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, sslError != null ? sslError.toString() : "onReceivedSslError");
                    String str2 = str;
                    omVarO.n();
                    o oVar = oVar;
                    if (oVar != null) {
                        oVar.o(omVarO);
                    }
                }
            }

            public AnonymousClass1(ooo oooVar2, int i2, boolean z2, String str22, o oVar2, MraidWebView mraidWebView2, String str3) {
                oooVar = oooVar2;
                i = i2;
                z = z2;
                str = str22;
                oVar = oVar2;
                mraidWebView = mraidWebView2;
                str = str3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.thinkup.core.common.oo0.oo.o(oomVar, oooVar, i, z);
                String str3 = mo.o;
                o0 o0Var = new o0();
                mn mnVar = new mn(str);
                mnVar.o(new m() { // from class: com.thinkup.basead.mraid.mo.1.1
                    boolean m = false;

                    public C04911() {
                    }

                    @Override // com.thinkup.basead.mraid.m, com.thinkup.core.express.web.n
                    public final void onPageFinished(WebView webView, String str22) {
                        if (this.m) {
                            return;
                        }
                        this.m = true;
                        if ("about:blank".equals(str22)) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            String str222 = str;
                            o oVar2 = oVar;
                            if (oVar2 != null) {
                                oVar2.o(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.nn, com.thinkup.basead.o0.on.mmo));
                                return;
                            }
                            return;
                        }
                        om.o();
                        com.thinkup.core.express.o0.o.o(webView);
                        AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                        MraidWebView mraidWebView2 = mraidWebView;
                        if (mraidWebView2 != null) {
                            com.thinkup.basead.m.n.o0.o(str, mraidWebView2);
                        }
                        AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                        String str32 = str;
                        o oVar22 = oVar;
                        if (oVar22 != null) {
                            oVar22.o();
                        }
                    }

                    @Override // com.thinkup.basead.mraid.m, com.thinkup.core.express.web.n
                    public final void onReceivedError(WebView webView, int i2, String str22, String str222) {
                        if (this.m) {
                            return;
                        }
                        this.m = true;
                        super.onReceivedError(webView, i2, str22, str222);
                        com.thinkup.basead.o0.om omVarO = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, i2 + "_" + str22);
                        String str32 = str;
                        omVarO.n();
                        o oVar2 = oVar;
                        if (oVar2 != null) {
                            oVar2.o(omVarO);
                        }
                    }

                    @Override // com.thinkup.basead.mraid.m, com.thinkup.core.express.web.n
                    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                        if (this.m) {
                            return;
                        }
                        this.m = true;
                        super.onReceivedSslError(webView, sslErrorHandler, sslError);
                        com.thinkup.basead.o0.om omVarO = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, sslError != null ? sslError.toString() : "onReceivedSslError");
                        String str22 = str;
                        omVarO.n();
                        o oVar2 = oVar;
                        if (oVar2 != null) {
                            oVar2.o(omVarO);
                        }
                    }
                });
                mraidWebView.setWebViewClient(mnVar);
                mraidWebView.setObject(o0Var);
                mraidWebView.loadUrl(str);
            }
        });
    }
}
