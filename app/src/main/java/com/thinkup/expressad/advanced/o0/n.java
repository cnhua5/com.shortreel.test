package com.thinkup.expressad.advanced.o0;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import com.thinkup.core.common.n.o0n;
import com.thinkup.expressad.advanced.js.NativeAdvancedJsUtils;
import com.thinkup.expressad.advanced.n.o0;
import com.thinkup.expressad.advanced.view.TUNativeAdvancedView;
import com.thinkup.expressad.advanced.view.TUNativeAdvancedWebview;
import com.thinkup.expressad.advanced.view.TUOutNativeAdvancedViewGroup;
import com.thinkup.expressad.atsignalcommon.windvane.m0;
import com.thinkup.expressad.foundation.m0.nm;
import com.thinkup.expressad.foundation.m0.omn;
import com.thinkup.expressad.foundation.o0.oo;
import com.thinkup.expressad.out.mm;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class n implements com.thinkup.basead.om.n.n {
    public static final int m = 2;
    public static final int n = 3;
    public static final int o = 1;
    private static String on = "NativeAdvancedProvider";
    private String m0;
    private boolean m00;
    private boolean m0m;
    private boolean m0o;
    private com.thinkup.expressad.advanced.n.m mm;
    private com.thinkup.expressad.advanced.n.n mn;
    private String mo;
    private m n0;
    private o0 nm;
    private TUNativeAdvancedView nn;
    private mm no;
    private TUNativeAdvancedWebview o00;
    private com.thinkup.expressad.om.n o0m;
    private boolean o0n;
    private com.thinkup.expressad.advanced.view.o o0o;
    oo om;
    private TUOutNativeAdvancedViewGroup onn;
    private JSONObject ono;
    boolean oo;
    private int oo0 = -1;
    private boolean ooo = false;
    private int oom = 0;
    private boolean oon = false;
    private int om0 = 0;
    private boolean omo = false;
    private int omm = 0;
    private int omn = 0;
    private Object on0 = new Object();
    private boolean onm = false;
    private boolean m0n = true;
    public boolean o0 = false;
    private ViewTreeObserver.OnScrollChangedListener mo0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.thinkup.expressad.advanced.o0.n.1
        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public final void onScrollChanged() {
            if (n.this.m0n) {
                n.this.m0n = false;
                if (n.this.onn != null) {
                    n.this.onn.postDelayed(new Runnable() { // from class: com.thinkup.expressad.advanced.o0.n.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            n.this.m0n = true;
                        }
                    }, 1000L);
                }
                try {
                    n.this.mm();
                } catch (Throwable unused) {
                }
            }
        }
    };

    public n(String str, String str2, Context context) {
        com.thinkup.expressad.advanced.view.o oVar;
        this.mo = TextUtils.isEmpty(str) ? "" : str;
        this.m0 = str2;
        if (this.mn == null) {
            com.thinkup.expressad.advanced.n.n nVar = new com.thinkup.expressad.advanced.n.n(o0n.m().on(), this.mo, this.m0);
            this.mn = nVar;
            nVar.o(this);
        }
        if (this.o00 == null) {
            try {
                this.o00 = new TUNativeAdvancedWebview(o0n.m().on());
            } catch (Throwable unused) {
            }
            if (this.o0o == null) {
                try {
                    this.o0o = new com.thinkup.expressad.advanced.view.o(this.m0, this.mn.m(), this);
                } catch (Throwable unused2) {
                }
            }
            TUNativeAdvancedWebview tUNativeAdvancedWebview = this.o00;
            if (tUNativeAdvancedWebview != null && (oVar = this.o0o) != null) {
                tUNativeAdvancedWebview.setWebViewClient(oVar);
            }
        }
        if (this.nn == null) {
            TUNativeAdvancedView tUNativeAdvancedView = new TUNativeAdvancedView(context);
            this.nn = tUNativeAdvancedView;
            tUNativeAdvancedView.setAdvancedNativeWebview(this.o00);
            TUNativeAdvancedWebview tUNativeAdvancedWebview2 = this.o00;
            if (tUNativeAdvancedWebview2 != null && tUNativeAdvancedWebview2.getParent() == null) {
                this.nn.addView(this.o00, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        if (this.onn == null) {
            this.onn = new TUOutNativeAdvancedViewGroup(o0n.m().on());
            this.onn.setLayoutParams((this.omm == 0 || this.omn == 0) ? new ViewGroup.LayoutParams(-1, -1) : new ViewGroup.LayoutParams(this.omm, this.omn));
            this.onn.setProvider(this);
            this.onn.addView(this.nn);
            this.onn.getViewTreeObserver().addOnScrollChangedListener(this.mo0);
        }
    }

    private void m0(int i) throws JSONException {
        if (this.oon) {
            this.oom = i;
            TUNativeAdvancedWebview tUNativeAdvancedWebview = this.o00;
            if (tUNativeAdvancedWebview == null || tUNativeAdvancedWebview.isDestroyed()) {
                return;
            }
            NativeAdvancedJsUtils.sendThirdToH5(this.o00, NativeAdvancedJsUtils.m0, "mute", Integer.valueOf(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mm() {
        if (this.m00 && this.m0o && this.m0m) {
            com.thinkup.expressad.advanced.n.m mVar = this.mm;
            com.thinkup.expressad.foundation.o0.o0 o0VarN = mVar != null ? mVar.n() : null;
            if (o0VarN != null) {
                o0VarN.oomm();
            }
            if (omn.o(this.nn.getAdvancedNativeWebview(), 0) || this.onn.getAlpha() < 0.5f || this.onn.getVisibility() != 0) {
                return;
            }
            com.thinkup.expressad.advanced.n.n nVar = this.mn;
            if (nVar != null) {
                nVar.o0();
            }
            o(o0VarN);
        }
    }

    private void mn() {
        com.thinkup.expressad.advanced.n.n nVar = this.mn;
        if (nVar != null) {
            nVar.oo();
        }
    }

    private void mo(int i) throws JSONException {
        if (this.omo) {
            this.om0 = i;
            TUNativeAdvancedWebview tUNativeAdvancedWebview = this.o00;
            if (tUNativeAdvancedWebview == null || tUNativeAdvancedWebview.isDestroyed()) {
                return;
            }
            NativeAdvancedJsUtils.sendThirdToH5(this.o00, NativeAdvancedJsUtils.mm, NativeAdvancedJsUtils.mn, Integer.valueOf(i));
        }
    }

    private com.thinkup.expressad.om.n n0() {
        return this.o0m;
    }

    private void om(int i) {
        TUNativeAdvancedWebview tUNativeAdvancedWebview = this.o00;
        if (tUNativeAdvancedWebview == null || tUNativeAdvancedWebview.isDestroyed()) {
            return;
        }
        try {
            if (this.o00 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(NativeAdvancedJsUtils.no, i);
                m0.o();
                com.thinkup.core.express.o0.o.o((WebView) this.o00, NativeAdvancedJsUtils.n0, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.thinkup.basead.om.n.n
    public boolean isReady() {
        return true;
    }

    public final int o0() {
        return this.oo0;
    }

    public final void oo(int i) {
        if (i == 1) {
            this.m00 = false;
        } else if (i == 2) {
            this.m0o = false;
        } else if (i == 3) {
            this.m0m = false;
        }
        com.thinkup.expressad.advanced.n.n nVar = this.mn;
        if (nVar != null) {
            nVar.oo();
        }
    }

    private void on(int i) throws JSONException {
        if (this.ooo) {
            this.oo0 = i;
            TUNativeAdvancedWebview tUNativeAdvancedWebview = this.o00;
            if (tUNativeAdvancedWebview == null || tUNativeAdvancedWebview.isDestroyed()) {
                return;
            }
            int i2 = this.oo0;
            if (i2 == 1) {
                this.mn.o(true);
                NativeAdvancedJsUtils.sendThirdToH5(this.o00, NativeAdvancedJsUtils.om, "", null);
            } else if (i2 == 0) {
                this.mn.o(false);
                NativeAdvancedJsUtils.sendThirdToH5(this.o00, NativeAdvancedJsUtils.on, "", null);
            }
        }
    }

    public final void m() {
        this.o0n = false;
    }

    public final TUOutNativeAdvancedViewGroup n() {
        return this.onn;
    }

    public final void o0(int i) {
        if (i == 1) {
            this.m00 = true;
        } else if (i == 2) {
            this.m0o = true;
        } else if (i == 3) {
            this.m0m = true;
        }
        try {
            mm();
        } catch (Throwable unused) {
        }
    }

    private void m(JSONObject jSONObject) throws JSONException {
        if (this.onm) {
            this.ono = jSONObject;
            TUNativeAdvancedWebview tUNativeAdvancedWebview = this.o00;
            if (tUNativeAdvancedWebview == null || tUNativeAdvancedWebview.isDestroyed()) {
                return;
            }
            NativeAdvancedJsUtils.sendThirdToH5(this.o00, NativeAdvancedJsUtils.o0, "", jSONObject);
        }
    }

    public final void n(int i) throws JSONException {
        this.omo = true;
        mo(i);
    }

    public final boolean o() {
        return this.o0n;
    }

    private void o(JSONObject jSONObject) throws JSONException {
        this.onm = true;
        m(jSONObject);
    }

    private String m0() {
        if (this.o0) {
            com.thinkup.expressad.advanced.n.n nVar = this.mn;
            if (nVar != null) {
                return nVar.o();
            }
            return "";
        }
        com.thinkup.expressad.advanced.n.m mVar = this.mm;
        if (mVar != null) {
            return mVar.o();
        }
        return "";
    }

    private void mo() throws JSONException {
        on(this.oo0);
        m0(this.oom);
        mo(this.om0);
        m(this.ono);
        o0n.m().on();
        om(nm.m());
    }

    public final void o(mm mmVar) {
        this.no = mmVar;
    }

    public final void oo() {
        if (this.no != null) {
            this.no = null;
        }
        if (this.n0 != null) {
            this.n0 = null;
        }
        if (this.nm != null) {
            this.nm = null;
        }
        com.thinkup.expressad.advanced.n.m mVar = this.mm;
        if (mVar != null) {
            mVar.o((TUNativeAdvancedView) null);
            this.mm.m();
        }
        com.thinkup.expressad.advanced.n.n nVar = this.mn;
        if (nVar != null) {
            nVar.n();
        }
        TUNativeAdvancedView tUNativeAdvancedView = this.nn;
        if (tUNativeAdvancedView != null) {
            tUNativeAdvancedView.destroy();
        }
        com.thinkup.expressad.advanced.o.o0.n(this.om.om());
        com.thinkup.expressad.advanced.view.o oVar = this.o0o;
        if (oVar != null) {
            oVar.m();
        }
        TUOutNativeAdvancedViewGroup tUOutNativeAdvancedViewGroup = this.onn;
        if (tUOutNativeAdvancedViewGroup != null) {
            tUOutNativeAdvancedViewGroup.getViewTreeObserver().removeOnScrollChangedListener(this.mo0);
            this.onn.removeAllViews();
            this.onn = null;
        }
    }

    public final void m(int i) throws JSONException {
        this.oon = true;
        m0(i);
    }

    public final void o(int i) throws JSONException {
        this.ooo = true;
        on(i);
    }

    public final int om() {
        com.thinkup.expressad.advanced.n.m mVar = this.mm;
        com.thinkup.expressad.foundation.o0.o0 o0VarN = mVar != null ? mVar.n() : null;
        if (o0VarN != null) {
            return TextUtils.isEmpty(o0VarN.mnm()) ? 2 : 1;
        }
        return 0;
    }

    private void m(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.mn.o(this.nm);
        this.mn.o(o0Var, this.nn, true);
    }

    private void o(final com.thinkup.expressad.foundation.o0.o0 o0Var) {
        if (o0Var != null) {
            if (this.o0m == null) {
                com.thinkup.expressad.om.m.o();
                this.o0m = com.thinkup.expressad.om.m.m(com.thinkup.expressad.foundation.m.m.n().om(), this.m0);
            }
            this.nm = new o0(this, this.no, this.o0m.o(), o0Var);
            if (this.oo) {
                return;
            }
            this.oo = true;
            com.thinkup.expressad.advanced.n.o0.o(this.nn, o0Var, this.mo, this.m0, this.oo0, new o0.o() { // from class: com.thinkup.expressad.advanced.o0.n.2
                @Override // com.thinkup.expressad.advanced.n.o0.o
                public final void m() {
                    n.this.oo = false;
                }

                @Override // com.thinkup.expressad.advanced.n.o0.o
                public final void o() throws JSONException {
                    String unused = n.on;
                    n.this.o(o0Var, false);
                }
            });
        }
    }

    private void m(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.omn = i;
        this.omm = i2;
        this.onn.setLayoutParams(new ViewGroup.LayoutParams(i2, i));
    }

    public final void o(oo ooVar) {
        this.om = ooVar;
        this.m0n = true;
        this.o0n = true;
        this.nn.clearResStateAndRemoveClose();
        com.thinkup.expressad.om.m.o();
        com.thinkup.expressad.om.n nVarO0 = com.thinkup.expressad.om.m.o0(com.thinkup.expressad.foundation.m.m.n().om(), this.m0);
        this.o0m = nVarO0;
        if (nVarO0 == null) {
            this.o0m = com.thinkup.expressad.om.n.omo();
        }
        m mVar = new m(this);
        this.n0 = mVar;
        mVar.o(this.no);
        if (this.mm == null) {
            this.mm = new com.thinkup.expressad.advanced.n.m(this.mo, this.m0);
        }
        m mVar2 = this.n0;
        if (mVar2 != null) {
            this.mm.o(mVar2);
        }
        this.nn.resetLoadState();
        this.mm.o(this.nn);
        this.mm.o(this.o0m);
        this.mm.o(this.omm, this.omn);
        this.mm.o(this.oo0);
        this.mm.o(ooVar);
    }

    private void o(Context context) {
        com.thinkup.expressad.advanced.view.o oVar;
        ViewGroup.LayoutParams layoutParams;
        if (this.mn == null) {
            com.thinkup.expressad.advanced.n.n nVar = new com.thinkup.expressad.advanced.n.n(o0n.m().on(), this.mo, this.m0);
            this.mn = nVar;
            nVar.o(this);
        }
        if (this.o00 == null) {
            try {
                this.o00 = new TUNativeAdvancedWebview(o0n.m().on());
            } catch (Throwable unused) {
            }
            if (this.o0o == null) {
                try {
                    this.o0o = new com.thinkup.expressad.advanced.view.o(this.m0, this.mn.m(), this);
                } catch (Throwable unused2) {
                }
            }
            TUNativeAdvancedWebview tUNativeAdvancedWebview = this.o00;
            if (tUNativeAdvancedWebview != null && (oVar = this.o0o) != null) {
                tUNativeAdvancedWebview.setWebViewClient(oVar);
            }
        }
        if (this.nn == null) {
            TUNativeAdvancedView tUNativeAdvancedView = new TUNativeAdvancedView(context);
            this.nn = tUNativeAdvancedView;
            tUNativeAdvancedView.setAdvancedNativeWebview(this.o00);
            TUNativeAdvancedWebview tUNativeAdvancedWebview2 = this.o00;
            if (tUNativeAdvancedWebview2 != null && tUNativeAdvancedWebview2.getParent() == null) {
                this.nn.addView(this.o00, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        if (this.onn == null) {
            this.onn = new TUOutNativeAdvancedViewGroup(o0n.m().on());
            if (this.omm != 0 && this.omn != 0) {
                layoutParams = new ViewGroup.LayoutParams(this.omm, this.omn);
            } else {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            }
            this.onn.setLayoutParams(layoutParams);
            this.onn.setProvider(this);
            this.onn.addView(this.nn);
            this.onn.getViewTreeObserver().addOnScrollChangedListener(this.mo0);
        }
    }

    public final String o(String str) {
        com.thinkup.expressad.advanced.n.m mVar = this.mm;
        if (mVar != null) {
            return mVar.o(str);
        }
        return "";
    }

    public final void o(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        this.omn = i;
        this.omm = i2;
        this.onn.setLayoutParams(new ViewGroup.LayoutParams(i2, i));
    }

    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var, boolean z) throws JSONException {
        n nVar;
        com.thinkup.expressad.foundation.o0.o0 o0Var2;
        on(this.oo0);
        m0(this.oom);
        mo(this.om0);
        m(this.ono);
        o0n.m().on();
        om(nm.m());
        TUOutNativeAdvancedViewGroup tUOutNativeAdvancedViewGroup = this.onn;
        if (tUOutNativeAdvancedViewGroup == null || tUOutNativeAdvancedViewGroup.getParent() == null) {
            return;
        }
        if (o0Var == null || !z) {
            nVar = this;
            o0Var2 = o0Var;
        } else {
            if (this.o0m == null) {
                com.thinkup.expressad.om.m.o();
                this.o0m = com.thinkup.expressad.om.m.m(com.thinkup.expressad.foundation.m.m.n().om(), this.m0);
            }
            nVar = this;
            o0Var2 = o0Var;
            nVar.nm = new o0(nVar, this.no, this.o0m.o(), o0Var2);
        }
        if (nVar.mn == null) {
            com.thinkup.expressad.advanced.n.n nVar2 = new com.thinkup.expressad.advanced.n.n(o0n.m().on(), nVar.mo, nVar.m0);
            nVar.mn = nVar2;
            nVar2.o(this);
        }
        nVar.mn.o(nVar.nm);
        nVar.mn.o(o0Var2, nVar.nn, true);
    }
}
