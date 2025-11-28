package com.thinkup.expressad.splash.o0;

import com.thinkup.expressad.out.o0n;

/* loaded from: classes7.dex */
public class o0 implements com.thinkup.expressad.splash.m.o0 {
    private static final String o = "SplashShowListenerImpl";
    private o0n m;
    private com.thinkup.expressad.foundation.o0.o0 n;
    private boolean o0;
    private Runnable om = new Runnable() { // from class: com.thinkup.expressad.splash.o0.o0.1
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            o0.this.o("show timeout!");
        }
    };
    private n oo;

    /* renamed from: com.thinkup.expressad.splash.o0.o0$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            o0.this.o("show timeout!");
        }
    }

    public o0(n nVar, o0n o0nVar, double d, com.thinkup.expressad.foundation.o0.o0 o0Var) {
        this.oo = nVar;
        this.m = o0nVar;
        this.n = o0Var;
        this.o0 = o(d, o0Var);
    }

    private static void o0() {
    }

    private void om() {
        if (this.m != null) {
            this.m = null;
        }
    }

    private static void oo() {
    }

    @Override // com.thinkup.expressad.splash.m.o0
    public final void m() {
    }

    public final void n() {
        com.thinkup.core.common.n.o0n.m().o(this.om, 10000L);
    }

    @Override // com.thinkup.expressad.splash.m.o0
    public final void o() {
        if (this.om != null) {
            com.thinkup.core.common.n.o0n.m().o0(this.om);
        }
        n nVar = this.oo;
        if (nVar != null) {
            nVar.o = true;
        }
        StringBuffer stringBuffer = new StringBuffer("load_to=");
        stringBuffer.append(this.oo.n());
        stringBuffer.append("&allow_skip=");
        stringBuffer.append(this.oo.o0() ? 1 : 0);
        stringBuffer.append("&countdown=");
        stringBuffer.append(this.oo.oo());
        stringBuffer.append("&");
        o0n o0nVar = this.m;
        if (o0nVar == null || this.o0) {
            return;
        }
        o0nVar.o();
    }

    @Override // com.thinkup.expressad.splash.m.o0
    public final void o(String str) {
        n nVar = this.oo;
        if (nVar != null) {
            nVar.o = false;
        }
        o0n o0nVar = this.m;
        if (o0nVar != null) {
            o0nVar.o(str);
        }
    }

    @Override // com.thinkup.expressad.splash.m.o0
    public final void o(com.thinkup.expressad.foundation.o0.o0 o0Var) {
        o0n o0nVar = this.m;
        if (o0nVar == null || this.o0) {
            return;
        }
        o0nVar.o(o0Var);
    }

    @Override // com.thinkup.expressad.splash.m.o0
    public final void o(int i) {
        if (i != 1 && i != 2 && i != 6 && i != 11) {
            i = -999;
        }
        o0n o0nVar = this.m;
        if (o0nVar != null) {
            o0nVar.o(i);
        }
        n nVar = this.oo;
        if (nVar != null) {
            nVar.o = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean o(double r8, com.thinkup.expressad.foundation.o0.o0 r10) {
        /*
            r0 = 0
            com.thinkup.expressad.foundation.m.m r1 = com.thinkup.expressad.foundation.m.m.n()     // Catch: java.lang.Exception -> L55
            java.lang.String r1 = r1.om()     // Catch: java.lang.Exception -> L55
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L55
            if (r1 != 0) goto L25
            com.thinkup.expressad.om.m.o()     // Catch: java.lang.Exception -> L55
            com.thinkup.expressad.om.o r1 = com.thinkup.expressad.om.m.m()     // Catch: java.lang.Exception -> L55
            if (r1 == 0) goto L25
            long r2 = r1.n0()     // Catch: java.lang.Exception -> L55
            r4 = 1000(0x3e8, double:4.94E-321)
            long r2 = r2 * r4
            long r6 = r1.oon()     // Catch: java.lang.Exception -> L55
            long r6 = r6 * r4
            goto L28
        L25:
            r2 = 0
            r6 = r2
        L28:
            r1 = 1
            if (r10 == 0) goto L38
            boolean r2 = r10.o(r6, r2)     // Catch: java.lang.Exception -> L55
            if (r2 == 0) goto L35
            r10.on(r1)     // Catch: java.lang.Exception -> L55
            return r1
        L35:
            r10.on(r0)     // Catch: java.lang.Exception -> L55
        L38:
            if (r10 == 0) goto L55
            boolean r10 = r10.on0()     // Catch: java.lang.Exception -> L55
            if (r10 != 0) goto L55
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r10 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r10 != 0) goto L47
            return r0
        L47:
            java.util.Random r10 = new java.util.Random     // Catch: java.lang.Exception -> L55
            r10.<init>()     // Catch: java.lang.Exception -> L55
            double r2 = r10.nextDouble()     // Catch: java.lang.Exception -> L55
            int r8 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r8 <= 0) goto L55
            return r1
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.expressad.splash.o0.o0.o(double, com.thinkup.expressad.foundation.o0.o0):boolean");
    }
}
