package com.thinkup.expressad.video.signal.factory;

import android.app.Activity;
import android.webkit.WebView;
import com.thinkup.expressad.foundation.o0.o0;
import com.thinkup.expressad.video.bt.module.TUBTContainer;
import com.thinkup.expressad.video.module.TUContainerView;
import com.thinkup.expressad.video.module.TUVideoView;
import com.thinkup.expressad.video.signal.mo;
import com.thinkup.expressad.video.signal.n;
import com.thinkup.expressad.video.signal.o.m0;
import com.thinkup.expressad.video.signal.o.mm;
import com.thinkup.expressad.video.signal.o.mn;
import com.thinkup.expressad.video.signal.o.n0;
import com.thinkup.expressad.video.signal.o.nm;
import com.thinkup.expressad.video.signal.o.no;
import com.thinkup.expressad.video.signal.on;
import com.thinkup.expressad.video.signal.oo;
import java.util.List;

/* loaded from: classes7.dex */
public class m extends o {
    private Activity m0;
    private TUVideoView mm;
    private TUContainerView mn;
    private WebView mo;
    private o0 n0;
    private List<o0> nm;
    private n.o nn;
    private TUBTContainer no;
    private String o00;

    public m(Activity activity) {
        this.m0 = activity;
    }

    @Override // com.thinkup.expressad.video.signal.factory.o, com.thinkup.expressad.video.signal.factory.IJSFactory
    public com.thinkup.expressad.video.signal.o getActivityProxy() {
        WebView webView = this.mo;
        if (webView == null) {
            return super.getActivityProxy();
        }
        if (this.o == null) {
            this.o = new m0(webView);
        }
        return this.o;
    }

    @Override // com.thinkup.expressad.video.signal.factory.o, com.thinkup.expressad.video.signal.factory.IJSFactory
    public mo getIJSRewardVideoV1() {
        Activity activity;
        TUContainerView tUContainerView = this.mn;
        if (tUContainerView == null || (activity = this.m0) == null) {
            return super.getIJSRewardVideoV1();
        }
        if (this.om == null) {
            this.om = new no(activity, tUContainerView);
        }
        return this.om;
    }

    @Override // com.thinkup.expressad.video.signal.factory.o, com.thinkup.expressad.video.signal.factory.IJSFactory
    public com.thinkup.expressad.video.signal.m getJSBTModule() {
        if (this.m0 == null || this.no == null) {
            return super.getJSBTModule();
        }
        if (this.on == null) {
            this.on = new com.thinkup.expressad.video.signal.o.mo(this.m0, this.no);
        }
        return this.on;
    }

    @Override // com.thinkup.expressad.video.signal.factory.o, com.thinkup.expressad.video.signal.factory.IJSFactory
    public n getJSCommon() {
        List<o0> list;
        if (this.m0 == null || this.n0 == null) {
            return super.getJSCommon();
        }
        if (this.m == null) {
            this.m = new mm(this.m0, this.n0);
        }
        if (this.n0.mn() == 5 && (list = this.nm) != null) {
            n nVar = this.m;
            if (nVar instanceof mm) {
                ((mm) nVar).o(list);
            }
        }
        this.m.o(this.m0);
        this.m.o(this.o00);
        this.m.o(this.nn);
        return this.m;
    }

    @Override // com.thinkup.expressad.video.signal.factory.o, com.thinkup.expressad.video.signal.factory.IJSFactory
    public oo getJSContainerModule() {
        TUContainerView tUContainerView = this.mn;
        if (tUContainerView == null) {
            return super.getJSContainerModule();
        }
        if (this.oo == null) {
            this.oo = new mn(tUContainerView);
        }
        return this.oo;
    }

    @Override // com.thinkup.expressad.video.signal.factory.o, com.thinkup.expressad.video.signal.factory.IJSFactory
    public on getJSNotifyProxy() {
        WebView webView = this.mo;
        if (webView == null) {
            return super.getJSNotifyProxy();
        }
        if (this.o0 == null) {
            this.o0 = new n0(webView);
        }
        return this.o0;
    }

    @Override // com.thinkup.expressad.video.signal.factory.o, com.thinkup.expressad.video.signal.factory.IJSFactory
    public com.thinkup.expressad.video.signal.mm getJSVideoModule() {
        TUVideoView tUVideoView = this.mm;
        if (tUVideoView == null) {
            return super.getJSVideoModule();
        }
        if (this.n == null) {
            this.n = new nm(tUVideoView);
        }
        return this.n;
    }

    public final void o(mm mmVar) {
        this.m = mmVar;
    }

    public final void o(List<o0> list) {
        this.nm = list;
    }

    public m(Activity activity, TUBTContainer tUBTContainer, WebView webView) {
        this.m0 = activity;
        this.no = tUBTContainer;
        this.mo = webView;
    }

    private m(Activity activity, WebView webView, TUVideoView tUVideoView, TUContainerView tUContainerView, o0 o0Var) {
        this.m0 = activity;
        this.mo = webView;
        this.mm = tUVideoView;
        this.mn = tUContainerView;
        this.n0 = o0Var;
    }

    public m(Activity activity, WebView webView, TUVideoView tUVideoView, TUContainerView tUContainerView, o0 o0Var, n.o oVar) {
        this.m0 = activity;
        this.mo = webView;
        this.mm = tUVideoView;
        this.mn = tUContainerView;
        this.n0 = o0Var;
        this.nn = oVar;
        this.o00 = tUVideoView.getUnitId();
    }
}
