package com.kwai.network.a;

import java.util.concurrent.ExecutorService;

/* loaded from: classes6.dex */
public class wv implements h0 {
    @Override // com.kwai.network.a.h0
    public void a(Runnable runnable, long j) {
        k8.a(runnable, j);
    }

    @Override // com.kwai.network.a.h0
    public ExecutorService e() {
        return k8.a;
    }

    @Override // com.kwai.network.a.h0
    public void a(Runnable runnable) {
        k8.b.post(runnable);
    }
}
