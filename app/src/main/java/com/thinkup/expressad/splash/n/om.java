package com.thinkup.expressad.splash.n;

import android.content.Context;
import android.os.Handler;
import com.thinkup.expressad.splash.js.SplashJsUtils;
import com.thinkup.expressad.splash.view.TUSplashView;
import com.thinkup.expressad.splash.view.TUSplashWebview;

/* loaded from: classes7.dex */
public final class om extends m {
    public om(Context context, String str, String str2) {
        super(context, str, str2);
    }

    private void m0() {
        TUSplashWebview splashWebview;
        Handler handler;
        this.on = true;
        if (this.om > 0 && (handler = this.mm) != null) {
            handler.removeMessages(1);
        }
        TUSplashView tUSplashView = this.m;
        if (tUSplashView == null || (splashWebview = tUSplashView.getSplashWebview()) == null || splashWebview.isDestroyed()) {
            return;
        }
        SplashJsUtils.sendEventToH5(splashWebview, "onInstallAlertShow", "");
    }

    private void on() {
        TUSplashWebview splashWebview;
        Handler handler;
        this.on = false;
        if (this.om > 0 && (handler = this.mm) != null) {
            handler.removeMessages(1);
            this.mm.sendEmptyMessageDelayed(1, 1000L);
        }
        TUSplashView tUSplashView = this.m;
        if (tUSplashView == null || (splashWebview = tUSplashView.getSplashWebview()) == null || splashWebview.isDestroyed()) {
            return;
        }
        SplashJsUtils.sendEventToH5(splashWebview, "onInstallAlertHide", "");
    }

    @Override // com.thinkup.expressad.splash.n.m
    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var != null) {
            try {
                o0Var.oo0o();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
        m(o0Var);
    }
}
