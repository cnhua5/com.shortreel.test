package com.kwai.network.a;

import com.kwai.network.a.e0;

/* loaded from: classes6.dex */
public final class sv implements Runnable {
    public final /* synthetic */ kv a;
    public final /* synthetic */ Exception b;
    public final /* synthetic */ e0.c c;
    public final /* synthetic */ e0.b.a d;

    public sv(kv kvVar, Exception exc, e0.c cVar, e0.b.a aVar) {
        this.a = kvVar;
        this.b = exc;
        this.c = cVar;
        this.d = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nd.b("NetworkService", this.b.getMessage(), this.b);
        this.a.b.a(this.c, (Exception) new RuntimeException("Json.fromJson error", this.b), this.d);
    }
}
