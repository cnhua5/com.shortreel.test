package com.thinkup.expressad.splash.view;

import android.content.Context;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;

/* loaded from: classes7.dex */
public class TUSplashWebview extends WindVaneWebView {
    private static final String o0 = "TUSplashWebview";
    private String oo;

    public TUSplashWebview(Context context) {
        super(context);
        setBackgroundColor(0);
    }

    public void finishAdSession() {
    }

    public String getRequestId() {
        return this.oo;
    }

    public void setRequestId(String str) {
        this.oo = str;
    }
}
