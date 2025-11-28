package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import p070OOOOoOOOOo.oOoOoOoO;
import p095OOooOOoo.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.oOooOęoOooOၑę, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC5927oOooOoOooO extends AtomicReference implements oOoOoOoO {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final FutureTask f15641O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final FutureTask f15642oOOoooOOoo;
    private static final long serialVersionUID = 1811839108042568751L;
    protected final boolean interruptOnCancel;
    protected final Runnable runnable;
    protected Thread runner;

    static {
        Runnable runnable = oOooOoOooO.f2644oOooooOooo;
        f15642oOOoooOOoo = new FutureTask(runnable, null);
        f15641O000oO000o = new FutureTask(runnable, null);
    }

    public AbstractC5927oOooOoOooO(Runnable runnable, boolean z) {
        this.runnable = runnable;
        this.interruptOnCancel = z;
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public final void dispose() {
        FutureTask futureTask;
        Future future = (Future) get();
        if (future == f15642oOOoooOOoo || future == (futureTask = f15641O000oO000o) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        m13919oOooOoOooO(future);
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public final boolean isDisposed() {
        Future future = (Future) get();
        return future == f15642oOOoooOOoo || future == f15641O000oO000o;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public final void m13919oOooOoOooO(Future future) {
        if (this.runner == Thread.currentThread()) {
            future.cancel(false);
        } else {
            future.cancel(this.interruptOnCancel);
        }
    }

    /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
    public final void m13920oOooooOooo(Future future) {
        Future future2;
        do {
            future2 = (Future) get();
            if (future2 == f15642oOOoooOOoo) {
                return;
            }
            if (future2 == f15641O000oO000o) {
                m13919oOooOoOooO(future);
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        String str;
        Future future = (Future) get();
        if (future == f15642oOOoooOOoo) {
            str = "Finished";
        } else if (future == f15641O000oO000o) {
            str = "Disposed";
        } else if (this.runner != null) {
            str = "Running on " + this.runner;
        } else {
            str = "Waiting";
        }
        return getClass().getSimpleName() + "[" + str + "]";
    }
}
