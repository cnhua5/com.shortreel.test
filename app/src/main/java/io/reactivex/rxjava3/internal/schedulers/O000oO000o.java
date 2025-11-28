package io.reactivex.rxjava3.internal.schedulers;

import androidx.camera.view.AbstractC1783O0oooO0ooo;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.oOoOoOoO;
import p095OOooOOoo.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.O000oŠO000o͗Š, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O000oO000o implements Callable, oOoOoOoO {

    /* renamed from: O0Oo0ũO0Oo0ಒũ, reason: contains not printable characters */
    public static final FutureTask f15555O0Oo0O0Oo0 = new FutureTask(oOooOoOooO.f2644oOooooOooo, null);

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final ExecutorService f15558O0O0oO0O0o;

    /* renamed from: O0OOoŨO0OOoચŨ, reason: contains not printable characters */
    public Thread f15559O0OOoO0OOo;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public final Runnable f15560oOOoooOOoo;

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public final AtomicReference f15557O00ooO00oo = new AtomicReference();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public final AtomicReference f15556O000oO000o = new AtomicReference();

    public O000oO000o(Runnable runnable, ExecutorService executorService) {
        this.f15560oOOoooOOoo = runnable;
        this.f15558O0O0oO0O0o = executorService;
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public void dispose() {
        AtomicReference atomicReference = this.f15557O00ooO00oo;
        FutureTask futureTask = f15555O0Oo0O0Oo0;
        Future future = (Future) atomicReference.getAndSet(futureTask);
        if (future != null && future != futureTask) {
            future.cancel(this.f15559O0OOoO0OOo != Thread.currentThread());
        }
        Future future2 = (Future) this.f15556O000oO000o.getAndSet(futureTask);
        if (future2 == null || future2 == futureTask) {
            return;
        }
        future2.cancel(this.f15559O0OOoO0OOo != Thread.currentThread());
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public boolean isDisposed() {
        return this.f15557O00ooO00oo.get() == f15555O0Oo0O0Oo0;
    }

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public void m13890oOoOoOoO(Future future) {
        Future future2;
        do {
            future2 = (Future) this.f15556O000oO000o.get();
            if (future2 == f15555O0Oo0O0Oo0) {
                future.cancel(this.f15559O0OOoO0OOo != Thread.currentThread());
                return;
            }
        } while (!AbstractC1783O0oooO0ooo.m4742oOooOoOooO(this.f15556O000oO000o, future2, future));
    }

    @Override // java.util.concurrent.Callable
    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public Void call() {
        this.f15559O0OOoO0OOo = Thread.currentThread();
        try {
            this.f15560oOOoooOOoo.run();
            this.f15559O0OOoO0OOo = null;
            m13890oOoOoOoO(this.f15558O0O0oO0O0o.submit(this));
            return null;
        } catch (Throwable th) {
            this.f15559O0OOoO0OOo = null;
            p124Oo0oOo0o.oOooOoOooO.m2817O0oOoO0oOo(th);
            throw th;
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public void m13892oOooooOooo(Future future) {
        Future future2;
        do {
            future2 = (Future) this.f15557O00ooO00oo.get();
            if (future2 == f15555O0Oo0O0Oo0) {
                future.cancel(this.f15559O0OOoO0OOo != Thread.currentThread());
                return;
            }
        } while (!AbstractC1783O0oooO0ooo.m4742oOooOoOooO(this.f15557O00ooO00oo, future2, future));
    }
}
