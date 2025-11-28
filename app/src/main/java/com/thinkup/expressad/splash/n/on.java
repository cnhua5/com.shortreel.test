package com.thinkup.expressad.splash.n;

import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.thinkup.expressad.splash.js.SplashJSBridgeImpl;
import com.thinkup.expressad.splash.js.SplashJsUtils;
import com.thinkup.expressad.splash.view.TUSplashView;
import com.thinkup.expressad.splash.view.TUSplashWebview;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class on {
    private static final String o = "WebViewRenderManager";
    private boolean m;
    private boolean n;

    /* renamed from: com.thinkup.expressad.splash.n.on$1 */
    public class AnonymousClass1 extends com.thinkup.expressad.atsignalcommon.m.m {
        final /* synthetic */ TUSplashView m;
        final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 n;
        final /* synthetic */ m o;

        public AnonymousClass1(m mVar, TUSplashView tUSplashView, com.thinkup.expressad.foundation.o0.o0 o0Var) {
            mVar = mVar;
            tUSplashView = tUSplashView;
            o0Var = o0Var;
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            m mVar = mVar;
            if (mVar != null) {
                mVar.o();
            }
            on.o(on.this);
            if (!o0Var.oo0()) {
                tUSplashView.setH5Ready(true);
            }
            SplashJsUtils.fireOnJSBridgeConnected(webView);
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            m mVar = mVar;
            if (mVar != null) {
                mVar.o(str);
            }
            on.this.o();
            tUSplashView.setH5Ready(false);
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            m mVar = mVar;
            if (mVar != null) {
                mVar.o(sslError.toString());
            }
            on.this.o();
            tUSplashView.setH5Ready(false);
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void readyState(WebView webView, int i) {
            super.readyState(webView, i);
            m mVar = mVar;
            if (mVar != null) {
                mVar.o(i);
            }
            if (i == 1) {
                on.this.m = true;
                tUSplashView.setH5Ready(true);
            } else {
                on.this.m = false;
                tUSplashView.setH5Ready(false);
            }
        }
    }

    public interface m {
        void o();

        void o(int i);

        void o(String str);
    }

    public static class n {
        private String m;
        private com.thinkup.expressad.foundation.o0.o0 n;
        private String o;
        private String o0;
        private int om;
        private boolean on;
        private boolean oo;

        private boolean on() {
            return this.on;
        }

        public final String m() {
            return this.o;
        }

        public final String n() {
            return this.m;
        }

        public final void o(boolean z) {
            this.on = z;
        }

        public final com.thinkup.expressad.foundation.o0.o0 o0() {
            return this.n;
        }

        public final int om() {
            return this.om;
        }

        public final boolean oo() {
            return this.oo;
        }

        public final void m(String str) {
            this.o = str;
        }

        public final void n(String str) {
            this.m = str;
        }

        public final String o() {
            return this.o0;
        }

        public final void m(boolean z) {
            this.oo = z;
        }

        public final void o(String str) {
            this.o0 = str;
        }

        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
            this.n = o0Var;
        }

        public final void o(int i) {
            this.om = i;
        }
    }

    public static class o {
        private static final on o = new on((byte) 0);
    }

    public /* synthetic */ on(byte b) {
        this();
    }

    private static on m() {
        return o.o;
    }

    public static /* synthetic */ boolean o(on onVar) {
        onVar.n = true;
        return true;
    }

    private on() {
        this.m = false;
        this.n = false;
    }

    public final void o() {
        this.m = false;
        this.n = false;
    }

    public final void o(TUSplashView tUSplashView, n nVar, m mVar) {
        String strNoo;
        if (tUSplashView != null) {
            String strN = nVar.n();
            String strM = nVar.m();
            com.thinkup.expressad.foundation.o0.o0 o0VarO0 = nVar.o0();
            String strO = nVar.o();
            boolean zOo = nVar.oo();
            int iOm = nVar.om();
            TUSplashWebview splashWebview = tUSplashView.getSplashWebview();
            if (splashWebview == null) {
                return;
            }
            SplashJSBridgeImpl splashJSBridgeImpl = new SplashJSBridgeImpl(tUSplashView.getContext(), strM, strN);
            ArrayList arrayList = new ArrayList();
            arrayList.add(o0VarO0);
            splashJSBridgeImpl.setCampaignList(arrayList);
            splashJSBridgeImpl.setAllowSkip(zOo ? 1 : 0);
            splashJSBridgeImpl.setCountdownS(iOm);
            tUSplashView.setSplashJSBridgeImpl(splashJSBridgeImpl);
            if (TextUtils.isEmpty(o0VarO0.noo())) {
                strNoo = o0VarO0.non();
            } else {
                strNoo = o0VarO0.noo();
            }
            String requestId = splashWebview.getRequestId();
            if (!TextUtils.isEmpty(requestId) && requestId.equals(strNoo) && (this.m || this.n)) {
                tUSplashView.setH5Ready(true);
                if (mVar != null) {
                    mVar.o(1);
                    return;
                }
                return;
            }
            o();
            splashWebview.setRequestId(strNoo);
            System.currentTimeMillis();
            splashWebview.setWebViewListener(new com.thinkup.expressad.atsignalcommon.m.m() { // from class: com.thinkup.expressad.splash.n.on.1
                final /* synthetic */ TUSplashView m;
                final /* synthetic */ com.thinkup.expressad.foundation.o0.o0 n;
                final /* synthetic */ m o;

                public AnonymousClass1(m mVar2, TUSplashView tUSplashView2, com.thinkup.expressad.foundation.o0.o0 o0VarO02) {
                    mVar = mVar2;
                    tUSplashView = tUSplashView2;
                    o0Var = o0VarO02;
                }

                @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
                public final void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    m mVar2 = mVar;
                    if (mVar2 != null) {
                        mVar2.o();
                    }
                    on.o(on.this);
                    if (!o0Var.oo0()) {
                        tUSplashView.setH5Ready(true);
                    }
                    SplashJsUtils.fireOnJSBridgeConnected(webView);
                }

                @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
                public final void onReceivedError(WebView webView, int i, String str, String str2) {
                    super.onReceivedError(webView, i, str, str2);
                    m mVar2 = mVar;
                    if (mVar2 != null) {
                        mVar2.o(str);
                    }
                    on.this.o();
                    tUSplashView.setH5Ready(false);
                }

                @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
                public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                    m mVar2 = mVar;
                    if (mVar2 != null) {
                        mVar2.o(sslError.toString());
                    }
                    on.this.o();
                    tUSplashView.setH5Ready(false);
                }

                @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
                public final void readyState(WebView webView, int i) {
                    super.readyState(webView, i);
                    m mVar2 = mVar;
                    if (mVar2 != null) {
                        mVar2.o(i);
                    }
                    if (i == 1) {
                        on.this.m = true;
                        tUSplashView.setH5Ready(true);
                    } else {
                        on.this.m = false;
                        tUSplashView.setH5Ready(false);
                    }
                }
            });
            if (!splashWebview.isDestroyed()) {
                splashWebview.loadUrl(strO);
            } else {
                tUSplashView2.setH5Ready(false);
            }
        }
    }
}
