package com.thinkup.expressad.atsignalcommon.webEnvCheck;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.thinkup.core.express.web.m;

/* loaded from: classes7.dex */
public final class MBWebViewChecker {
    private static volatile Handler m;
    private static Boolean n;
    private static volatile Boolean o;

    public static boolean isWebViewAvailable(final Context context) {
        Boolean bool = Boolean.FALSE;
        n = bool;
        if (!bool.booleanValue()) {
            return true;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            if (o == null) {
                try {
                    o = Boolean.valueOf(m(context));
                } catch (Exception unused) {
                    o = Boolean.FALSE;
                }
            }
            if (o == null) {
                o = Boolean.FALSE;
            }
            return o.booleanValue();
        }
        if (o == null && m == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            m = handler;
            handler.post(new Runnable() { // from class: com.thinkup.expressad.atsignalcommon.webEnvCheck.MBWebViewChecker.1
                @Override // java.lang.Runnable
                public void run() {
                    if (MBWebViewChecker.o == null) {
                        try {
                            Boolean unused2 = MBWebViewChecker.o = Boolean.valueOf(MBWebViewChecker.m(context));
                        } catch (Exception unused3) {
                            Boolean unused4 = MBWebViewChecker.o = Boolean.FALSE;
                        }
                    }
                }
            });
        }
        if (o == null) {
            return true;
        }
        return o.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m(Context context) {
        WebView webView;
        try {
            webView = new WebView(context);
            webView.setWebViewClient(new m());
        } catch (Exception unused) {
            webView = null;
        }
        if (webView == null) {
            return false;
        }
        try {
            webView.destroy();
            return true;
        } catch (Exception unused2) {
            return true;
        }
    }

    private static void o(WebView webView) {
        try {
            webView.destroy();
        } catch (Exception unused) {
        }
    }
}
