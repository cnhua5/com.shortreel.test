package com.thinkup.expressad.video.signal.o;

import android.app.Activity;
import android.content.Context;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.thinkup.expressad.out.mn;
import com.thinkup.expressad.video.signal.n;
import java.util.Objects;

/* loaded from: classes7.dex */
public class n implements com.thinkup.expressad.video.signal.n {
    protected static final String oo = "DefaultJSCommon";
    protected String nn;
    protected com.thinkup.expressad.videocommon.oo.o0 o00;
    protected com.thinkup.expressad.m.o o0m;
    protected com.thinkup.expressad.videocommon.n.n o0o;
    protected boolean om = false;
    protected boolean on = false;
    protected int m0 = 0;
    protected int mo = 0;
    protected int mm = 0;
    protected int mn = 0;
    protected int n0 = 0;
    protected int no = 1;
    protected int nm = -1;
    public n.o o0n = new o();
    protected int oo0 = 2;

    public static class m implements n.o {
        private n.o m;
        private com.thinkup.expressad.video.signal.n o;

        public m(com.thinkup.expressad.video.signal.n nVar, n.o oVar) {
            this.o = nVar;
            this.m = oVar;
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final boolean m() {
            n.o oVar = this.m;
            return oVar != null && oVar.m();
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final void n() {
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final void o(com.thinkup.expressad.out.oo ooVar) {
            n.o oVar = this.m;
            if (oVar != null) {
                oVar.o(ooVar);
            }
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final void o0(com.thinkup.expressad.out.oo ooVar) {
            n.o oVar = this.m;
            if (oVar != null) {
                oVar.o0(ooVar);
            }
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final void m(com.thinkup.expressad.out.oo ooVar) {
            n.o oVar = this.m;
            if (oVar != null) {
                oVar.m(ooVar);
            }
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final void n(com.thinkup.expressad.out.oo ooVar) {
            n.o oVar = this.m;
            if (oVar != null) {
                oVar.n(ooVar);
            }
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var, String str) {
            n.o oVar = this.m;
            if (oVar != null) {
                oVar.o(o0Var, str);
            }
        }

        @Override // com.thinkup.expressad.video.signal.n.o
        public final void o0() {
            n.o oVar = this.m;
            if (oVar != null) {
                oVar.o0();
            }
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final void m(com.thinkup.expressad.out.oo ooVar, String str) {
            n.o oVar = this.m;
            if (oVar != null) {
                oVar.m(ooVar, str);
            }
            com.thinkup.expressad.video.signal.n nVar = this.o;
            if (nVar != null) {
                nVar.mm();
            }
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final void o(com.thinkup.expressad.out.oo ooVar, String str) {
            n.o oVar = this.m;
            if (oVar != null) {
                oVar.o(ooVar, str);
            }
            com.thinkup.expressad.video.signal.n nVar = this.o;
            if (nVar != null) {
                nVar.mm();
            }
        }

        @Override // com.thinkup.expressad.video.signal.n.o
        public final void o() {
            n.o oVar = this.m;
            if (oVar != null) {
                oVar.o();
            }
        }

        @Override // com.thinkup.expressad.video.signal.n.o
        public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var, boolean z) {
            n.o oVar = this.m;
            if (oVar != null) {
                oVar.o(o0Var, z);
            }
        }

        @Override // com.thinkup.expressad.video.signal.n.o
        public final void o(int i, String str) {
            n.o oVar = this.m;
            if (oVar != null) {
                oVar.o(i, str);
            }
        }
    }

    public static class o implements n.o {
        @Override // com.thinkup.expressad.out.mn.n
        public final boolean m() {
            return false;
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final void n() {
        }

        @Override // com.thinkup.expressad.video.signal.n.o
        public void o() {
        }

        @Override // com.thinkup.expressad.video.signal.n.o
        public void o0() {
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final void m(com.thinkup.expressad.out.oo ooVar) {
            Objects.toString(ooVar);
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final void n(com.thinkup.expressad.out.oo ooVar) {
            Objects.toString(ooVar);
        }

        @Override // com.thinkup.expressad.video.signal.n.o
        public void o(int i, String str) {
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final void o0(com.thinkup.expressad.out.oo ooVar) {
            Objects.toString(ooVar);
        }

        @Override // com.thinkup.expressad.out.mn.n
        public void m(com.thinkup.expressad.out.oo ooVar, String str) {
            Objects.toString(ooVar);
        }

        @Override // com.thinkup.expressad.video.signal.n.o
        public void o(com.thinkup.expressad.foundation.o0.o0 o0Var, boolean z) {
        }

        @Override // com.thinkup.expressad.out.mn.n
        public final void o(com.thinkup.expressad.out.oo ooVar) {
            Objects.toString(ooVar);
        }

        @Override // com.thinkup.expressad.out.mn.n
        public void o(com.thinkup.expressad.foundation.o0.o0 o0Var, String str) {
            Objects.toString(o0Var);
        }

        @Override // com.thinkup.expressad.out.mn.n
        public void o(com.thinkup.expressad.out.oo ooVar, String str) {
            Objects.toString(ooVar);
        }
    }

    @Override // com.thinkup.expressad.video.signal.o0
    public void click(int i, String str) {
    }

    @Override // com.thinkup.expressad.video.signal.o0
    public void handlerH5Exception(int i, String str) {
    }

    @Override // com.thinkup.expressad.video.signal.n
    public void m(String str) {
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void m0() {
        this.om = true;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public void mm() {
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void mn() {
        com.thinkup.expressad.m.o oVar = this.o0m;
        if (oVar != null) {
            oVar.o();
            this.o0m.o((mn.n) null);
            this.o0m.m();
        }
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void mo(int i) {
        this.no = i;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void n(int i) {
        this.m0 = i;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public void n0() {
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final int nm() {
        return this.no;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public String nn() {
        return null;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final int no() {
        return this.nm;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public void o(int i, String str) {
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void o0(int i) {
        this.mm = i;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void om(int i) {
        this.n0 = i;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final boolean on() {
        return this.om;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void oo(int i) {
        this.mn = i;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void m(int i) {
        this.mo = i;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public String m0(int i) {
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public String mo() {
        return JsonUtils.EMPTY_JSON;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final int n() {
        if (this.m0 == 0 && this.on) {
            this.m0 = 1;
        }
        return this.m0;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public void o(Activity activity) {
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final int o0() {
        if (this.mm == 0 && this.on) {
            this.mm = 1;
        }
        return this.mm;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final int om() {
        return this.n0;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void on(int i) {
        this.nm = i;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final int oo() {
        return this.mn;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final int m() {
        if (this.mo == 0 && this.on) {
            this.mo = 1;
        }
        return this.mo;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public void o(Context context) {
    }

    private void o(com.thinkup.expressad.videocommon.n.n nVar) {
        this.o0o = nVar;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void o(int i) {
        this.oo0 = i;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final boolean o() {
        return this.on;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void o(boolean z) {
        this.on = z;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void o(String str) {
        this.nn = str;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void o(n.o oVar) {
        Objects.toString(oVar);
        this.o0n = oVar;
    }

    @Override // com.thinkup.expressad.video.signal.n
    public final void o(com.thinkup.expressad.videocommon.oo.o0 o0Var) {
        Objects.toString(o0Var);
        this.o00 = o0Var;
    }
}
