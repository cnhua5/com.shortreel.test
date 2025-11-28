package com.thinkup.basead.webtemplet.o;

import android.text.TextUtils;
import android.webkit.WebView;
import com.thinkup.basead.webtemplet.WTWebView;
import com.thinkup.basead.webtemplet.m0;
import com.thinkup.basead.webtemplet.oo;
import com.thinkup.core.common.n.o0n;

/* loaded from: classes7.dex */
public class n implements o {
    private static volatile n m;
    private final String o = n.class.getSimpleName();

    private n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(Object obj, String str, String str2) {
        oo ooVar = (oo) obj;
        WTWebView wTWebView = ooVar.o;
        if (wTWebView == null || wTWebView.isDestroyed()) {
            return;
        }
        try {
            ooVar.o.loadUrl(o(str, str2));
        } catch (Throwable th) {
            o(str, th);
        }
    }

    public static n o() {
        if (m == null) {
            synchronized (n.class) {
                try {
                    if (m == null) {
                        m = new n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(WebView webView, String str, String str2) {
        try {
            if ((webView instanceof WTWebView) && ((WTWebView) webView).isDestroyed()) {
                return;
            }
            webView.loadUrl(o(str, str2));
        } catch (Throwable th) {
            o(str, th);
        }
    }

    private static String o(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return String.format("javascript:window.ATWebTPL.fireEvent('%s', '');", str);
        }
        return String.format("javascript:window.ATWebTPL.fireEvent('%s','%s');", str, m0.oo(str2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m(oo ooVar, String str) {
        WTWebView wTWebView = ooVar.o;
        if (wTWebView == null || wTWebView.isDestroyed()) {
            return;
        }
        try {
            ooVar.o.loadUrl(str);
        } catch (Throwable th) {
            o("callSuccess", th);
        }
    }

    @Override // com.thinkup.basead.webtemplet.o.o
    public final void o(final Object obj, final String str, final String str2) {
        if (!(obj instanceof oo) || TextUtils.isEmpty(str)) {
            return;
        }
        o0n.m().m(new Runnable() { // from class: O00O0͙O00O0͙ͩ.oOoooĚoOoooюĚ
            @Override // java.lang.Runnable
            public final void run() {
                this.f40oOOoooOOoo.m(obj, str, str2);
            }
        });
    }

    @Override // com.thinkup.basead.webtemplet.o.o
    public final void m(Object obj, String str) {
        final String str2;
        if (obj instanceof oo) {
            final oo ooVar = (oo) obj;
            if (TextUtils.isEmpty(str)) {
                str2 = String.format("javascript:window.ATWebTPL.onFailure('%s','');", ooVar.on);
            } else {
                str2 = String.format("javascript:window.ATWebTPL.onFailure('%s','%s');", ooVar.on, m0.oo(str));
            }
            o0n.m().m(new Runnable() { // from class: O00O0͙O00O0͙ͩ.oOOooşoOOooವş
                @Override // java.lang.Runnable
                public final void run() {
                    this.f29oOOoooOOoo.o(ooVar, str2);
                }
            });
        }
    }

    public final void o(final WebView webView, final String str, final String str2) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        o0n.m().m(new Runnable() { // from class: O00O0͙O00O0͙ͩ.oOoOŞoOoO๓Ş
            @Override // java.lang.Runnable
            public final void run() {
                this.f33oOOoooOOoo.m(webView, str, str2);
            }
        });
    }

    @Override // com.thinkup.basead.webtemplet.o.o
    public final void o(Object obj, String str) {
        final String str2;
        if (obj instanceof oo) {
            final oo ooVar = (oo) obj;
            if (TextUtils.isEmpty(str)) {
                str2 = String.format("javascript:window.ATWebTPL.onSuccess('%s','');", ooVar.on);
            } else {
                str2 = String.format("javascript:window.ATWebTPL.onSuccess('%s','%s');", ooVar.on, m0.oo(str));
            }
            o0n.m().m(new Runnable() { // from class: O00O0͙O00O0͙ͩ.oOooOęoOooOၑę
                @Override // java.lang.Runnable
                public final void run() {
                    this.f36oOOoooOOoo.m(ooVar, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(oo ooVar, String str) {
        WTWebView wTWebView = ooVar.o;
        if (wTWebView == null || wTWebView.isDestroyed()) {
            return;
        }
        try {
            ooVar.o.loadUrl(str);
        } catch (Throwable th) {
            o("callFailure", th);
        }
    }

    private static void o(String str, Throwable th) {
        th.getMessage();
    }
}
