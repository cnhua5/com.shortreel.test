package com.thinkup.basead.webtemplet;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.thinkup.basead.webtemplet.m.o;
import com.thinkup.core.common.n.o0n;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public class on implements com.thinkup.basead.webtemplet.adformat.n {
    protected Context n;
    protected Pattern o;
    protected WTWebView o0;
    protected Handler oo;
    private final String om = on.class.getSimpleName();
    protected final int m = 1;

    /* renamed from: com.thinkup.basead.webtemplet.on$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ oo o;

        public AnonymousClass1(oo ooVar) {
            this.o = ooVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                oo ooVar = this.o;
                Object obj = ooVar.m;
                o.om omVar = ooVar.n;
                if (omVar == null || obj == null) {
                    return;
                }
                omVar.o(obj, ooVar, TextUtils.isEmpty(ooVar.om) ? JsonUtils.EMPTY_JSON : this.o.om);
            } catch (Throwable unused) {
            }
        }
    }

    public on(WTWebView wTWebView) {
        this.n = wTWebView != null ? wTWebView.getContext().getApplicationContext() : o0n.m().on();
        this.o0 = wTWebView;
    }

    @Override // com.thinkup.basead.webtemplet.adformat.n
    public final oo m(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = this.o.matcher(str);
        if (matcher.matches()) {
            oo ooVar = new oo();
            int iGroupCount = matcher.groupCount();
            if (iGroupCount >= 5) {
                ooVar.om = matcher.group(5);
            }
            if (iGroupCount >= 3) {
                ooVar.o0 = matcher.group(1);
                ooVar.on = matcher.group(2);
                ooVar.oo = matcher.group(3);
                ooVar.o = this.o0;
                return ooVar;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    @Override // com.thinkup.basead.webtemplet.adformat.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(java.lang.String r6) {
        /*
            r5 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto L8
            goto L97
        L8:
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r1 = 0
            if (r0 != 0) goto L49
            java.util.regex.Pattern r0 = r5.o
            java.util.regex.Matcher r6 = r0.matcher(r6)
            boolean r0 = r6.matches()
            if (r0 == 0) goto L49
            com.thinkup.basead.webtemplet.oo r0 = new com.thinkup.basead.webtemplet.oo
            r0.<init>()
            int r2 = r6.groupCount()
            r3 = 5
            if (r2 < r3) goto L2d
            java.lang.String r3 = r6.group(r3)
            r0.om = r3
        L2d:
            r3 = 3
            if (r2 < r3) goto L49
            r2 = 1
            java.lang.String r2 = r6.group(r2)
            r0.o0 = r2
            r2 = 2
            java.lang.String r2 = r6.group(r2)
            r0.on = r2
            java.lang.String r6 = r6.group(r3)
            r0.oo = r6
            com.thinkup.basead.webtemplet.WTWebView r6 = r5.o0
            r0.o = r6
            goto L4a
        L49:
            r0 = r1
        L4a:
            if (r0 != 0) goto L4d
            goto L97
        L4d:
            java.lang.String r6 = r0.om
            com.thinkup.core.common.ooo.mn.m(r6)
            com.thinkup.basead.webtemplet.WTWebView r6 = r0.o
            if (r6 != 0) goto L57
            goto L5d
        L57:
            java.lang.String r1 = r0.o0
            java.lang.Object r1 = r6.getJsObject(r1)
        L5d:
            if (r1 != 0) goto L60
            goto L97
        L60:
            android.content.Context r6 = r5.n     // Catch: java.lang.Throwable -> L97
            java.lang.ClassLoader r6 = r6.getClassLoader()     // Catch: java.lang.Throwable -> L97
            java.lang.Class r2 = r1.getClass()     // Catch: java.lang.Throwable -> L97
            java.lang.String r2 = r2.getName()     // Catch: java.lang.Throwable -> L97
            com.thinkup.basead.webtemplet.m.o$n r6 = com.thinkup.basead.webtemplet.m.o.o(r6, r2)     // Catch: java.lang.Throwable -> L97
            java.lang.String r2 = r0.oo     // Catch: java.lang.Throwable -> L97
            java.lang.Class<java.lang.Object> r3 = java.lang.Object.class
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.Class[] r3 = new java.lang.Class[]{r3, r4}     // Catch: java.lang.Throwable -> L97
            com.thinkup.basead.webtemplet.m.o$om r6 = r6.o(r2, r3)     // Catch: java.lang.Throwable -> L97
            r6.o()     // Catch: java.lang.Throwable -> L97
            boolean r2 = r1 instanceof com.thinkup.basead.webtemplet.o0     // Catch: java.lang.Throwable -> L97
            if (r2 == 0) goto L97
            r0.n = r6     // Catch: java.lang.Throwable -> L97
            r0.m = r1     // Catch: java.lang.Throwable -> L97
            com.thinkup.core.common.n.o0n r6 = com.thinkup.core.common.n.o0n.m()     // Catch: java.lang.Throwable -> L97
            com.thinkup.basead.webtemplet.on$1 r1 = new com.thinkup.basead.webtemplet.on$1     // Catch: java.lang.Throwable -> L97
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L97
            r6.m(r1)     // Catch: java.lang.Throwable -> L97
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.basead.webtemplet.on.n(java.lang.String):void");
    }

    @Override // com.thinkup.basead.webtemplet.adformat.n
    public final WebView o() {
        return this.o0;
    }

    @Override // com.thinkup.basead.webtemplet.adformat.n
    public final void o(WTWebView wTWebView) {
        this.o0 = wTWebView;
    }

    @Override // com.thinkup.basead.webtemplet.adformat.n
    public final boolean o(String str) {
        if (!m0.o(str)) {
            return false;
        }
        this.o = m0.m(str);
        return true;
    }

    @Override // com.thinkup.basead.webtemplet.adformat.n
    public final void o(Pattern pattern) {
        this.o = pattern;
    }

    private void o(oo ooVar) {
        WTWebView wTWebView = ooVar.o;
        Object jsObject = wTWebView == null ? null : wTWebView.getJsObject(ooVar.o0);
        if (jsObject == null) {
            return;
        }
        try {
            o.om omVarO = com.thinkup.basead.webtemplet.m.o.o(this.n.getClassLoader(), jsObject.getClass().getName()).o(ooVar.oo, Object.class, String.class);
            omVarO.o();
            if (jsObject instanceof o0) {
                ooVar.n = omVarO;
                ooVar.m = jsObject;
                o0n.m().m(new AnonymousClass1(ooVar));
            }
        } catch (Throwable unused) {
        }
    }

    private void m(oo ooVar) {
        o0n.m().m(new AnonymousClass1(ooVar));
    }
}
