package com.thinkup.basead.webtemplet;

import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.ooo;

/* loaded from: classes7.dex */
public class n0 {
    public static final int m = 2;
    public static final int n = -999;
    public static final int o = 1;
    private static final String o0 = "n0";

    public interface o {
        void o();

        void o(com.thinkup.basead.o0.om omVar);
    }

    public static void o(final String str, final String str2, final WTWebView wTWebView, final o oVar, final ooo oooVar, final oom oomVar, final int i, final Object obj) {
        if (wTWebView == null) {
            com.thinkup.basead.o0.om omVarO = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, "wtWebView is null");
            omVarO.n();
            oVar.o(omVarO);
        } else {
            if (obj == null) {
                com.thinkup.basead.o0.om omVarO2 = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, "h5 template not support this format");
                omVarO2.n();
                oVar.o(omVarO2);
            }
            o0n.m().m(new Runnable() { // from class: com.thinkup.basead.webtemplet.n0.1
                @Override // java.lang.Runnable
                public final void run() {
                    String unused = n0.o0;
                    wTWebView.initData(oooVar, oomVar, i == 1);
                    wTWebView.setWebViewListener(new m() { // from class: com.thinkup.basead.webtemplet.n0.1.1
                        boolean o = false;

                        @Override // com.thinkup.basead.webtemplet.m, com.thinkup.basead.webtemplet.n
                        public final void m(WebView webView) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            if (i == 1) {
                                com.thinkup.basead.m.n.o0.o(str, wTWebView);
                            }
                            if (this.o) {
                                return;
                            }
                            this.o = true;
                            String unused2 = n0.o0;
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            String str3 = str2;
                            o oVar2 = oVar;
                            if (oVar2 != null) {
                                oVar2.o();
                            }
                        }

                        @Override // com.thinkup.basead.webtemplet.m, com.thinkup.basead.webtemplet.n
                        public final void o(WebView webView) {
                            super.o(webView);
                            if (this.o) {
                                return;
                            }
                            this.o = true;
                            wTWebView.release();
                            com.thinkup.basead.o0.om omVarO3 = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, "onRenderProcessGone");
                            String unused2 = n0.o0;
                            String str3 = str2;
                            omVarO3.n();
                            o oVar2 = oVar;
                            if (oVar2 != null) {
                                oVar2.o(omVarO3);
                            }
                        }

                        @Override // com.thinkup.basead.webtemplet.m, com.thinkup.basead.webtemplet.n
                        public final void o(WebView webView, int i2, String str3, String str4) {
                            com.thinkup.basead.o0.om omVarO3;
                            if (this.o) {
                                return;
                            }
                            this.o = true;
                            wTWebView.release();
                            super.o(webView, i2, str3, str4);
                            if (i2 == -999) {
                                omVarO3 = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.ooo, i2 + "_" + str3);
                            } else {
                                omVarO3 = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, i2 + "_" + str3);
                            }
                            String unused2 = n0.o0;
                            String str5 = str2;
                            omVarO3.n();
                            o oVar2 = oVar;
                            if (oVar2 != null) {
                                oVar2.o(omVarO3);
                            }
                        }

                        @Override // com.thinkup.basead.webtemplet.m, com.thinkup.basead.webtemplet.n
                        public final void o(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                            if (this.o) {
                                return;
                            }
                            this.o = true;
                            wTWebView.release();
                            super.o(webView, sslErrorHandler, sslError);
                            com.thinkup.basead.o0.om omVarO3 = com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.m, sslError != null ? sslError.toString() : "onReceivedSslError");
                            String unused2 = n0.o0;
                            String str3 = str2;
                            omVarO3.n();
                            o oVar2 = oVar;
                            if (oVar2 != null) {
                                oVar2.o(omVarO3);
                            }
                        }
                    });
                    Object obj2 = obj;
                    if (obj2 instanceof com.thinkup.basead.webtemplet.adformat.oo) {
                        ((com.thinkup.basead.webtemplet.adformat.oo) obj2).o(oooVar, oomVar);
                    }
                    wTWebView.setJsCommunicationObject(obj);
                    wTWebView.loadUrl(str2);
                }
            });
        }
    }
}
