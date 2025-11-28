package com.thinkup.expressad.m;

import android.content.Context;
import android.text.TextUtils;
import com.thinkup.expressad.foundation.on.m0.o;
import com.thinkup.expressad.m.n0;
import java.util.concurrent.Semaphore;

/* loaded from: classes7.dex */
public final class mo extends com.thinkup.expressad.foundation.on.m0.o {
    public static final int m = 2;
    private static final int m0 = 10;
    public static final int n = 3;
    public static final int o = 1;
    private static final String on = "SocketRequestTask";
    private Context mm;
    private String mn;
    private String n0;
    private com.thinkup.expressad.foundation.o0.o0 nm;
    private boolean nn;
    private String no;
    private boolean o00;
    private boolean o0m;
    private com.thinkup.expressad.m.o.o o0n;
    private int o0o;
    private com.thinkup.expressad.m.o.m oo0;
    private m0 oom;
    private oo ooo;
    private final Semaphore mo = new Semaphore(0);
    private final n0.o oon = new n0.o() { // from class: com.thinkup.expressad.m.mo.1
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.m.n0.o
        public final boolean m(String str) {
            boolean zO = mo.o(mo.this, str);
            if (zO) {
                m();
            }
            return zO;
        }

        @Override // com.thinkup.expressad.m.n0.o
        public final boolean o() {
            return false;
        }

        @Override // com.thinkup.expressad.m.n0.o
        public final boolean o(String str) {
            boolean zO = mo.o(mo.this, str);
            if (zO) {
                m();
            }
            return zO;
        }

        private void m() {
            synchronized (this) {
                try {
                    mo.this.oo0.o(true);
                    if (mo.this.oom != null) {
                        mo.this.oom.o(mo.this.oo0);
                    }
                    mo.n(mo.this);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.thinkup.expressad.m.n0.o
        public final void o(String str, String str2) {
            mo.o(mo.this, str);
            mo.this.oo0.n(str2);
            m();
        }

        @Override // com.thinkup.expressad.m.n0.o
        public final void o(String str, String str2, String str3) {
            if (!TextUtils.isEmpty(str2)) {
                mo.this.oo0.m(str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                mo.this.oo0.n(str3);
            }
            mo.o(mo.this, str);
            m();
        }
    };

    /* renamed from: com.thinkup.expressad.m.mo$1 */
    public class AnonymousClass1 implements n0.o {
        public AnonymousClass1() {
        }

        @Override // com.thinkup.expressad.m.n0.o
        public final boolean m(String str) {
            boolean zO = mo.o(mo.this, str);
            if (zO) {
                m();
            }
            return zO;
        }

        @Override // com.thinkup.expressad.m.n0.o
        public final boolean o() {
            return false;
        }

        @Override // com.thinkup.expressad.m.n0.o
        public final boolean o(String str) {
            boolean zO = mo.o(mo.this, str);
            if (zO) {
                m();
            }
            return zO;
        }

        private void m() {
            synchronized (this) {
                try {
                    mo.this.oo0.o(true);
                    if (mo.this.oom != null) {
                        mo.this.oom.o(mo.this.oo0);
                    }
                    mo.n(mo.this);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.thinkup.expressad.m.n0.o
        public final void o(String str, String str2) {
            mo.o(mo.this, str);
            mo.this.oo0.n(str2);
            m();
        }

        @Override // com.thinkup.expressad.m.n0.o
        public final void o(String str, String str2, String str3) {
            if (!TextUtils.isEmpty(str2)) {
                mo.this.oo0.m(str2);
            }
            if (!TextUtils.isEmpty(str3)) {
                mo.this.oo0.n(str3);
            }
            mo.o(mo.this, str);
            m();
        }
    }

    public mo(com.thinkup.expressad.m.o.n nVar) {
        this.mm = nVar.o();
        this.mn = nVar.m();
        this.n0 = nVar.n();
        this.no = nVar.o0();
        this.nm = nVar.oo();
        this.nn = nVar.om();
        this.o00 = nVar.on();
        this.o0o = nVar.mo();
        this.o0m = nVar.m0();
    }

    private void m0() {
        this.mo.release();
    }

    private void o0() {
        this.mo.acquireUninterruptibly();
    }

    @Override // com.thinkup.expressad.foundation.on.m0.o
    public final void m() {
    }

    @Override // com.thinkup.expressad.foundation.on.m0.o
    public final void n() {
    }

    private String n(String str) {
        if (!this.o0m) {
            return str;
        }
        String strN = com.thinkup.expressad.om.o.n(str);
        if (TextUtils.isEmpty(strN)) {
            return str;
        }
        return str + strN;
    }

    public final void o(oo ooVar) {
        this.ooo = ooVar;
    }

    private boolean m(String str) {
        return mm.o(str, this.oo0);
    }

    public final void o(m0 m0Var) {
        this.oom = m0Var;
    }

    @Override // com.thinkup.expressad.foundation.on.m0.o
    public final void o() {
        com.thinkup.expressad.m.o.m mVar = new com.thinkup.expressad.m.o.m();
        this.oo0 = mVar;
        mVar.oo(this.mn);
        com.thinkup.expressad.m.o.m mVarO = o(this.mn);
        this.oo0 = mVarO;
        if (mVarO != null && !TextUtils.isEmpty(mVarO.oo())) {
            this.oo0.o(true);
        }
        if (this.oo != o.m.RUNNING) {
            m0 m0Var = this.oom;
            if (m0Var != null) {
                m0Var.o(this.oo0);
                return;
            }
            return;
        }
        if (!this.oo0.on()) {
            m0 m0Var2 = this.oom;
            if (m0Var2 != null) {
                m0Var2.o(this.oo0);
                return;
            }
            return;
        }
        com.thinkup.expressad.m.o.o oVar = this.o0n;
        if (oVar != null) {
            this.oo0.o(oVar.om);
        }
        mm.o(this.oo0, this.o0n, this.n0, this.no, this.mm, this.oon, this.oom, this.mo);
    }

    public static /* synthetic */ void n(mo moVar) {
        moVar.mo.release();
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x0148, code lost:
    
        r1.m(true);
        r1.oo(r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x015c A[LOOP:0: B:99:0x0037->B:149:0x015c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0164 A[EDGE_INSN: B:161:0x0164->B:150:0x0164 BREAK  A[LOOP:0: B:99:0x0037->B:149:0x015c], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.thinkup.expressad.m.o.m o(java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.m.mo.o(java.lang.String):com.thinkup.expressad.m.o.m");
    }

    public static /* synthetic */ boolean o(mo moVar, String str) {
        return mm.o(str, moVar.oo0);
    }
}
