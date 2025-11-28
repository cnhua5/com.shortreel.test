package com.kwai.network.a;

import com.kwai.network.a.e0;
import kotlin.Unit;

/* loaded from: classes6.dex */
public final class pv implements Runnable {
    public final /* synthetic */ kv a;
    public final /* synthetic */ e0.c b;
    public final /* synthetic */ q6 c;
    public final /* synthetic */ e0.b.a d;

    public pv(kv kvVar, e0.c cVar, q6 q6Var, e0.b.a aVar) {
        this.a = kvVar;
        this.b = cVar;
        this.c = q6Var;
        this.d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e0.b<T> bVar = this.a.b;
        if (bVar != 0) {
            e0.c cVar = this.b;
            RuntimeException runtimeException = new RuntimeException("商业化业务后台服务返回错误 message: " + this.c.b);
            e0.b.a aVar = this.d;
            q6 q6Var = this.c;
            aVar.a = q6Var.c;
            aVar.b = q6Var.b;
            Unit unit = Unit.INSTANCE;
            bVar.a(cVar, (Exception) runtimeException, aVar);
        }
    }
}
