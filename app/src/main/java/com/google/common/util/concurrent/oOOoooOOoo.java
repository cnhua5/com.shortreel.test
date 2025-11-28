package com.google.common.util.concurrent;

import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* renamed from: com.google.common.util.concurrent.oOOooşoOOooವş, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class oOOoooOOoo extends AbstractExecutorService implements InterfaceExecutorServiceC5254Oo0OoOo0Oo {
    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Runnable runnable, Object obj) {
        return OoOO0OoOO0.m11269Oooo0Oooo0(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Oo00oOo00o submit(Runnable runnable) {
        return (Oo00oOo00o) super.submit(runnable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Oo00oOo00o submit(Runnable runnable, Object obj) {
        return (Oo00oOo00o) super.submit(runnable, obj);
    }

    @Override // java.util.concurrent.AbstractExecutorService
    public final RunnableFuture newTaskFor(Callable callable) {
        return OoOO0OoOO0.m11270OoooOooo(callable);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Oo00oOo00o submit(Callable callable) {
        return (Oo00oOo00o) super.submit(callable);
    }
}
