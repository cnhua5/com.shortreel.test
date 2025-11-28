package com.thinkup.basead;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.thinkup.basead.mm.om;
import com.thinkup.core.api.TUSDKGlobalSetting;
import com.thinkup.core.common.m.m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n.oo0;
import com.thinkup.core.common.ooo.m00;
import com.thinkup.core.common.ooo.on;
import com.thinkup.core.common.ooo.ono;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class n {
    private static volatile n om;
    private com.thinkup.basead.m.o.m mm;
    private com.thinkup.basead.m.o.n mn;
    private volatile boolean mo;
    private WeakReference<Activity> n0;
    private volatile Boolean nm;
    private volatile boolean nn;
    private volatile Boolean no;
    long o;
    private Context on;
    private final String o0 = getClass().getSimpleName();
    private final String oo = "adx_first_init";
    public boolean m = false;
    public boolean n = false;
    private boolean m0 = false;

    public interface o {
        void fail(String str);

        void success();
    }

    private n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0() {
        if (this.no != null) {
            return;
        }
        if (this.nm == null) {
            com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00());
            if (!mVarM.mno()) {
                this.nm = Boolean.valueOf(mVarM.om0o() == 1);
            }
        }
        if (this.nm == null || !this.nm.booleanValue()) {
            return;
        }
        o0n.m().m(new Runnable() { // from class: com.thinkup.basead.n.6
            @Override // java.lang.Runnable
            public final void run() {
                WebView webView;
                String unused = n.this.o0;
                try {
                    webView = new WebView(n.this.on);
                } catch (Throwable unused2) {
                    webView = null;
                }
                if (webView != null) {
                    try {
                        webView.destroy();
                    } catch (Throwable unused3) {
                    }
                    n.this.no = Boolean.TRUE;
                } else {
                    n.this.no = Boolean.FALSE;
                }
                String unused4 = n.this.o0;
                Boolean unused5 = n.this.no;
            }
        });
    }

    public final boolean om() {
        if (this.nm != null && !this.nm.booleanValue()) {
            return true;
        }
        com.thinkup.core.o0.m mVarM = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00());
        if (mVarM.mno()) {
            return true;
        }
        this.nm = Boolean.valueOf(mVarM.om0o() == 1);
        if (!this.nm.booleanValue()) {
            return true;
        }
        m0();
        if (this.no != null) {
            return this.no.booleanValue();
        }
        return true;
    }

    public final boolean on() {
        return this.nn;
    }

    public final Context oo() {
        return this.on;
    }

    public final void m() {
        boolean z = !this.m && this.n;
        com.thinkup.basead.m.o.n nVar = this.mn;
        if (nVar != null) {
            nVar.o(z);
            this.mn = null;
        }
        this.n = false;
        this.m = false;
    }

    public final Activity n() {
        WeakReference<Activity> weakReference = this.n0;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final boolean o0() {
        return this.mo;
    }

    public static n o() {
        if (om == null) {
            synchronized (n.class) {
                try {
                    if (om == null) {
                        om = new n();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return om;
    }

    public final synchronized void o(Context context, final o oVar) {
        if (this.m0) {
            oVar.success();
            return;
        }
        this.m0 = true;
        this.on = context.getApplicationContext();
        if (context instanceof Activity) {
            o((Activity) context);
        } else {
            o(o0n.m().mm0());
        }
        this.mo = o0n.m().n0o();
        this.nn = false;
        ((Application) this.on).registerActivityLifecycleCallbacks(new com.thinkup.basead.m.o());
        com.thinkup.core.common.ooo.m.m.o().n(new Runnable() { // from class: com.thinkup.basead.n.1
            @Override // java.lang.Runnable
            public final void run() {
                n.this.o(new o() { // from class: com.thinkup.basead.n.1.1
                    volatile boolean o = false;

                    @Override // com.thinkup.basead.n.o
                    public final void fail(String str) {
                        if (this.o) {
                            return;
                        }
                        String unused = n.this.o0;
                        this.o = true;
                        o oVar2 = oVar;
                        if (oVar2 != null) {
                            oVar2.fail(str);
                        }
                    }

                    @Override // com.thinkup.basead.n.o
                    public final void success() {
                        if (this.o) {
                            return;
                        }
                        String unused = n.this.o0;
                        this.o = true;
                        o oVar2 = oVar;
                        if (oVar2 != null) {
                            oVar2.success();
                        }
                    }
                });
                n.this.m0();
            }
        });
    }

    public final void o(final o oVar) {
        com.thinkup.core.o0.m mVarM;
        if (!m00.n(this.on, oo0.m.o, "adx_first_init")) {
            oVar.success();
        } else {
            m00.m(this.on, oo0.m.o, "adx_first_init");
            com.thinkup.core.common.ooo.m.m.o().m(new Runnable() { // from class: com.thinkup.basead.n.2
                @Override // java.lang.Runnable
                public final void run() {
                    o oVar2 = oVar;
                    if (oVar2 != null) {
                        oVar2.success();
                    }
                }
            }, 300L);
            com.thinkup.core.common.m.m.o().o(new m.o() { // from class: com.thinkup.basead.n.3
                @Override // com.thinkup.core.common.m.m.o
                public final void o() {
                    o oVar2 = oVar;
                    if (oVar2 != null) {
                        oVar2.success();
                    }
                }
            });
            if (!TextUtils.isEmpty(o0n.m().o00()) && (mVarM = com.thinkup.core.o0.o0.o(o0n.m().on()).m(o0n.m().o00())) != null && mVarM.mno()) {
                com.thinkup.core.common.m.m.o().o("f4KUIn7GLGrT26XAm6zaYebAl4wH26rV2eFGJWKUIBdGLGrT26XAm6zaYebAl4wH26rV2eFA2eRp9yxUYekRlWKPKTItLWK1K8vs23wRm8bwJ8H4J85HmuriluOGJWK4vBOGLGrT26XAY6qsYekRJ8r4KGtGITm4KTZGm6zHJpvZ2QMRl3wT2WKPKTK6I3K1K8vs23wU9eztlEFAm6oGJWK4vnSGLGrT26XAY6qsYekRJ8R7KGtGITmUKTZGm6zHJpvZ2QMRl3wP9uxRJ8R7KGtGITmtKTZGm6zHJpvZ2QMRl3wHfWKPKTKaIGK1K8vs23wU9eztlEFA2u7GJWK4vBdGLGrT26XAY6qsYekRJpMZKGtGITFUKTZGm6zHJpvZ2QMRl3wUl4KPKTKXL3K1K8vs23wU9eztlEFA5eSGJWK4vB7GLGrT26XAY6qsYekRJpxQKGtGITFCKTZGm6zHJpvZ2QMRl3w62GKPKThGLGrT26XA5ebsm8bsJpxq26rq24KPKTK6vWK1K8vs23wX26HsYek79EhA5eHtlWKPKTK6vGK1K8vs23wXY8b6lECs96hAmEw7Y8zVlWrz", 1, TUSDKGlobalSetting.mInspectInterval, 1, true);
            }
        }
        try {
            if (om.o().m()) {
                ono.o().m(this.on);
                ono.o().o0(this.on);
                if (ono.o().m(this.on) || ono.o().o0(this.on)) {
                    o0n.m();
                    o0n.o(new Runnable() { // from class: com.thinkup.basead.n.4
                        @Override // java.lang.Runnable
                        public final void run() {
                            ono.o().n(n.this.on);
                            ono.o().oo(n.this.on);
                        }
                    });
                }
            }
            on.o().m(this.on);
            if (on.o().m(this.on)) {
                o0n.m();
                o0n.o(new Runnable() { // from class: com.thinkup.basead.n.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        on.o().n(n.this.on);
                    }
                });
            }
        } catch (Throwable th) {
            oVar.fail(th.getMessage());
        }
    }

    public final void o(boolean z) {
        if (!this.nn) {
            this.nn = true;
        }
        this.mo = z;
        if (z) {
            com.thinkup.basead.m.o.m mVar = this.mm;
            if (mVar != null) {
                mVar.o(this.o);
                this.mm = null;
                return;
            }
            return;
        }
        this.o = System.currentTimeMillis();
    }

    public final void o(com.thinkup.basead.m.o.m mVar) {
        this.mm = mVar;
    }

    public final void o(com.thinkup.basead.m.o.n nVar) {
        this.mn = nVar;
        this.m = false;
    }

    public final void o(Activity activity) {
        if (activity != null) {
            this.n0 = new WeakReference<>(activity);
        }
    }
}
