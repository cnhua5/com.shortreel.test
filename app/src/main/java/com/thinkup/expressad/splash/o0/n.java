package com.thinkup.expressad.splash.o0;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.thinkup.core.common.ooo.mon;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.out.o0m;
import com.thinkup.expressad.out.o0n;
import com.thinkup.expressad.out.ooo;
import com.thinkup.expressad.splash.n.om;
import com.thinkup.expressad.splash.n.oo;
import com.thinkup.expressad.splash.view.TUSplashPopView;
import com.thinkup.expressad.splash.view.TUSplashView;

/* loaded from: classes7.dex */
public final class n implements com.thinkup.basead.om.n.n {
    private static String m = "SplashProvider";
    private int m0;
    private oo mm;
    private om mn;
    private int mo;
    private String n;
    private m n0;
    private o0 nm;
    private TUSplashView nn;
    private o0n no;
    private String o0;
    private ViewGroup o00;
    private com.thinkup.expressad.om.n o0m;
    private boolean o0n;
    private View o0o;
    private int om;
    private int om0;
    private Context omn;
    private long on;
    private boolean on0;
    private TUSplashPopView onm;
    private com.thinkup.expressad.foundation.o0.o0 ono;
    private ViewGroup oo0;
    private int oon;
    private boolean ooo;
    private int oo = 5;
    private int oom = 1;
    private Object omo = new Object();
    private Object omm = new Object();
    public boolean o = false;
    private boolean onn = false;
    private boolean m00 = false;

    public n(Context context, String str, String str2) {
        this.oon = nm.om(com.thinkup.core.common.n.o0n.m().on());
        this.om0 = nm.on(com.thinkup.core.common.n.o0n.m().on());
        this.oon = context.getResources().getDisplayMetrics().widthPixels;
        this.om0 = context.getResources().getDisplayMetrics().heightPixels;
        str = TextUtils.isEmpty(str) ? "" : str;
        this.o0 = str;
        this.n = str2;
        this.omn = context;
        if (this.mn == null) {
            this.mn = new om(context, str, str2);
        }
        if (this.nn == null) {
            TUSplashView tUSplashView = new TUSplashView(context);
            this.nn = tUSplashView;
            tUSplashView.setSplashWebview();
        }
    }

    private void m(ViewGroup viewGroup) {
        this.oo0 = viewGroup;
    }

    private String mm() {
        if (this.o) {
            om omVar = this.mn;
            return omVar != null ? omVar.m() : "";
        }
        oo ooVar = this.mm;
        return ooVar != null ? ooVar.m() : "";
    }

    private void mn() {
        this.onn = true;
        TUSplashPopView tUSplashPopView = this.onm;
        if (tUSplashPopView != null) {
            tUSplashPopView.startCountDown();
        }
    }

    private String mo() {
        if (this.o) {
            om omVar = this.mn;
            return omVar != null ? omVar.o() : "";
        }
        oo ooVar = this.mm;
        return ooVar != null ? ooVar.o() : "";
    }

    private void n0() {
        this.onn = false;
        TUSplashPopView tUSplashPopView = this.onm;
        if (tUSplashPopView != null) {
            tUSplashPopView.release();
        }
    }

    private void nm() {
        TUSplashView tUSplashView = this.nn;
        if (tUSplashView != null) {
            tUSplashView.setAllowClickSplash(true);
        }
    }

    private void nn() {
        om omVar = this.mn;
        if (omVar != null) {
            omVar.om();
        }
        TUSplashPopView tUSplashPopView = this.onm;
        if (tUSplashPopView == null || !this.onn) {
            return;
        }
        tUSplashPopView.pauseCountDown();
    }

    private void no() {
        om omVar = this.mn;
        if (omVar != null) {
            omVar.oo();
        }
        TUSplashPopView tUSplashPopView = this.onm;
        if (tUSplashPopView == null || !this.onn) {
            return;
        }
        tUSplashPopView.reStartCountDown();
    }

    @Override // com.thinkup.basead.om.n.n
    public final boolean isReady() {
        oo ooVar = this.mm;
        return (ooVar == null || ooVar.o0() == null || !com.thinkup.expressad.splash.n.o0.o(this.nn, this.mm.o0())) ? false : true;
    }

