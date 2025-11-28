package com.kwai.network.a;

import com.kwai.network.a.e0;

/* loaded from: classes6.dex */
public final class nv implements Runnable {
    public final /* synthetic */ kv a;
    public final /* synthetic */ e0.c b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ e0.b.a d;

    public nv(kv kvVar, e0.c cVar, Object obj, e0.b.a aVar) {
        this.a = kvVar;
        this.b = cVar;
        this.c = obj;
        this.d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e0.b<T> bVar = this.a.b;
        if (bVar != 0) {
            bVar.a(this.b, (e0.c) this.c, this.d);
        }
    }
}
