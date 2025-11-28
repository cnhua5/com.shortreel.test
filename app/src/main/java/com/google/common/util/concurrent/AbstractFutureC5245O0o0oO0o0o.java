package com.google.common.util.concurrent;

import com.google.common.collect.OOOoOOOo;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.common.util.concurrent.O0o0oůO0o0oͻů, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractFutureC5245O0o0oO0o0o extends OOOoOOOo implements Future {
    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return mo11235oOooOoOooO().cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return mo11235oOooOoOooO().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return mo11235oOooOoOooO().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return mo11235oOooOoOooO().isDone();
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public abstract Future mo11235oOooOoOooO();

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return mo11235oOooOoOooO().get(j, timeUnit);
    }
}
