package com.kwai.network.a;

import android.os.Handler;

/* loaded from: classes6.dex */
public final class lc implements Runnable {
    public final hc a;
    public final ic b;
    public final Handler c;
    public final nb d;

    public lc(hc hcVar, nb nbVar, ic icVar, Handler handler) {
        this.a = hcVar;
        this.b = icVar;
        this.c = handler;
        this.d = nbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        jd.a("PostProcess image before displaying [%s]", this.b.b);
        hd hdVar = this.b.e.p;
        nb nbVar = this.d;
        nbVar.a = hdVar.a(nbVar.a);
        kc.a(new cc(this.d, this.b, this.a, qc.MEMORY_CACHE), this.b.e.s, this.c, this.a);
    }
}
