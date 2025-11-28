package com.thinkup.basead.mraid;

import android.content.Context;
import android.text.TextUtils;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class m0 {
    protected static final String o = "MraidJSBridge";
    public static int o0 = 1500;
    protected Context m;
    protected MraidBaseWebView n;
    private com.thinkup.core.express.m.m oo;

    private void o0(String str) {
        String str2;
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(this.n, MRAIDPresenter.SET_ORIENTATION_PROPERTIES);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("allowOrientationChange");
            String strOptString2 = jSONObject.optString("forceOrientation");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || this.oo == null) {
                return;
            }
            strOptString.toLowerCase().equals("true");
            String lowerCase = strOptString2.toLowerCase();
            int iHashCode = lowerCase.hashCode();
            if (iHashCode == 729267099) {
                str2 = "portrait";
            } else if (iHashCode != 1430647483) {
                return;
            } else {
                str2 = "landscape";
            }
            lowerCase.equals(str2);
        } catch (Throwable unused) {
        }
    }

    public final void m() {
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(this.n, "unload");
        try {
            com.thinkup.core.express.m.m mVar = this.oo;
            if (mVar != null) {
                mVar.unload();
            }
        } catch (Throwable unused) {
        }
    }

    public final void n(String str) {
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(this.n, "expand");
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("url");
            String strOptString2 = jSONObject.optString("shouldUseCustomClose");
            if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2) || this.oo == null) {
                return;
            }
            this.oo.expand(strOptString, strOptString2.toLowerCase().equals("true"));
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o(Context context, MraidBaseWebView mraidBaseWebView) {
        this.m = context;
        this.n = mraidBaseWebView;
        try {
            if (context instanceof com.thinkup.core.express.m.m) {
                this.oo = (com.thinkup.core.express.m.m) context;
                return;
            }
            if (mraidBaseWebView.getObject() != null && (mraidBaseWebView.getObject() instanceof com.thinkup.core.express.m.m)) {
                this.oo = (com.thinkup.core.express.m.m) mraidBaseWebView.getObject();
            }
            if (mraidBaseWebView.getMraidObject() == null || !(mraidBaseWebView.getMraidObject() instanceof com.thinkup.core.express.m.m)) {
                return;
            }
            this.oo = (com.thinkup.core.express.m.m) mraidBaseWebView.getMraidObject();
        } catch (Exception unused) {
        }
    }

    public final void m(String str) {
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(this.n, "useCustomClose");
        try {
            String strOptString = new JSONObject(str).optString("shouldUseCustomClose");
            if (TextUtils.isEmpty(strOptString) || this.oo == null) {
                return;
            }
            this.oo.useCustomClose(strOptString.toLowerCase().equals("true"));
        } catch (Throwable unused) {
        }
    }

    public final void o(String str) {
        MraidBaseWebView mraidBaseWebView = this.n;
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(mraidBaseWebView, "open");
        try {
            String strOptString = new JSONObject(str).optString("url");
            if (this.oo == null || TextUtils.isEmpty(strOptString)) {
                return;
            }
            this.oo.open(strOptString);
        } catch (Throwable unused) {
        }
    }

    public final void o() {
        com.thinkup.core.express.m.o.o();
        com.thinkup.core.express.m.o.o(this.n, "close");
        try {
            com.thinkup.core.express.m.m mVar = this.oo;
            if (mVar != null) {
                mVar.close();
            }
        } catch (Throwable unused) {
        }
    }
}
