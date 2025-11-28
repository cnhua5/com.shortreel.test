package com.thinkup.basead.om;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.basead.o0.mm;
import com.thinkup.basead.om.o.o;
import com.thinkup.basead.om.oo.o;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.on.nmn;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.nno;
import com.thinkup.core.common.on.o00;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.on.oon;
import com.thinkup.core.common.on.ooo;
import com.thinkup.core.common.ooo.o0o;
import com.thinkup.core.common.ooo.omm;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class n {
    protected oom m;
    protected com.thinkup.basead.om.m.m m0;
    private boolean mm = false;
    private Map<String, Object> mn;
    private m mo;
    protected o0 n;
    protected Context o;
    protected nn0 o0;
    protected String om;
    protected com.thinkup.basead.om.n.o0 on;
    protected com.thinkup.basead.on.o oo;

    /* renamed from: com.thinkup.basead.om.n$1 */
    public class AnonymousClass1 implements o.InterfaceC0498o {
        final /* synthetic */ o o;

        public AnonymousClass1(o oVar) {
            oVar = oVar;
        }

        @Override // com.thinkup.basead.om.o.o.InterfaceC0498o
        public final void o(o00 o00Var) {
        }

        @Override // com.thinkup.basead.om.o.o.InterfaceC0498o
        public final void o(o00 o00Var, com.thinkup.basead.o0.om omVar) {
        }

        @Override // com.thinkup.basead.om.o.o.InterfaceC0498o
        public final void o(com.thinkup.basead.om.m.n nVar) {
            n.o(n.this, nVar);
        }

        @Override // com.thinkup.basead.om.o.o.InterfaceC0498o
        public final void o(o00 o00Var, com.thinkup.basead.om.m.n nVar) {
            n nVar2 = n.this;
            com.thinkup.basead.om.om.o.o(nVar2.m, nVar2.o0);
            o oVar = oVar;
            if (oVar != null) {
                oVar.onAdCacheLoaded();
            }
        }
    }

    /* renamed from: com.thinkup.basead.om.n$2 */
    public class AnonymousClass2 implements o.InterfaceC0498o {
        final /* synthetic */ com.thinkup.basead.on.n m;
        final /* synthetic */ String o;

        public AnonymousClass2(String str, com.thinkup.basead.on.n nVar) {
            this.o = str;
            this.m = nVar;
        }

        @Override // com.thinkup.basead.om.o.o.InterfaceC0498o
        public final void o(com.thinkup.basead.om.m.n nVar) {
        }

        @Override // com.thinkup.basead.om.o.o.InterfaceC0498o
        public final void o(o00 o00Var) {
            com.thinkup.core.common.oo0.m.o().o(this.o).n = System.currentTimeMillis();
            n.this.o(o00Var);
            com.thinkup.basead.on.n nVar = this.m;
            if (nVar != null) {
                nVar.onAdDataLoaded();
            }
            if (!TextUtils.isEmpty(o00Var.nm0())) {
                omm.o().o(o0n.m().on(), o00Var.nm0());
            }
            if (TextUtils.isEmpty(o00Var.o0m0())) {
                return;
            }
            com.thinkup.basead.m.oo.o.o().o(o0n.m().on(), o00Var.o0m0());
        }

        @Override // com.thinkup.basead.om.o.o.InterfaceC0498o
        public final void o(o00 o00Var, com.thinkup.basead.om.m.n nVar) {
            n nVar2 = n.this;
            nVar2.o0 = o00Var;
            n.o(nVar2, nVar);
            n nVar3 = n.this;
            nVar3.m0 = nVar3.o(o00Var, nVar3.m, nVar);
            String str = "";
            com.thinkup.basead.m.m.o(33, o00Var, new mm(n.this.m, ""));
            com.thinkup.core.common.oo0.m.o().o(this.o, System.currentTimeMillis());
            if (TextUtils.equals(String.valueOf(n.this.m.mm), "0")) {
                str = (n.this.m.o00 || nVar != null) ? "1" : "0";
            }
            com.thinkup.core.common.oo0.oo.o(o00Var, n.this.m, str, com.thinkup.core.common.oo0.m.o().o(this.o), true, com.thinkup.basead.m.oo.o0(o00Var, n.this.m));
            com.thinkup.core.common.oo0.m.o().m(this.o);
            n.o(n.this);
            com.thinkup.basead.on.n nVar4 = this.m;
            if (nVar4 != null) {
                nVar4.onAdCacheLoaded();
            }
        }

        @Override // com.thinkup.basead.om.o.o.InterfaceC0498o
        public final void o(o00 o00Var, com.thinkup.basead.o0.om omVar) {
            com.thinkup.core.common.oo0.m.o().o(this.o, System.currentTimeMillis());
            String str = "0";
            if (TextUtils.equals(String.valueOf(n.this.m.mm), "0")) {
                if (n.this.m.o00) {
                    str = "1";
                }
            } else {
                str = "";
            }
            com.thinkup.core.common.oo0.oo.o(o00Var, n.this.m, str, com.thinkup.core.common.oo0.m.o().o(this.o), false, com.thinkup.basead.m.oo.o0(o00Var, n.this.m));
            com.thinkup.core.common.oo0.m.o().m(this.o);
            n.o(n.this, o00Var, omVar, this.m, true);
        }
    }

    /* renamed from: com.thinkup.basead.om.n$4 */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] o;

        static {
            int[] iArr = new int[m.values().length];
            o = iArr;
            try {
                iArr[m.ADX_OFFER_REQUEST_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                o[m.ONLINE_API_OFFER_REQUEST_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public enum m {
        ADX_OFFER_REQUEST_TYPE,
        ONLINE_API_OFFER_REQUEST_TYPE;

        private static /* synthetic */ m[] o() {
            return new m[]{ADX_OFFER_REQUEST_TYPE, ONLINE_API_OFFER_REQUEST_TYPE};
        }
    }

    /* renamed from: com.thinkup.basead.om.n$n */
    public class C0497n {
        public static final int m = 2;
        public static final int n = 3;
        public static final int o = 1;
        public static final int o0 = 4;
        public static final int om = 6;
        public static final int oo = 5;

        private C0497n() {
        }
    }

    public interface o {
        void onAdCacheLoaded();
    }

    public n(Context context, m mVar, oom oomVar) {
        this.o = context.getApplicationContext();
        this.mo = mVar;
        this.m = oomVar;
    }

    private void m(com.thinkup.basead.on.n nVar) {
        try {
            oom oomVar = this.m;
            if (oomVar != null && !TextUtils.isEmpty(oomVar.m) && !TextUtils.isEmpty(this.m.o)) {
                com.thinkup.core.common.oo0.m.o();
                String strO = com.thinkup.core.common.oo0.m.o(this.m);
                com.thinkup.core.common.oo0.m.o().o(strO).o = System.currentTimeMillis();
                com.thinkup.basead.om.o.o.o(this.o).o(this.m, new AnonymousClass2(strO, nVar));
                return;
            }
            if (nVar != null) {
                nVar.onAdLoadFailed(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mo, com.thinkup.basead.o0.on.on0));
            }
        } catch (Throwable th) {
            th.printStackTrace();
            if (nVar != null) {
                nVar.onAdLoadFailed(com.thinkup.basead.o0.on.o("-9999", th.getMessage()));
            }
        }
    }

    public final boolean n() {
        nn0 nn0Var;
        int i = AnonymousClass4.o[this.mo.ordinal()];
        if (i != 1) {
            if (i != 2 || (nn0Var = this.o0) == null || !(nn0Var instanceof nmn) || nn0Var.o0no()) {
                return false;
            }
            if (this.mm) {
                return true;
            }
            if (com.thinkup.basead.m.n.o0.o(this.o0, this.m)) {
                this.mm = true;
                return true;
            }
            return false;
        }
        if (this.o0 == null) {
            this.o0 = com.thinkup.basead.om.o.o.o(this.o).o(this.m);
        }
        nn0 nn0Var2 = this.o0;
        if (nn0Var2 == null || nn0Var2.o0no()) {
            return false;
        }
        if (this.m0 == null) {
            this.m0 = o(this.o0, this.m, null);
        }
        if (this.mm) {
            return true;
        }
        com.thinkup.basead.om.m.m mVar = this.m0;
        if (mVar == null || !mVar.o()) {
            return false;
        }
        this.mm = true;
        return true;
    }

    public final ooo o0() {
        return this.o0;
    }

    public final int om() {
        return com.thinkup.basead.m.oo.o0(this.o0, this.m);
    }

    public final boolean on() {
        oon oonVar;
        oom oomVar = this.m;
        return oomVar == null || (oonVar = oomVar.nn) == null || oonVar.m0mo() <= 0;
    }

    public final Map<String, Object> oo() {
        return this.mn;
    }

    /* renamed from: com.thinkup.basead.om.n$3 */
    public class AnonymousClass3 implements o.InterfaceC0499o {
        final /* synthetic */ com.thinkup.basead.on.n o;

        public AnonymousClass3(com.thinkup.basead.on.n nVar) {
            this.o = nVar;
        }

        @Override // com.thinkup.basead.om.oo.o.InterfaceC0499o
        public final void o() {
            com.thinkup.basead.on.n nVar = this.o;
            if (nVar != null) {
                nVar.onAdDataLoaded();
            }
        }

        @Override // com.thinkup.basead.om.oo.o.InterfaceC0499o
        public final void o(nmn nmnVar) {
            n nVar = n.this;
            nVar.o0 = nmnVar;
            com.thinkup.basead.m.m.o(33, n.this.o0, new mm(nVar.m, ""));
            n.o(n.this);
            com.thinkup.basead.on.n nVar2 = this.o;
            if (nVar2 != null) {
                nVar2.onAdCacheLoaded();
            }
        }

        @Override // com.thinkup.basead.om.oo.o.InterfaceC0499o
        public final void o(nmn nmnVar, com.thinkup.basead.o0.om omVar) {
            n.o(n.this, nmnVar, omVar, this.o, false);
        }
    }

    public static /* synthetic */ boolean o(n nVar) {
        nVar.mm = true;
        return true;
    }

    public final void o(String str) {
        this.om = str;
    }

    public final void o(o0 o0Var) {
        this.n = o0Var;
        oom oomVar = this.m;
        oon oonVar = oomVar.nn;
        if (oonVar instanceof nno) {
            nno nnoVar = (nno) oonVar;
            boolean z = oomVar.om == 66;
            if (nnoVar == null || o0Var == null) {
                return;
            }
            nnoVar.om0(o0Var.o());
            if (!z) {
                nnoVar.omo(o0Var.m());
            }
            nnoVar.oo(o0Var.o0());
            nnoVar.o0m(o0Var.n());
            nnoVar.o0o(o0Var.oo());
            nnoVar.m(o0Var.om());
            nnoVar.o00(o0Var.on());
            nnoVar.n(o0Var.m0());
            nnoVar.o0(o0Var.mo());
            nnoVar.om(o0Var.mm());
            nnoVar.om(o0Var.mn());
            nnoVar.oo0m(o0Var.n0());
        }
    }

    public void m() {
        com.thinkup.basead.om.m.m mVar = this.m0;
        if (mVar != null) {
            mVar.m();
        }
        this.o0 = null;
    }

    private void n(com.thinkup.basead.on.n nVar) {
        try {
            com.thinkup.basead.om.oo.o.o(this.o).o(this.m, this.om, new AnonymousClass3(nVar));
        } catch (Throwable th) {
            th.printStackTrace();
            if (nVar != null) {
                nVar.onAdLoadFailed(com.thinkup.basead.o0.on.o("-9999", th.getMessage()));
            }
        }
    }

    public final void o(com.thinkup.basead.on.o oVar) {
        this.oo = oVar;
        com.thinkup.basead.om.m.m mVar = this.m0;
        if (mVar != null) {
            mVar.o(oVar);
        }
    }

    public final void o(com.thinkup.basead.on.n nVar) {
        int i = AnonymousClass4.o[this.mo.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return;
            }
            try {
                com.thinkup.basead.om.oo.o.o(this.o).o(this.m, this.om, new AnonymousClass3(nVar));
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                nVar.onAdLoadFailed(com.thinkup.basead.o0.on.o("-9999", th.getMessage()));
                return;
            }
        }
        try {
            oom oomVar = this.m;
            if (oomVar != null && !TextUtils.isEmpty(oomVar.m) && !TextUtils.isEmpty(this.m.o)) {
                com.thinkup.core.common.oo0.m.o();
                String strO = com.thinkup.core.common.oo0.m.o(this.m);
                com.thinkup.core.common.oo0.m.o().o(strO).o = System.currentTimeMillis();
                com.thinkup.basead.om.o.o.o(this.o).o(this.m, new AnonymousClass2(strO, nVar));
                return;
            }
            nVar.onAdLoadFailed(com.thinkup.basead.o0.on.o(com.thinkup.basead.o0.on.mo, com.thinkup.basead.o0.on.on0));
        } catch (Throwable th2) {
            th2.printStackTrace();
            nVar.onAdLoadFailed(com.thinkup.basead.o0.on.o("-9999", th2.getMessage()));
        }
    }

    private void o() {
        o((o) null);
    }

    public final void o(o oVar) {
        if (AnonymousClass4.o[this.mo.ordinal()] != 1) {
            return;
        }
        if (n()) {
            com.thinkup.basead.om.om.o.o(this.m, this.o0);
            if (oVar != null) {
                oVar.onAdCacheLoaded();
                return;
            }
            return;
        }
        if (this.m != null) {
            com.thinkup.basead.om.o.o.o(this.o).o(this.o0, this.m, new o.InterfaceC0498o() { // from class: com.thinkup.basead.om.n.1
                final /* synthetic */ o o;

                public AnonymousClass1(o oVar2) {
                    oVar = oVar2;
                }

                @Override // com.thinkup.basead.om.o.o.InterfaceC0498o
                public final void o(o00 o00Var) {
                }

                @Override // com.thinkup.basead.om.o.o.InterfaceC0498o
                public final void o(o00 o00Var, com.thinkup.basead.o0.om omVar) {
                }

                @Override // com.thinkup.basead.om.o.o.InterfaceC0498o
                public final void o(com.thinkup.basead.om.m.n nVar) {
                    n.o(n.this, nVar);
                }

                @Override // com.thinkup.basead.om.o.o.InterfaceC0498o
                public final void o(o00 o00Var, com.thinkup.basead.om.m.n nVar) {
                    n nVar2 = n.this;
                    com.thinkup.basead.om.om.o.o(nVar2.m, nVar2.o0);
                    o oVar2 = oVar;
                    if (oVar2 != null) {
                        oVar2.onAdCacheLoaded();
                    }
                }
            });
        }
    }

    public final String o(nn0 nn0Var) {
        return this.m.m + this.m.n + this.m.om + nn0Var.oom() + System.currentTimeMillis();
    }

    private void o(com.thinkup.basead.om.m.n nVar) {
        if (nVar == null || !(nVar instanceof com.thinkup.basead.om.n.n)) {
            return;
        }
        this.on = com.thinkup.basead.om.n.o.o() ? com.thinkup.basead.om.n.o.m().o(this.o, this.m, this.o0, (com.thinkup.basead.om.n.n) nVar) : null;
    }

    private void o(ooo oooVar, com.thinkup.basead.o0.om omVar, com.thinkup.basead.on.n nVar, boolean z) {
        if (oooVar != null) {
            com.thinkup.basead.m.m.o(34, oooVar, new mm(this.m, ""));
        }
        if (oooVar instanceof nmn) {
            com.thinkup.core.basead.m.o();
            Context contextOn = o0n.m().on();
            com.thinkup.core.basead.m.o();
            com.thinkup.core.basead.m.m(contextOn, com.thinkup.core.basead.m.o(this.m));
        }
        if (z) {
            try {
                com.thinkup.core.common.o.o.o().m(o0n.m().on(), this.m.o);
            } catch (Throwable unused) {
            }
        }
        if (nVar != null) {
            nVar.onAdLoadFailed(omVar);
        }
    }

    public final void o(o00 o00Var) {
        if (o00Var.om() == 1) {
            com.thinkup.core.common.o.o0.o().m();
            if (o0o.o(this.o, o00Var.m0n())) {
                o00Var.oo0n();
                o00Var.m0n();
                com.thinkup.core.common.o.o0.o().n(o00Var);
            } else {
                o00Var.oo0n();
                o00Var.m0n();
                com.thinkup.core.common.o.o0.o().o(o00Var);
            }
        }
    }

    public final void o(Map<String, Object> map) {
        this.mn = map;
    }

    public com.thinkup.basead.om.m.m o(nn0 nn0Var, oom oomVar, com.thinkup.basead.om.m.n nVar) {
        if (!TextUtils.isEmpty(((o00) this.o0).o0())) {
            com.thinkup.basead.om.n.o0 o0Var = this.on;
            if (o0Var != null) {
                return new com.thinkup.basead.om.m.o(o0Var);
            }
            return null;
        }
        if (TextUtils.equals(nn0Var.oo0m(), com.thinkup.basead.om.o0.m.o)) {
            if (nVar instanceof com.thinkup.basead.om.m.m) {
                return (com.thinkup.basead.om.m.m) nVar;
            }
            return null;
        }
        return new com.thinkup.basead.om.m.o0(nn0Var, oomVar);
    }

    public static /* synthetic */ void o(n nVar, com.thinkup.basead.om.m.n nVar2) {
        if (nVar2 == null || !(nVar2 instanceof com.thinkup.basead.om.n.n)) {
            return;
        }
        nVar.on = com.thinkup.basead.om.n.o.o() ? com.thinkup.basead.om.n.o.m().o(nVar.o, nVar.m, nVar.o0, (com.thinkup.basead.om.n.n) nVar2) : null;
    }

    public static /* synthetic */ void o(n nVar, ooo oooVar, com.thinkup.basead.o0.om omVar, com.thinkup.basead.on.n nVar2, boolean z) {
        if (oooVar != null) {
            com.thinkup.basead.m.m.o(34, oooVar, new mm(nVar.m, ""));
        }
        if (oooVar instanceof nmn) {
            com.thinkup.core.basead.m.o();
            Context contextOn = o0n.m().on();
            com.thinkup.core.basead.m.o();
            com.thinkup.core.basead.m.m(contextOn, com.thinkup.core.basead.m.o(nVar.m));
        }
        if (z) {
            try {
                com.thinkup.core.common.o.o.o().m(o0n.m().on(), nVar.m.o);
            } catch (Throwable unused) {
            }
        }
        if (nVar2 != null) {
            nVar2.onAdLoadFailed(omVar);
        }
    }
}
