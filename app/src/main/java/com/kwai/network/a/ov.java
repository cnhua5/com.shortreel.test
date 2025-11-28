package com.kwai.network.a;

import com.kwai.network.a.e0;

/* loaded from: classes6.dex */
public final class ov implements Runnable {
    public final /* synthetic */ kv a;
    public final /* synthetic */ e0.c b;
    public final /* synthetic */ q6 c;
    public final /* synthetic */ e0.b.a d;

    public ov(kv kvVar, e0.c cVar, q6 q6Var, e0.b.a aVar) {
        this.a = kvVar;
        this.b = cVar;
        this.c = q6Var;
        this.d = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        e0.b<T> bVar = this.a.b;
        if (bVar != 0) {
            bVar.a(this.b, (e0.c) this.c.a, this.d);
        }
    }
}
