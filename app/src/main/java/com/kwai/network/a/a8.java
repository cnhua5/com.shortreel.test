package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kwai.network.a.b8;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class a8 implements b8.a {
    @Override // com.kwai.network.a.b8.a
    @NonNull
    public ExecutorService a() {
        return new d8(b8.a("async", b8.e.CORE, 3), b8.a("async", b8.e.MAX, 3), b8.a("async", b8.e.KEEP_ALIVE, 60), TimeUnit.SECONDS, new LinkedBlockingQueue(), new b8.c(5, "async"));
    }
}
