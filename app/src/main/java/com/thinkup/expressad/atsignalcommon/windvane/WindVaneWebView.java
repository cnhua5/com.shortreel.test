package com.thinkup.expressad.atsignalcommon.windvane;

import android.content.Context;
import android.content.IntentFilter;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.express.web.BaseWebView;
import com.thinkup.expressad.foundation.m0.oo0;
import com.thinkup.expressad.foundation.m0.oom;

/* loaded from: classes7.dex */
public class WindVaneWebView extends BaseWebView {
    protected o0 m;
    private boolean mm;
    private float mn;
    private String mo;
    protected on n;
    private float n0;
    private com.thinkup.expressad.foundation.o0.o0 nm;
    private int nn;
    private String no;
    protected n0 o;
    private Object o0;
    private String om;
    private com.thinkup.core.express.web.n on;
    private Object oo;

    /* renamed from: com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            WindVaneWebView.o(WindVaneWebView.this);
            WindVaneWebView.this.destroy();
        }
    }

    public WindVaneWebView(Context context) {
        super(context);
        this.mm = false;
        this.mn = 0.0f;
        this.n0 = 0.0f;
    }

    public static /* synthetic */ boolean o(WindVaneWebView windVaneWebView) {
        windVaneWebView.mm = true;
        return true;
    }

    @Override // com.thinkup.core.express.web.BaseWebView
    public String checkToGetUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!str.contains("../")) {
            if (!str.startsWith("file")) {
                return str;
            }
            String path = Uri.parse(str).getPath();
            if (!TextUtils.isEmpty(path) && path.contains(oo0.o())) {
                return str;
            }
        }
        Log.e("tpn_thinkup_express", "illegal URL: ".concat(String.valueOf(str)));
        return "about:blank";
    }

    public void clearWebView() {
        if (this.mm) {
            return;
        }
        loadUrl("about:blank");
    }

    public com.thinkup.expressad.foundation.o0.o0 getCampaignEx() {
        return this.nm;
    }

    public String getCampaignId() {
        return this.om;
    }

    public Object getJsObject(String str) {
        on onVar = this.n;
        if (onVar == null) {
            return null;
        }
        return onVar.o(str);
    }

    public String getLocalRequestId() {
        return this.no;
    }

    public Object getMraidObject() {
        return this.oo;
    }

    public Object getObject() {
        return this.o0;
    }

    public String getRid() {
        return this.mo;
    }

    public o0 getSignalCommunication() {
        return this.m;
    }

    public com.thinkup.core.express.web.n getWebViewListener() {
        return this.on;
    }

    @Override // com.thinkup.core.express.web.BaseWebView
    public boolean isDestroyed() {
        return this.mm;
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.thinkup.core.express.web.m mVar = this.mWebViewClient;
        if (mVar != null && (mVar.o() instanceof IntentFilter)) {
            String url = getUrl();
            if (!TextUtils.isEmpty(url) && url.contains("https://play.google.com")) {
                if (motionEvent.getAction() == 0) {
                    this.mn = motionEvent.getRawX();
                    this.n0 = motionEvent.getRawY();
                } else {
                    float rawX = motionEvent.getRawX() - this.mn;
                    float y = motionEvent.getY() - this.n0;
                    if ((rawX >= 0.0f || rawX * (-1.0f) <= 48.0f) && ((rawX <= 0.0f || rawX <= 48.0f) && ((y >= 0.0f || (-1.0f) * y <= 48.0f) && (y <= 0.0f || y <= 48.0f)))) {
                        setClickable(false);
                        return true;
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void registerWindVanePlugin(Class cls) {
        if (this.n == null) {
            return;
        }
        on.o(cls);
    }

    @Override // com.thinkup.core.express.web.BaseWebView
    public void release() {
        try {
            removeAllViews();
            setDownloadListener(null);
            this.o0 = null;
            if (oom.mm(getContext()) != 0) {
                o0n.m().o(new Runnable() { // from class: com.thinkup.expressad.atsignalcommon.windvane.WindVaneWebView.1
                    public AnonymousClass1() {
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        WindVaneWebView.o(WindVaneWebView.this);
                        WindVaneWebView.this.destroy();
                    }
                }, r0 * 1000);
            } else {
                this.mm = true;
                destroy();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setApiManagerContext(Context context) {
        on onVar = this.n;
        if (onVar != null) {
            onVar.o(context);
        }
    }

    public void setApiManagerJSFactory(Object obj) {
        on onVar = this.n;
        if (onVar != null) {
            onVar.o(obj);
        }
    }

    public void setCampaignEx(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.nm = o0Var;
    }

    public void setCampaignId(String str) {
        this.om = str;
    }

    public void setLocalRequestId(String str) {
        this.no = str;
    }

    public void setMraidObject(Object obj) {
        this.oo = obj;
    }

    public void setObject(Object obj) {
        this.o0 = obj;
    }

    public void setRid(String str) {
        this.mo = str;
    }

    public void setSignalCommunication(o0 o0Var) {
        this.m = o0Var;
        o0Var.o(this);
    }

    public void setTempTypeForMetrics(int i) {
        this.nn = i;
    }

    public void setWebViewChromeClient(n0 n0Var) {
        this.o = n0Var;
        setWebChromeClient(n0Var);
    }

    public void setWebViewListener(com.thinkup.core.express.web.n nVar) {
        this.on = nVar;
        n0 n0Var = this.o;
        if (n0Var != null) {
            n0Var.o(nVar);
        }
        com.thinkup.core.express.web.m mVar = this.mWebViewClient;
        if (mVar != null) {
            mVar.o(nVar);
        }
    }

    public void setWebViewTransparent() {
        super.setTransparent();
    }

    @Override // com.thinkup.core.express.web.BaseWebView
    public final void o() {
        super.o();
        getSettings().setSavePassword(false);
        try {
            getSettings().setUserAgentString(getSettings().getUserAgentString() + " WindVane/3.0.2");
        } catch (Throwable unused) {
            getSettings().setUserAgentString(com.thinkup.core.common.ooo.no.m0() + " WindVane/3.0.2");
        }
        if (this.o == null) {
            this.o = new n0(this);
        }
        setWebViewChromeClient(this.o);
        no noVar = new no();
        this.mWebViewClient = noVar;
        setWebViewClient(noVar);
        if (this.m == null) {
            o0 mnVar = new mn(this.m0);
            this.m = mnVar;
            setSignalCommunication(mnVar);
        }
        this.n = new on(this.m0, this);
    }

    public WindVaneWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mm = false;
        this.mn = 0.0f;
        this.n0 = 0.0f;
    }

    public WindVaneWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mm = false;
        this.mn = 0.0f;
        this.n0 = 0.0f;
    }
}