    public final void m0() {
        om omVar = this.mn;
        if (omVar != null) {
            omVar.n();
        }
    }

    public final long n() {
        return this.on;
    }

    public final boolean o0() {
        return this.ooo;
    }

    public final void om() {
        o(100, 100);
    }

    public final void on() {
        this.ono = null;
        if (this.no != null) {
            this.no = null;
        }
        if (this.n0 != null) {
            this.n0 = null;
        }
        if (this.nm != null) {
            this.nm = null;
        }
        oo ooVar = this.mm;
        if (ooVar != null) {
            ooVar.n();
        }
        om omVar = this.mn;
        if (omVar != null) {
            omVar.o0();
        }
        if (this.omn != null) {
            this.omn = null;
        }
    }

    public final int oo() {
        return this.oo;
    }

    private void n(boolean z) {
        this.on0 = z;
    }

    public final void m() {
        this.o0n = false;
    }

    public final boolean o() {
        return this.o0n;
    }

    public final void m(boolean z) {
        this.ooo = z;
    }

    public final void n(int i) {
        this.om = i;
    }

    public final void o(int i) {
        this.oom = i;
    }

    private void o(long j) {
        this.on = j;
    }

    public final void m(int i) {
        this.oo = i;
    }

    public final void o(boolean z) {
        this.m00 = z;
    }

    public final void o(o0m o0mVar) {
        if (this.n0 == null) {
            this.n0 = new m(this);
        }
        this.n0.o(o0mVar);
    }

    public final void o(o0n o0nVar) {
        this.no = o0nVar;
    }

    private void o(String str, ViewGroup viewGroup) {
        if (TextUtils.isEmpty(str)) {
            o0n o0nVar = this.no;
            if (o0nVar != null) {
                o0nVar.o("token is null or empty");
                return;
            }
            return;
        }
        o(viewGroup);
    }

