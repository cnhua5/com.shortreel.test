package io.reactivex.rxjava3.internal.schedulers;

import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.O0OooūO0Oooېū, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC5916O0OooO0Ooo extends AbstractC5927oOooOoOooO implements Runnable {
    private static final long serialVersionUID = 1811839108042568751L;

    public RunnableC5916O0OooO0Ooo(Runnable runnable, boolean z) {
        super(runnable, z);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.runner = Thread.currentThread();
        try {
            this.runnable.run();
            this.runner = null;
        } catch (Throwable th) {
            dispose();
            this.runner = null;
            oOooOoOooO.m2817O0oOoO0oOo(th);
            throw th;
        }
    }

    @Override // io.reactivex.rxjava3.internal.schedulers.AbstractC5927oOooOoOooO, java.util.concurrent.atomic.AtomicReference
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }
}
