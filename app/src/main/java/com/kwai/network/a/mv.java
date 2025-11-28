package com.kwai.network.a;

import com.kwai.network.a.e0;

/* loaded from: classes6.dex */
public final class mv implements Runnable {
    public final /* synthetic */ kv a;
    public final /* synthetic */ e0.c b;
    public final /* synthetic */ e0.b.a c;

    public mv(kv kvVar, e0.c cVar, e0.b.a aVar) {
        this.a = kvVar;
        this.b = cVar;
        this.c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e0.b<T> bVar = this.a.b;
        if (bVar != 0) {
            bVar.a(this.b, (Exception) new RuntimeException("alliance response is null"), this.c);
        }
    }
}