    public final void o(ViewGroup viewGroup) {
        this.o00 = viewGroup;
        TUSplashView tUSplashView = this.nn;
        if (tUSplashView != null) {
            tUSplashView.setDevContainer(viewGroup);
        }
        oo ooVar = this.mm;
        final com.thinkup.expressad.foundation.o0.o0 o0VarO0 = ooVar != null ? ooVar.o0() : null;
        if (o0VarO0 != null) {
            if (this.o0m == null) {
                com.thinkup.expressad.om.m.o();
                this.o0m = com.thinkup.expressad.om.m.o(com.thinkup.expressad.foundation.m.m.n().om(), this.n);
            }
            o0 o0Var = new o0(this, this.no, this.o0m.o(), o0VarO0);
            this.nm = o0Var;
            int i = this.oo;
            if (i < 2 || i > 10) {
                this.oo = 5;
            }
            o0Var.n();
            viewGroup.post(new Runnable() { // from class: com.thinkup.expressad.splash.o0.n.1
                @Override // java.lang.Runnable
                public final void run() {
                    n.this.o(o0VarO0, false);
                }
            });
            return;
        }
        o0n o0nVar = this.no;
        if (o0nVar != null) {
            o0nVar.o("campaignEx is vali");
        }
    }

    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var, boolean z) {
        n nVar;
        com.thinkup.expressad.foundation.o0.o0 o0Var2;
        if (o0Var == null || !z) {
            nVar = this;
            o0Var2 = o0Var;
        } else {
            if (this.o0m == null) {
                com.thinkup.expressad.om.m.o();
                this.o0m = com.thinkup.expressad.om.m.o(com.thinkup.expressad.foundation.m.m.n().om(), this.n);
            }
            nVar = this;
            o0Var2 = o0Var;
            nVar.nm = new o0(nVar, this.no, this.o0m.o(), o0Var2);
        }
        nVar.ono = o0Var2;
        ViewGroup viewGroup = nVar.o00;
        if (viewGroup == null) {
            o0 o0Var3 = nVar.nm;
            if (o0Var3 != null) {
                o0Var3.o("container is null");
                return;
            }
            return;
        }
        if (nVar.mn == null) {
            nVar.mn = new om(viewGroup.getContext(), nVar.o0, nVar.n);
        }
        o(o0Var2, 0, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(final com.thinkup.expressad.foundation.o0.o0 o0Var, final int i, final boolean z) {
        if (!com.thinkup.expressad.splash.n.o0.o(this.nn, o0Var)) {
            if (i > 0) {
                this.mn.mm.postDelayed(new Runnable() { // from class: com.thinkup.expressad.splash.o0.n.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        n.this.o(o0Var, i - 1, z);
                    }
                }, 1L);
                return;
            }
            o0 o0Var2 = this.nm;
            if (o0Var2 != null) {
                o0Var2.o("campaignEx is not ready");
                return;
            }
            return;
        }
        nm();
        this.mn.o(this.oo);
        this.mn.m(this.om);
        this.mn.o(this.oo0);
        this.mn.o(this.nm);
        ViewGroup viewGroup = this.o00;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            mon.o((View) this.nn);
            this.o00.addView(this.nn, new ViewGroup.LayoutParams(-1, -1));
        }
        this.mn.o(this.ooo);
        this.mn.o(o0Var, this.nn);
    }

    public final void o(com.thinkup.expressad.foundation.o0.oo ooVar) {
        synchronized (this.omo) {
            try {
                if (this.o0n) {
                    if (this.n0 != null) {
                        this.n0.o(new com.thinkup.expressad.foundation.oo.n(com.thinkup.expressad.foundation.oo.m.o00, "current unit is loading"));
                        this.o0n = true;
                    }
                    return;
                }
                this.o0n = true;
                this.nn.clearResState();
                this.o0m = new com.thinkup.expressad.om.n();
                if (this.mm == null) {
                    this.mm = new oo(this.o0, this.n, this.on * 1000);
                }
                m mVar = this.n0;
                if (mVar != null) {
                    mVar.o("");
                    this.mm.o(this.n0);
                }
                this.nn.resetLoadState();
                this.mm.m(this.oo);
                this.mm.o(this.nn);
                this.mm.o(this.o0m);
                this.mm.o(this.oon, this.om0);
                this.mm.m(this.ooo);
                this.mm.o(this.m00);
                this.mm.o(this.oom);
                this.mm.o(ooVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(Context context) {
        if (this.mn == null) {
            if (context != null) {
                this.mn = new om(context, this.o0, this.n);
            } else {
                this.mn = new om(com.thinkup.core.common.n.o0n.m().on(), this.o0, this.n);
            }
        }
        if (this.nn == null) {
            if (context != null) {
                this.nn = new TUSplashView(context);
            } else {
                this.nn = new TUSplashView(com.thinkup.core.common.n.o0n.m().on());
            }
            this.nn.setSplashWebview();
        }
    }

    private void o(View view, RelativeLayout.LayoutParams layoutParams) {
        this.o0o = view;
        if (view != null) {
            o(layoutParams.width, layoutParams.height);
            TUSplashView tUSplashView = this.nn;
            if (tUSplashView != null) {
                tUSplashView.setIconVg(view, layoutParams);
            }
        }
    }

    private ViewGroup o(ooo oooVar) {
        TUSplashPopView tUSplashPopView = new TUSplashPopView(com.thinkup.core.common.n.o0n.m().on(), new TUSplashPopView.o(this.o0, this.n, oooVar.o(), this.ono), this.nm);
        this.onm = tUSplashPopView;
        return tUSplashPopView;
    }

    private void o(int i, int i2) {
        int iOm = nm.om(com.thinkup.core.common.n.o0n.m().on());
        int iOn = nm.on(com.thinkup.core.common.n.o0n.m().on());
        int i3 = this.oom;
        if (i3 == 1) {
            if (iOn >= i2 * 4) {
                this.om0 = iOn - i2;
                this.oon = iOm;
                return;
            } else {
                this.om0 = 0;
                this.oon = 0;
                return;
            }
        }
        if (i3 == 2) {
            if (iOm >= i * 4) {
                this.oon = iOm - i;
                this.om0 = iOn;
            } else {
                this.om0 = 0;
                this.oon = 0;
            }
        }
    }

    private void o(int i, int i2, int i3, int i4) {
        try {
            TUSplashView tUSplashView = this.nn;
            if (tUSplashView != null) {
                tUSplashView.setNotchPadding(i, i2, i3, i4);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}
