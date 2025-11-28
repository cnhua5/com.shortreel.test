package com.thinkup.expressad.advanced.n;

import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.thinkup.expressad.advanced.js.NativeAdvancedJSBridgeImpl;
import com.thinkup.expressad.advanced.js.NativeAdvancedJsUtils;
import com.thinkup.expressad.advanced.view.TUNativeAdvancedView;
import com.thinkup.expressad.advanced.view.TUNativeAdvancedWebview;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class o0 {
    private static int m = 1;
    private static String o = "ResManager";

    /* renamed from: com.thinkup.expressad.advanced.n.o0$1 */
    public class AnonymousClass1 extends com.thinkup.expressad.atsignalcommon.m.m {
        final /* synthetic */ TUNativeAdvancedView m;
        final /* synthetic */ o n;

        public AnonymousClass1(TUNativeAdvancedView tUNativeAdvancedView, o oVar) {
            tUNativeAdvancedView = tUNativeAdvancedView;
            oVar = oVar;
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (!o0Var.oo0()) {
                com.thinkup.expressad.advanced.o.o0.o(o0Var.noo());
                tUNativeAdvancedView.setH5Ready(true);
            }
            NativeAdvancedJsUtils.fireOnJSBridgeConnected(webView);
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            tUNativeAdvancedView.setH5Ready(false);
            o oVar = oVar;
            if (oVar != null) {
                oVar.m();
            }
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            tUNativeAdvancedView.setH5Ready(false);
            o oVar = oVar;
            if (oVar != null) {
                oVar.m();
            }
        }

        @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
        public final void readyState(WebView webView, int i) {
            super.readyState(webView, i);
            if (i == 1) {
                com.thinkup.expressad.advanced.o.o0.o(o0Var.noo());
                tUNativeAdvancedView.setH5Ready(true);
            } else {
                tUNativeAdvancedView.setH5Ready(false);
            }
            o oVar = oVar;
            if (oVar != null) {
                oVar.o();
            }
        }
    }

    /* renamed from: com.thinkup.expressad.advanced.n.o0$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ String m;

        public AnonymousClass2(String str) {
            str = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            tUNativeAdvancedWebview.loadUrl(str);
        }
    }

    public interface o {
        void m();

        void o();
    }

    private static com.thinkup.expressad.foundation.o0.o0 o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (!TextUtils.isEmpty(o0Var.m()) || (!TextUtils.isEmpty(o0Var.n()) && o0Var.n().contains("<MBTPLMARK>"))) {
            o0Var.o(true);
            o0Var.m(false);
            return o0Var;
        }
        o0Var.o(false);
        o0Var.m(true);
        return o0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00da A[PHI: r1
  0x00da: PHI (r1v13 boolean) = (r1v12 boolean), (r1v12 boolean), (r1v12 boolean), (r1v15 boolean) binds: [B:84:0x0097, B:86:0x00a1, B:88:0x00a7, B:97:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean o(com.thinkup.expressad.advanced.view.TUNativeAdvancedView r10, com.thinkup.expressad.foundation.o0.o0 r11, java.lang.String r12, java.lang.String r13, int r14, com.thinkup.expressad.advanced.n.o0.o r15) {
        /*
            r7 = 0
            if (r11 == 0) goto Ldc
            r10.clearResState()
            java.lang.String r1 = r11.mnm()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            r8 = 1
            if (r1 != 0) goto L24
            com.thinkup.expressad.videocommon.m.n r1 = com.thinkup.expressad.videocommon.m.n.o()
            r2 = 298(0x12a, float:4.18E-43)
            boolean r3 = r11.on0()
            boolean r1 = r1.o(r2, r13, r3)
            if (r1 == 0) goto L22
            goto L25
        L22:
            r9 = r1
            goto L29
        L24:
            r1 = r8
        L25:
            r10.setVideoReady(r8)
            goto L22
        L29:
            java.lang.String r1 = r11.mo0()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L4e
            boolean r1 = r10.isEndCardReady()
            if (r1 != 0) goto L4e
            com.thinkup.expressad.videocommon.m.on r1 = com.thinkup.expressad.videocommon.m.on.o()
            java.lang.String r2 = r11.mo0()
            java.lang.String r1 = r1.m(r2)
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L4e
            r10.setEndCardReady(r8)
        L4e:
            java.lang.String r1 = r11.m()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L8e
            boolean r1 = r10.isH5Ready()
            if (r1 != 0) goto L8e
            com.thinkup.expressad.videocommon.m.on r1 = com.thinkup.expressad.videocommon.m.on.o()
            java.lang.String r2 = r11.m()
            java.lang.String r1 = r1.m(r2)
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L8b
            java.lang.String r2 = r11.noo()
            boolean r2 = com.thinkup.expressad.advanced.o.o0.m(r2)
            if (r2 == 0) goto L80
            r10.setH5Ready(r8)
            r1 = r7
            r9 = r8
            goto L8f
        L80:
            r0 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            o(r0, r1, r2, r3, r4, r5, r6)
            r1 = r8
            goto L8f
        L8b:
            r1 = r7
            r9 = r1
            goto L8f
        L8e:
            r1 = r7
        L8f:
            java.lang.String r2 = r11.m()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 == 0) goto Lda
            java.lang.String r2 = r11.n()
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto Lda
            boolean r2 = r10.isH5Ready()
            if (r2 != 0) goto Lda
            java.lang.String r2 = r11.n()
            java.lang.String r2 = o(r2)
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto Ldd
            java.lang.String r3 = r11.noo()
            boolean r3 = com.thinkup.expressad.advanced.o.o0.m(r3)
            if (r3 == 0) goto Lcf
            r10.setH5Ready(r8)
            boolean r2 = r11.m0n()
            if (r2 == 0) goto Lcd
            r10.setVideoReady(r8)
        Lcd:
            r7 = r8
            goto Ldd
        Lcf:
            r0 = r10
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r1 = r2
            r2 = r11
            o(r0, r1, r2, r3, r4, r5, r6)
            r1 = r8
        Lda:
            r7 = r9
            goto Ldd
        Ldc:
            r1 = r7
        Ldd:
            if (r7 == 0) goto Le4
            if (r1 != 0) goto Le4
            r15.o()
        Le4:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.advanced.n.o0.o(com.thinkup.expressad.advanced.view.TUNativeAdvancedView, com.thinkup.expressad.foundation.o0.o0, java.lang.String, java.lang.String, int, com.thinkup.expressad.advanced.n.o0$o):boolean");
    }

    private static void o(TUNativeAdvancedView tUNativeAdvancedView, String str, com.thinkup.expressad.foundation.o0.o0 o0Var, String str2, String str3, int i) {
        o(tUNativeAdvancedView, str, o0Var, str2, str3, i, null);
    }

    private static void o(TUNativeAdvancedView tUNativeAdvancedView, String str, com.thinkup.expressad.foundation.o0.o0 o0Var, String str2, String str3, int i, o oVar) {
        if (tUNativeAdvancedView == null || tUNativeAdvancedView.getAdvancedNativeWebview() == null) {
            return;
        }
        NativeAdvancedJSBridgeImpl nativeAdvancedJSBridgeImpl = new NativeAdvancedJSBridgeImpl(tUNativeAdvancedView.getContext(), str2, str3);
        ArrayList arrayList = new ArrayList();
        arrayList.add(o0Var);
        nativeAdvancedJSBridgeImpl.setCampaignList(arrayList);
        nativeAdvancedJSBridgeImpl.setAllowSkip(i);
        tUNativeAdvancedView.setAdvancedNativeJSBridgeImpl(nativeAdvancedJSBridgeImpl);
        TUNativeAdvancedWebview advancedNativeWebview = tUNativeAdvancedView.getAdvancedNativeWebview();
        System.currentTimeMillis();
        advancedNativeWebview.setWebViewListener(new com.thinkup.expressad.atsignalcommon.m.m() { // from class: com.thinkup.expressad.advanced.n.o0.1
            final /* synthetic */ TUNativeAdvancedView m;
            final /* synthetic */ o n;

            public AnonymousClass1(TUNativeAdvancedView tUNativeAdvancedView2, o oVar2) {
                tUNativeAdvancedView = tUNativeAdvancedView2;
                oVar = oVar2;
            }

            @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
            public final void onPageFinished(WebView webView, String str4) {
                super.onPageFinished(webView, str4);
                if (!o0Var.oo0()) {
                    com.thinkup.expressad.advanced.o.o0.o(o0Var.noo());
                    tUNativeAdvancedView.setH5Ready(true);
                }
                NativeAdvancedJsUtils.fireOnJSBridgeConnected(webView);
            }

            @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
            public final void onReceivedError(WebView webView, int i2, String str4, String str22) {
                super.onReceivedError(webView, i2, str4, str22);
                tUNativeAdvancedView.setH5Ready(false);
                o oVar2 = oVar;
                if (oVar2 != null) {
                    oVar2.m();
                }
            }

            @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
            public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                tUNativeAdvancedView.setH5Ready(false);
                o oVar2 = oVar;
                if (oVar2 != null) {
                    oVar2.m();
                }
            }

            @Override // com.thinkup.expressad.atsignalcommon.m.m, com.thinkup.core.express.web.n
            public final void readyState(WebView webView, int i2) {
                super.readyState(webView, i2);
                if (i2 == 1) {
                    com.thinkup.expressad.advanced.o.o0.o(o0Var.noo());
                    tUNativeAdvancedView.setH5Ready(true);
                } else {
                    tUNativeAdvancedView.setH5Ready(false);
                }
                o oVar2 = oVar;
                if (oVar2 != null) {
                    oVar2.o();
                }
            }
        });
        if (!advancedNativeWebview.isDestroyed()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.thinkup.expressad.advanced.n.o0.2
                final /* synthetic */ String m;

                public AnonymousClass2(String str4) {
                    str = str4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    tUNativeAdvancedWebview.loadUrl(str);
                }
            });
        } else {
            tUNativeAdvancedView2.setH5Ready(false);
        }
    }

    private static String o(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return "";
            }
            return "file:///" + file.getAbsolutePath();
        } finally {
            try {
            } catch (Exception e) {
            }
        }
    }

    public static boolean o(TUNativeAdvancedView tUNativeAdvancedView, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (tUNativeAdvancedView == null) {
            return false;
        }
        boolean zIsVideoReady = !TextUtils.isEmpty(o0Var.mnm()) ? tUNativeAdvancedView.isVideoReady() : true;
        if (zIsVideoReady && !TextUtils.isEmpty(o0Var.m())) {
            zIsVideoReady = com.thinkup.expressad.advanced.o.o0.m(o0Var.noo());
            o0Var.noo();
        }
        if (zIsVideoReady && TextUtils.isEmpty(o0Var.m()) && !TextUtils.isEmpty(o0Var.n())) {
            zIsVideoReady = com.thinkup.expressad.advanced.o.o0.m(o0Var.noo());
        }
        boolean z = (TextUtils.isEmpty(o0Var.m()) && TextUtils.isEmpty(o0Var.n())) ? false : zIsVideoReady;
        return (!z || TextUtils.isEmpty(o0Var.mo0())) ? z : tUNativeAdvancedView.isEndCardReady();
    }
}
