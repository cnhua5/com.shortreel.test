package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.Callable;
import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.O0o00ŬO0o00̹Ŭ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O0o00O0o00 extends AbstractC5927oOooOoOooO implements Callable {
    private static final long serialVersionUID = 1811839108042568751L;

    public O0o00O0o00(Runnable runnable, boolean z) {
        super(runnable, z);
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Void call() {
        this.runner = Thread.currentThread();
        try {
            try {
                this.runnable.run();
                return null;
            } finally {
                lazySet(AbstractC5927oOooOoOooO.f15642oOOoooOOoo);
                this.runner = null;
            }
        } catch (Throwable th) {
            oOooOoOooO.m2817O0oOoO0oOo(th);
            throw th;
        }
    }

    @Override // io.reactivex.rxjava3.internal.schedulers.AbstractC5927oOooOoOooO, java.util.concurrent.atomic.AtomicReference
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
