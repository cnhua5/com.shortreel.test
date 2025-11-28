package com.thinkup.expressad.m;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.thinkup.expressad.foundation.m0.ooo;
import com.thinkup.expressad.foundation.on.m0.o;
import com.thinkup.expressad.m.n0;
import java.util.concurrent.Semaphore;

/* loaded from: classes7.dex */
public final class no extends o0 implements o.InterfaceC0571o {
    private static final String mm = "302";
    public static final int mo = 2;
    public static final int o = 1;
    private oo mn;
    private com.thinkup.expressad.m.o.m n0;
    private boolean nm;
    private Context nn;
    private com.thinkup.expressad.foundation.on.m0.n o00;
    private boolean o0n;
    private com.thinkup.expressad.m.o.o o0o;
    private boolean no = true;
    private Handler o0m = new Handler(Looper.getMainLooper());

    public class o extends com.thinkup.expressad.foundation.on.m0.o {
        private static final int m = 10;
        private String m0;
        private String mm;
        private com.thinkup.expressad.foundation.o0.o0 mn;
        private String mo;
        private boolean n0;
        private int nm;
        private boolean no;
        private final Context on;
        private final Semaphore n = new Semaphore(0);
        private n0.o nn = new n0.o() { // from class: com.thinkup.expressad.m.no.o.1
            @Override // com.thinkup.expressad.m.n0.o
            public final boolean m(String str) {
                boolean zO = o.o(o.this, str);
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
                boolean zO = o.o(o.this, str);
                if (zO) {
                    m();
                }
                return zO;
            }

            private void m() {
                synchronized (no.this) {
                    no.this.n0.o(true);
                    o.o(o.this);
                }
            }

            @Override // com.thinkup.expressad.m.n0.o
            public final void o(String str, String str2) {
                o.o(o.this, str);
                no.this.n0.n(str2);
                m();
            }

            @Override // com.thinkup.expressad.m.n0.o
            public final void o(String str, String str2, String str3) {
                if (!TextUtils.isEmpty(str2)) {
                    no.this.n0.m(str2);
                }
                if (!TextUtils.isEmpty(str3)) {
                    no.this.n0.n(str3);
                }
                o.o(o.this, str);
                m();
            }
        };

        public o(Context context, String str, String str2, String str3, com.thinkup.expressad.foundation.o0.o0 o0Var, boolean z, boolean z2, int i) {
            this.on = context;
            this.m0 = str;
            this.mo = str2;
            this.mm = str3;
            this.mn = o0Var;
            this.n0 = z;
            this.no = z2;
            this.nm = i;
        }

        private void m0() {
            this.n.acquireUninterruptibly();
        }

        private static boolean o(int i) {
            return i == 301 || i == 302 || i == 307;
        }

        private void o0() {
            this.n.release();
        }

        @Override // com.thinkup.expressad.foundation.on.m0.o
        public final void m() {
        }

        @Override // com.thinkup.expressad.foundation.on.m0.o
        public final void n() {
        }

        private static boolean m(int i) {
            return i == 200;
        }

        private static boolean n(String str) {
            return !URLUtil.isNetworkUrl(str);
        }

        private static boolean o0(String str) {
            return str.startsWith("/");
        }

        @Override // com.thinkup.expressad.foundation.on.m0.o
        public final void o() {
            if (no.this.mn != null) {
                oo unused = no.this.mn;
            }
            no.this.n0 = new com.thinkup.expressad.m.o.m();
            no.this.n0.oo(this.m0);
            no.this.n0 = o(this.m0, this.n0, this.no, this.mn, this.nm);
            if (!TextUtils.isEmpty(no.this.n0.oo())) {
                no.this.n0.o(true);
            }
            if (no.this.no && no.this.n0.on()) {
                if (no.this.o0o != null) {
                    no.this.n0.o(no.this.o0o.om);
                }
                nm.o(this.mn, no.this.n0, no.this.o0o, this.mo, this.mm, this.on, this.nn, this.n);
            }
        }

        private boolean m(String str) {
            return nm.o(str, this.mn, no.this.n0);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x01d4 A[EDGE_INSN: B:83:0x01d4->B:75:0x01d4 BREAK  A[LOOP:0: B:21:0x0050->B:74:0x01d0], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private com.thinkup.expressad.m.o.m o(java.lang.String r14, boolean r15, boolean r16, com.thinkup.expressad.foundation.o0.o0 r17, int r18) {
            /*
                Method dump skipped, instructions count: 469
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.m.no.o.o(java.lang.String, boolean, boolean, com.thinkup.expressad.foundation.o0.o0, int):com.thinkup.expressad.m.o.m");
        }

        private static boolean o(String str) {
            return ooo.o.o(str);
        }

        public static /* synthetic */ boolean o(o oVar, String str) {
            return nm.o(str, oVar.mn, no.this.n0);
        }

        public static /* synthetic */ void o(o oVar) {
            oVar.n.release();
        }
    }

    public no(Context context) {
        this.nn = context;
        this.o00 = new com.thinkup.expressad.foundation.on.m0.n(context, 2);
    }

    @Override // com.thinkup.expressad.m.o0
    public final void m() {
        this.no = false;
    }

    private boolean o() {
        return this.no;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void o(String str, oo ooVar, boolean z, String str2, String str3, com.thinkup.expressad.foundation.o0.o0 o0Var, boolean z2, boolean z3, int i) {
        o oVar;
        this.mn = ooVar;
        this.nm = z;
        com.thinkup.expressad.m.o.n nVar = new com.thinkup.expressad.m.o.n();
        nVar.o(this.nn);
        nVar.o(str);
        nVar.n(z);
        nVar.m(str2);
        nVar.n(str3);
        nVar.o(o0Var);
        nVar.o(z2);
        nVar.m(z3);
        nVar.o(i);
        if (str.startsWith("tcp")) {
            mo moVar = new mo(nVar);
            moVar.o(this.mn);
            moVar.o(new m0() { // from class: com.thinkup.expressad.m.no.1
                @Override // com.thinkup.expressad.m.m0
                public final void o(com.thinkup.expressad.m.o.m mVar) {
                    no.this.n0 = mVar;
                }
            });
            oVar = moVar;
        } else {
            oVar = new o(this.nn, str, str2, str3, o0Var, z2, z3, i);
        }
        this.o00.o(oVar, this);
    }

    @Override // com.thinkup.expressad.foundation.on.m0.o.InterfaceC0571o
    public final void o(o.m mVar) {
        if (mVar == o.m.FINISH && this.no) {
            this.o0m.post(new Runnable() { // from class: com.thinkup.expressad.m.no.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (no.this.mn != null) {
                        if (no.this.n0.on()) {
                            oo unused = no.this.mn;
                            com.thinkup.expressad.m.o.m unused2 = no.this.n0;
                        } else {
                            oo unused3 = no.this.mn;
                            com.thinkup.expressad.m.o.m unused4 = no.this.n0;
                            no.this.n0.m0();
                        }
                    }
                }
            });
        }
    }
}
