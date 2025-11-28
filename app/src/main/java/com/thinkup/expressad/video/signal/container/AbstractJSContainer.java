package com.thinkup.expressad.video.signal.container;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.video.signal.factory.IJSFactory;
import com.thinkup.expressad.video.signal.factory.o;
import com.thinkup.expressad.video.signal.m;
import com.thinkup.expressad.video.signal.mm;
import com.thinkup.expressad.video.signal.mo;
import com.thinkup.expressad.video.signal.on;
import com.thinkup.expressad.video.signal.oo;
import com.thinkup.expressad.videocommon.n.n;
import com.thinkup.expressad.videocommon.o;
import com.thinkup.expressad.videocommon.oo.o0;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class AbstractJSContainer extends FrameLayout implements IJSFactory {
    protected static final String mn = "AbstractJSContainer";
    private int m;
    protected Activity n0;
    protected String nm;
    protected o0 nn;
    protected String no;
    private int o;
    protected String o00;
    protected String o0m;
    protected int o0n;
    protected n o0o;
    protected int om0;
    protected IJSFactory omm;
    protected boolean omo;
    protected boolean oo0;
    protected int oom;
    protected int oon;
    protected boolean ooo;

    public AbstractJSContainer(Context context) {
        super(context);
        this.o = 0;
        this.m = 1;
        this.o0n = 2;
        this.oo0 = false;
        this.ooo = false;
        this.omo = false;
        this.omm = new o();
    }

    private static void m(Object obj, String str) {
        m0.o().o(obj, Base64.encodeToString(str.getBytes(), 2));
    }

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public com.thinkup.expressad.video.signal.o getActivityProxy() {
        return this.omm.getActivityProxy();
    }

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public mo getIJSRewardVideoV1() {
        return this.omm.getIJSRewardVideoV1();
    }

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public m getJSBTModule() {
        return this.omm.getJSBTModule();
    }

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public com.thinkup.expressad.video.signal.n getJSCommon() {
        return this.omm.getJSCommon();
    }

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public oo getJSContainerModule() {
        return this.omm.getJSContainerModule();
    }

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public on getJSNotifyProxy() {
        return this.omm.getJSNotifyProxy();
    }

    @Override // com.thinkup.expressad.video.signal.factory.IJSFactory
    public mm getJSVideoModule() {
        return this.omm.getJSVideoModule();
    }

    public String getPlacementId() {
        return this.nm;
    }

    public String getUnitId() {
        return this.no;
    }

    public final int n(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        com.thinkup.expressad.video.signal.o.mm mmVarM = m(o0Var);
        if (mmVarM != null) {
            return mmVarM.o0();
        }
        return 0;
    }

    public final void o(Object obj) {
        m0.o().o(obj, o(this.o));
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (getJSCommon().on()) {
            getActivityProxy().o(configuration);
        }
    }

    public void onDestroy() {
        if (getJSCommon().on()) {
            getActivityProxy().n();
        }
    }

    public void onPause() {
        if (getJSCommon().on()) {
            getActivityProxy().o();
        }
        getActivityProxy().o(1);
    }

    public void onRestart() {
        if (getJSCommon().on()) {
            getActivityProxy();
        }
        getActivityProxy().o(4);
    }

    public void onResume() {
        if (com.thinkup.expressad.foundation.om.m.n) {
            return;
        }
        if (getJSCommon().on()) {
            getActivityProxy().m();
        }
        getActivityProxy().o(0);
    }

    public void onStart() {
        if (getJSCommon().on()) {
            getActivityProxy();
        }
        getActivityProxy().o(2);
    }

    public void onStop() {
        if (getJSCommon().on()) {
            getActivityProxy();
        }
        getActivityProxy().o(3);
    }

    public void registerJsFactory(IJSFactory iJSFactory) {
        this.omm = iJSFactory;
    }

    public void setActivity(Activity activity) {
        this.n0 = activity;
    }

    public void setBidCampaign(boolean z) {
        this.ooo = z;
    }

    public void setBigOffer(boolean z) {
        this.omo = z;
    }

    public void setIV(boolean z) {
        this.oo0 = z;
    }

    public void setIVRewardEnable(int i, int i2, int i3) {
        this.oom = i;
        this.oon = i2;
        this.om0 = i3;
    }

    public void setMute(int i) {
        this.o0n = i;
    }

    public void setPlacementId(String str) {
        this.nm = str;
    }

    public void setReward(n nVar) {
        this.o0o = nVar;
    }

    public void setRewardId(String str) {
        this.o0m = str;
    }

    public void setRewardUnitSetting(o0 o0Var) {
        this.nn = o0Var;
    }

    public void setUnitId(String str) {
        this.no = str;
    }

    public void setUserId(String str) {
        this.o00 = str;
    }

    private void m(Object obj) {
        m0.o().m(obj, o(this.m));
    }

    public static void o(Object obj, String str) {
        m0.o().m(obj, Base64.encodeToString(str.getBytes(), 2));
    }

    private static void o(WindVaneWebView windVaneWebView, String str, String str2) {
        m0.o();
        com.thinkup.core.express.o0.o.o((WebView) windVaneWebView, str, Base64.encodeToString(str2.getBytes(), 2));
    }

    public final com.thinkup.expressad.video.signal.o.mm m(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var == null) {
            return null;
        }
        o.C0600o c0600oO = com.thinkup.expressad.videocommon.o.o(this.oo0 ? 287 : 94, o0Var);
        if (c0600oO != null && c0600oO.n()) {
            WindVaneWebView windVaneWebViewO = c0600oO.o();
            if (windVaneWebViewO.getObject() instanceof com.thinkup.expressad.video.signal.o.mm) {
                return (com.thinkup.expressad.video.signal.o.mm) windVaneWebViewO.getObject();
            }
        }
        return null;
    }

    public final String n() {
        o0 o0Var;
        if (TextUtils.isEmpty(this.nm) && (o0Var = this.nn) != null && !TextUtils.isEmpty(o0Var.mmo())) {
            return this.nn.mmo();
        }
        return this.nm;
    }

    private static String o(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string)) {
                return Base64.encodeToString(string.getBytes(), 2);
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public AbstractJSContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o = 0;
        this.m = 1;
        this.o0n = 2;
        this.oo0 = false;
        this.ooo = false;
        this.omo = false;
        this.omm = new com.thinkup.expressad.video.signal.factory.o();
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private boolean m(int i) {
        try {
            if (i == 1) {
                this.n0.setRequestedOrientation(12);
                return true;
            }
            if (i != 2) {
                return false;
            }
            this.n0.setRequestedOrientation(11);
            return true;
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    public void o(String str) {
        Activity activity = this.n0;
        if (activity != null) {
            activity.finish();
        }
    }

    public final void o(o0 o0Var, com.thinkup.expressad.foundation.o0.o0 o0Var2) {
        o0.n nVarMm0;
        if (n(o0Var2) == 1) {
            return;
        }
        if (((o0Var2 == null || (nVarMm0 = o0Var2.mm0()) == null) ? false : m(nVarMm0.n())) || o0Var == null) {
            return;
        }
        m(this.nn.m());
    }
}
