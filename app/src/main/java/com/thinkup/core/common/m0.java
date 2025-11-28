package com.thinkup.core.common;

import com.thinkup.core.common.on.o0mm;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes7.dex */
public final class m0 {
    private String m;
    private long m0;
    private boolean mm;
    private on mn;
    private long mo;
    private o0 n;
    private boolean n0;
    private m o0;
    private boolean om;
    private long on;
    private boolean oo;
    private final String o = m0.class.getSimpleName();
    private final List<o> no = new CopyOnWriteArrayList();

    public interface m {
        void o(com.thinkup.core.m.o oVar, int i);
    }

    public class n {

        /* renamed from: com.thinkup.core.common.m0$n$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ m0 o;

            public AnonymousClass1(m0 m0Var) {
                m0Var = m0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                m0.this.o();
            }
        }

        public n(on onVar) {
            m0.this.mn = onVar;
            if (m0.this.om) {
                com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.common.m0.n.1
                    final /* synthetic */ m0 o;

                    public AnonymousClass1(m0 m0Var) {
                        m0Var = m0Var;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        m0.this.o();
                    }
                }, m0.this.mo);
            } else {
                m0.this.o();
            }
        }
    }

    public class o {
        private boolean m;
        private com.thinkup.core.m.o n;
        private int o0;

        /* renamed from: com.thinkup.core.common.m0$o$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ m0 o;

            public AnonymousClass1(m0 m0Var) {
                m0Var = m0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                o.this.o();
            }
        }

        public o(com.thinkup.core.m.o oVar, int i) {
            this.n = oVar;
            this.o0 = i;
            if (!m0.this.om) {
                o();
                return;
            }
            if (m0.this.n0) {
                synchronized (m0.this.no) {
                    try {
                        m0.this.no.add(this);
                    } finally {
                    }
                }
            }
            String unused = m0.this.o;
            if (2 == i) {
                long unused2 = m0.this.on;
            } else {
                long unused3 = m0.this.m0;
            }
            com.thinkup.core.common.ooo.m.m.o().o(new Runnable() { // from class: com.thinkup.core.common.m0.o.1
                final /* synthetic */ m0 o;

                public AnonymousClass1(m0 m0Var) {
                    m0Var = m0Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o.this.o();
                }
            }, 2 == i ? m0.this.on : m0.this.m0);
        }

        public synchronized void o() {
            try {
                if (!this.m) {
                    this.m = true;
                    String unused = m0.this.o;
                    if (2 == this.o0) {
                        long unused2 = m0.this.on;
                    } else {
                        long unused3 = m0.this.m0;
                    }
                    if (m0.this.o0 != null) {
                        m0.this.o0.o(this.n, this.o0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public interface o0 {
        void o(on onVar);
    }

    public m0(String str) {
        this.m = str;
    }

    public final void m() {
        List<o> list;
        if (this.n0) {
            synchronized (this.no) {
                try {
                    try {
                        list = this.no;
                    } catch (Throwable th) {
                        com.thinkup.core.common.oo0.oo.m("callAnotherBiddingByOnlyBid error", th.getMessage() + ", " + com.thinkup.core.common.ooo.o0o.o(th.getStackTrace()), com.thinkup.core.common.n.o0n.m().o0m());
                    }
                    if (list != null && !list.isEmpty()) {
                        for (o oVar : this.no) {
                            if (oVar != null) {
                                oVar.o();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public final long n() {
        if (this.om) {
            return Math.max(this.m0, this.on);
        }
        return 0L;
    }

    public final boolean o0() {
        return this.oo;
    }

    public final boolean oo() {
        return this.om;
    }

    public final void o(com.thinkup.core.o0.n0 n0Var, boolean z) {
        if (n0Var == null) {
            this.om = false;
            return;
        }
        this.n0 = z;
        this.om = n0Var.m() == 1;
        this.on = n0Var.oo();
        this.m0 = n0Var.om();
        this.mo = n0Var.o0();
        if (this.om) {
            return;
        }
        this.on = 0L;
        this.m0 = 0L;
        this.mo = 0L;
    }

    private static boolean o(List<o0mm> list, o0mm o0mmVar) {
        return list == null || list.isEmpty() || com.thinkup.core.common.ooo.n0.o(o0mmVar, list.get(0)) == -1;
    }

    public final void o(on onVar) {
        this.oo = true;
        new n(onVar);
    }

    public final synchronized void o() {
        try {
            if (this.n != null && !this.mm) {
                this.n.o(this.mn);
            }
            this.mm = true;
            this.oo = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void o(com.thinkup.core.m.o oVar, int i) {
        if (oVar != null) {
            new o(oVar, i);
        }
    }

    public final void o(o0 o0Var) {
        this.n = o0Var;
    }

    public final void o(m mVar) {
        this.o0 = mVar;
    }

    private void o(boolean z) {
        this.om = z;
    }
}
