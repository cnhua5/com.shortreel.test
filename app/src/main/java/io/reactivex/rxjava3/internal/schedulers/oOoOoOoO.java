package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.oOoOŞoOoO๓Ş, reason: invalid class name */
/* loaded from: classes8.dex */
public final class oOoOoOoO implements Future {

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final p070OOOOoOOOOo.oOoOoOoO f15640oOOoooOOoo;

    public oOoOoOoO(p070OOOOoOOOOo.oOoOoOoO oooooooo) {
        this.f15640oOOoooOOoo = oooooooo;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        this.f15640oOOoooOOoo.dispose();
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return null;
    }
}
