package com.thinkup.basead.om.o;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.basead.m.n.n;
import com.thinkup.basead.n0.o0;
import com.thinkup.basead.o0.om;
import com.thinkup.basead.o0.on;
import com.thinkup.basead.om.n.n;
import com.thinkup.core.api.AdError;
import com.thinkup.core.common.n.o0m;
import com.thinkup.core.common.n.o0n;
import com.thinkup.core.common.n0.o0o;
import com.thinkup.core.common.o.oo;
import com.thinkup.core.common.on.nmo;
import com.thinkup.core.common.on.nn0;
import com.thinkup.core.common.on.o00;
import com.thinkup.core.common.on.oom;
import com.thinkup.core.common.ooo.m.m;
import com.thinkup.core.common.ooo.omm;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class o {
    private static volatile o o0;
    private Context n;
    ConcurrentHashMap<String, Boolean> o = new ConcurrentHashMap<>(3);
    ConcurrentHashMap<String, n> m = new ConcurrentHashMap<>(2);

    /* renamed from: com.thinkup.basead.om.o.o$2, reason: invalid class name */
    public class AnonymousClass2 implements o0o {
        final /* synthetic */ InterfaceC0498o m;
        final /* synthetic */ oom o;

        public AnonymousClass2(oom oomVar, InterfaceC0498o interfaceC0498o) {
            this.o = oomVar;
            this.m = interfaceC0498o;
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadCanceled(int i) {
            InterfaceC0498o interfaceC0498o = this.m;
            if (interfaceC0498o != null) {
                interfaceC0498o.o((o00) null, on.o(on.mo, "Cancel Request."));
            }
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadError(int i, String str, AdError adError) {
            InterfaceC0498o interfaceC0498o = this.m;
            if (interfaceC0498o != null) {
                interfaceC0498o.o((o00) null, on.o(on.mo, str));
            }
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadFinish(int i, Object obj) {
            o00 o00VarO;
            try {
                oom oomVar = this.o;
                o00VarO = oo.o(oomVar.o, (JSONObject) obj, oomVar.om, false);
            } catch (Exception unused) {
                o00VarO = null;
            }
            if (o00VarO == null) {
                InterfaceC0498o interfaceC0498o = this.m;
                if (interfaceC0498o != null) {
                    interfaceC0498o.o((o00) null, on.o(on.mo, obj != null ? obj.toString() : "No Ad Return."));
                    return;
                }
                return;
            }
            o00VarO.o0(this.o.nm);
            o.this.o(o00VarO, this.o);
            com.thinkup.core.common.o.o oVarO = com.thinkup.core.common.o.o.o();
            Context context = o.this.n;
            oom oomVar2 = this.o;
            oVarO.o(context, oomVar2.n, oomVar2.o, obj.toString());
            InterfaceC0498o interfaceC0498o2 = this.m;
            if (interfaceC0498o2 != null) {
                interfaceC0498o2.o(o00VarO);
            }
            o.this.m(o00VarO, this.o, this.m);
        }

        @Override // com.thinkup.core.common.n0.o0o
        public final void onLoadStart(int i) {
        }
    }

    /* renamed from: com.thinkup.basead.om.o.o$o, reason: collision with other inner class name */
    public interface InterfaceC0498o {
        void o(com.thinkup.basead.om.m.n nVar);

        void o(o00 o00Var);

        void o(o00 o00Var, om omVar);

        void o(o00 o00Var, com.thinkup.basead.om.m.n nVar);
    }

    private o(Context context) {
        this.n = context.getApplicationContext();
    }

    private void m(oom oomVar, InterfaceC0498o interfaceC0498o) {
        o00 o00VarO;
        try {
            o00VarO = o(oomVar);
            try {
                o00VarO.o0(oomVar.nm);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            o00VarO = null;
        }
        if (o00VarO == null) {
            new com.thinkup.basead.mo.o(oomVar).o(0, (o0o) new AnonymousClass2(oomVar, interfaceC0498o));
        } else {
            o(o00VarO, oomVar, interfaceC0498o, false);
        }
    }

    public static o o(Context context) {
        if (o0 == null) {
            synchronized (o.class) {
                try {
                    if (o0 == null) {
                        o0 = new o(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(final o00 o00Var, final oom oomVar, final InterfaceC0498o interfaceC0498o) {
        if (TextUtils.isEmpty(o00Var.o0()) && o00Var.no() == 2) {
            new o0(this.n, o00Var, oomVar).o(new o0.o() { // from class: com.thinkup.basead.om.o.o.4
                @Override // com.thinkup.basead.n0.o0.o
                public final void o(o00 o00Var2) {
                    o.this.o(o00Var2, oomVar, interfaceC0498o);
                }

                @Override // com.thinkup.basead.n0.o0.o
                public final void o(String str, String str2) {
                    interfaceC0498o.o(o00Var, on.o(on.o0o, "[" + str + "," + str2 + "]"));
                }
            });
        } else {
            o(o00Var, oomVar, interfaceC0498o);
        }
    }

    public final void o(final oom oomVar, final InterfaceC0498o interfaceC0498o) {
        if (this.o.contains(oomVar.m + oomVar.o)) {
            if (this.o.get(oomVar.m + oomVar.o).booleanValue()) {
                interfaceC0498o.o((o00) null, on.o(on.on, on.oon));
                return;
            }
        }
        this.o.put(oomVar.m + oomVar.o, Boolean.TRUE);
        m.o().m(new Runnable() { // from class: com.thinkup.basead.om.o.o.1
            @Override // java.lang.Runnable
            public final void run() {
                o.o(o.this, oomVar, interfaceC0498o);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(o00 o00Var, oom oomVar, InterfaceC0498o interfaceC0498o, boolean z) {
        if (interfaceC0498o != null) {
            interfaceC0498o.o(o00Var);
        }
        if (z) {
            if (com.thinkup.basead.om.n.o.o() && com.thinkup.basead.om.n.o.m().o(o00Var, oomVar)) {
                m(o00Var, oomVar, interfaceC0498o);
                return;
            }
            return;
        }
        m(o00Var, oomVar, interfaceC0498o);
    }

    public final void o(final nn0 nn0Var, final oom oomVar, final InterfaceC0498o interfaceC0498o) {
        m.o().m(new Runnable() { // from class: com.thinkup.basead.om.o.o.3
            @Override // java.lang.Runnable
            public final void run() {
                nn0 nn0Var2 = nn0Var;
                if (nn0Var2 == null || !(nn0Var2 instanceof o00)) {
                    return;
                }
                if (!TextUtils.isEmpty(((o00) nn0Var2).o0())) {
                    if (com.thinkup.basead.om.n.o.o()) {
                        com.thinkup.basead.om.n.o.m().o((o00) nn0Var);
                        o.this.o((o00) nn0Var, oomVar, interfaceC0498o, true);
                        return;
                    }
                    return;
                }
                if (nn0Var.no() != 2 || nn0Var.nmn()) {
                    return;
                }
                String strO0 = com.thinkup.core.common.o.o.o().o0(o.this.n, oomVar.o);
                if (TextUtils.isEmpty(strO0)) {
                    return;
                }
                new o0(o.this.n, (o00) nn0Var, oomVar).o(new o0.o() { // from class: com.thinkup.basead.om.o.o.3.1
                    @Override // com.thinkup.basead.n0.o0.o
                    public final void o(String str, String str2) {
                    }

                    @Override // com.thinkup.basead.n0.o0.o
                    public final void o(o00 o00Var) {
                        InterfaceC0498o interfaceC0498o2 = interfaceC0498o;
                        if (interfaceC0498o2 != null) {
                            interfaceC0498o2.o(o00Var, (com.thinkup.basead.om.m.n) null);
                        }
                    }
                }, strO0);
            }
        });
    }

    public final void o(final o00 o00Var, final oom oomVar, final InterfaceC0498o interfaceC0498o) {
        com.thinkup.basead.om.om.o.o(oomVar, o00Var);
        if (!TextUtils.isEmpty(o00Var.o0())) {
            if (com.thinkup.basead.om.n.o.o()) {
                com.thinkup.basead.om.n.o.m().o(o00Var, oomVar, new com.thinkup.basead.om.n.oo() { // from class: com.thinkup.basead.om.o.o.5
                    @Override // com.thinkup.basead.om.n.oo
                    public final void m(n nVar) {
                        o.this.o.put(oomVar.m + oomVar.o, Boolean.FALSE);
                        InterfaceC0498o interfaceC0498o2 = interfaceC0498o;
                        if (interfaceC0498o2 != null) {
                            interfaceC0498o2.o(o00Var, nVar);
                        }
                    }

                    @Override // com.thinkup.basead.om.n.oo
                    public final void o(n nVar) {
                        InterfaceC0498o interfaceC0498o2 = interfaceC0498o;
                        if (interfaceC0498o2 != null) {
                            interfaceC0498o2.o(nVar);
                        }
                    }

                    @Override // com.thinkup.basead.om.n.oo
                    public final void o(om omVar) {
                        o.this.o.put(oomVar.m + oomVar.o, Boolean.FALSE);
                        InterfaceC0498o interfaceC0498o2 = interfaceC0498o;
                        if (interfaceC0498o2 != null) {
                            interfaceC0498o2.o(o00Var, omVar);
                        }
                    }
                });
                return;
            } else {
                if (interfaceC0498o != null) {
                    interfaceC0498o.o(o00Var, on.o(on.o0m, on.n0o));
                    return;
                }
                return;
            }
        }
        if (!TextUtils.equals(o00Var.oo0m(), com.thinkup.basead.om.o0.m.o)) {
            com.thinkup.basead.m.om.o();
            com.thinkup.basead.m.om.o(oomVar.m, o00Var, oomVar, new n.m() { // from class: com.thinkup.basead.om.o.o.6
                @Override // com.thinkup.basead.m.n.n.m
                public final void o() {
                    o.this.o.put(oomVar.m + oomVar.o, Boolean.FALSE);
                    InterfaceC0498o interfaceC0498o2 = interfaceC0498o;
                    if (interfaceC0498o2 != null) {
                        interfaceC0498o2.o(o00Var, (com.thinkup.basead.om.m.n) null);
                    }
                }

                @Override // com.thinkup.basead.m.n.n.m
                public final void o(om omVar) {
                    o.this.o.put(oomVar.m + oomVar.o, Boolean.FALSE);
                    InterfaceC0498o interfaceC0498o2 = interfaceC0498o;
                    if (interfaceC0498o2 != null) {
                        interfaceC0498o2.o(o00Var, omVar);
                    }
                }
            });
        } else if (interfaceC0498o != null) {
            interfaceC0498o.o(o00Var, on.o(on.o0n, on.n0m));
        }
    }

    public final o00 o(oom oomVar) {
        nmo nmoVarO = com.thinkup.core.common.o.o.o().o(this.n, oomVar.o);
        o00 o00VarO = null;
        if (nmoVarO != null && !TextUtils.isEmpty(nmoVarO.o())) {
            try {
                o00VarO = oo.o(oomVar.o, new JSONObject(nmoVarO.o()), oomVar.om, false);
                o00VarO.o0(nmoVarO.m());
            } catch (Throwable unused) {
            }
            if (o00VarO != null) {
                o(o00VarO, oomVar);
            }
        }
        return o00VarO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(o00 o00Var, oom oomVar) {
        if (o00Var == null || oomVar == null) {
            return;
        }
        o00Var.m0(oomVar.o0);
        o00Var.mmm(oomVar.o0n);
        o00Var.mmn(oomVar.oo0);
        o0m o0mVarN = o0n.m().n();
        if (o0mVarN != null && o0mVarN.o()) {
            o0mVarN.fillDataFetchStatus(this.n, o00Var, oomVar);
        } else {
            o00Var.no(0);
        }
        com.thinkup.basead.om.om.m.o(o00Var);
        if (oomVar.om == 67) {
            com.thinkup.core.common.oo.n.o(this.n).o(o00Var.oom(), o00Var.o0nm());
            com.thinkup.core.common.oo.m.o(this.n).o(o00Var.oon(), o00Var.o0nm());
        }
        omm.o();
        com.thinkup.basead.m.oo.o.o();
    }

    public static /* synthetic */ void o(o oVar, oom oomVar, InterfaceC0498o interfaceC0498o) {
        o00 o00VarO;
        try {
            o00VarO = oVar.o(oomVar);
            try {
                o00VarO.o0(oomVar.nm);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            o00VarO = null;
        }
        if (o00VarO == null) {
            new com.thinkup.basead.mo.o(oomVar).o(0, (o0o) oVar.new AnonymousClass2(oomVar, interfaceC0498o));
        } else {
            oVar.o(o00VarO, oomVar, interfaceC0498o, false);
        }
    }
}
