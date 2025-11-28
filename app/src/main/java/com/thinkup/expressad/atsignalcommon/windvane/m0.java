package com.thinkup.expressad.atsignalcommon.windvane;

import android.text.TextUtils;

/* loaded from: classes7.dex */
public final class m0 extends com.thinkup.core.express.o0.o {
    private static m0 o = new m0();

    private m0() {
    }

    public static m0 o() {
        return o;
    }

    @Override // com.thinkup.core.express.o0.m
    public final void m(Object obj, String str) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (TextUtils.isEmpty(str)) {
                String.format("javascript:window.WindVane.onFailure(%s,'');", mVar.on);
            } else {
                str = com.thinkup.core.express.o0.o0.n(str);
            }
            String str2 = String.format("javascript:window.WindVane.onFailure(%s,'%s');", mVar.on, str);
            WindVaneWebView windVaneWebView = mVar.o;
            if (windVaneWebView == null || windVaneWebView.isDestroyed()) {
                return;
            }
            try {
                mVar.o.loadUrl(str2);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.thinkup.core.express.o0.m
    public final void o(Object obj, String str, String str2) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            String str3 = TextUtils.isEmpty(str2) ? String.format("javascript:window.WindVane.fireEvent('%s', '');", str) : String.format("javascript:window.WindVane.fireEvent('%s','%s');", str, com.thinkup.core.express.o0.o0.n(str2));
            WindVaneWebView windVaneWebView = mVar.o;
            if (windVaneWebView == null || windVaneWebView.isDestroyed()) {
                return;
            }
            try {
                mVar.o.loadUrl(str3);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.thinkup.core.express.o0.m
    public final void o(Object obj, String str) {
        String str2;
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (TextUtils.isEmpty(str)) {
                str2 = String.format("javascript:window.WindVane.onSuccess(%s,'');", mVar.on);
            } else {
                str2 = String.format("javascript:window.WindVane.onSuccess(%s,'%s');", mVar.on, com.thinkup.core.express.o0.o0.n(str));
            }
            WindVaneWebView windVaneWebView = mVar.o;
            if (windVaneWebView == null || windVaneWebView.isDestroyed()) {
                return;
            }
            try {
                mVar.o.loadUrl(str2);
            } catch (Exception e) {
                e.printStackTrace();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
