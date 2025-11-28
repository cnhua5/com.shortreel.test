package com.thinkup.expressad.atsignalcommon.windvane;

import android.text.TextUtils;

/* loaded from: classes7.dex */
public final class om extends o {
    private static om o = new om();

    private om() {
    }

    public static om o() {
        return o;
    }

    @Override // com.thinkup.core.express.o0.m
    public final void o(Object obj, String str) {
        String str2;
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (TextUtils.isEmpty(str)) {
                str2 = String.format("javascript:window.OW.onSuccess(%s,'');", mVar.on);
            } else {
                str2 = String.format("javascript:window.OW.onSuccess(%s,'%s');", mVar.on, com.thinkup.core.express.o0.o0.n(str));
            }
            WindVaneWebView windVaneWebView = mVar.o;
            if (windVaneWebView != null) {
                try {
                    windVaneWebView.loadUrl(str2);
                } catch (Exception e) {
                    e.printStackTrace();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }
}
