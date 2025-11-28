package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p070OOOOoOOOOo.oOOoooOOoo;
import p070OOOOoOOOOo.oOoOoOoO;
import p124Oo0oOo0o.oOooOoOooO;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.O0o0OŮO0o0OࢎŮ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC5917O0o0OO0o0O extends AtomicReferenceArray implements Runnable, Callable, oOoOoOoO {
    private static final long serialVersionUID = -6120223772001106981L;
    final Runnable actual;
    final boolean interruptOnCancel;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Object f15588oOOoooOOoo = new Object();

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final Object f15585O000oO000o = new Object();

    /* renamed from: O00ooťO00ooӂť, reason: contains not printable characters */
    public static final Object f15586O00ooO00oo = new Object();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public static final Object f15587O0O0oO0O0o = new Object();

    public RunnableC5917O0o0OO0o0O(Runnable runnable, oOOoooOOoo oooooooooo) {
        this(runnable, oooooooooo, true);
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public void dispose() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == f15587O0O0oO0O0o || obj5 == (obj3 = f15585O000oO000o) || obj5 == (obj4 = f15586O00ooO00oo)) {
                break;
            }
            boolean z = get(2) != Thread.currentThread();
            if (z) {
                obj3 = obj4;
            }
            if (compareAndSet(1, obj5, obj3)) {
                if (obj5 != null) {
                    ((Future) obj5).cancel(z && this.interruptOnCancel);
                }
            }
        }
        do {
            obj = get(0);
            if (obj == f15587O0O0oO0O0o || obj == (obj2 = f15588oOOoooOOoo) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((oOOoooOOoo) obj).mo1520oOooooOooo(this);
    }

    @Override // p070OOOOoOOOOo.oOoOoOoO
    public boolean isDisposed() {
        Object obj = get(0);
        return obj == f15588oOOoooOOoo || obj == f15587O0O0oO0O0o;
    }

    /* renamed from: oOooOęoOooOၑę, reason: contains not printable characters */
    public void m13905oOooOoOooO(Future future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f15587O0O0oO0O0o) {
                return;
            }
            if (obj == f15585O000oO000o) {
                future.cancel(false);
                return;
            } else if (obj == f15586O00ooO00oo) {
                future.cancel(this.interruptOnCancel);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        lazySet(2, Thread.currentThread());
        try {
            this.actual.run();
            Object obj3 = get(0);
            if (obj3 != f15588oOOoooOOoo && compareAndSet(0, obj3, f15587O0O0oO0O0o) && obj3 != null) {
                ((oOOoooOOoo) obj3).mo1520oOooooOooo(this);
            }
            do {
                obj2 = get(1);
                if (obj2 == f15585O000oO000o || obj2 == f15586O00ooO00oo) {
                    break;
                }
            } while (!compareAndSet(1, obj2, f15587O0O0oO0O0o));
            lazySet(2, null);
        } catch (Throwable th) {
            try {
                oOooOoOooO.m2817O0oOoO0oOo(th);
                throw th;
            } catch (Throwable th2) {
                Object obj4 = get(0);
                if (obj4 != f15588oOOoooOOoo && compareAndSet(0, obj4, f15587O0O0oO0O0o) && obj4 != null) {
                    ((oOOoooOOoo) obj4).mo1520oOooooOooo(this);
                }
                do {
                    obj = get(1);
                    if (obj == f15585O000oO000o || obj == f15586O00ooO00oo) {
                        break;
                    }
                } while (!compareAndSet(1, obj, f15587O0O0oO0O0o));
                lazySet(2, null);
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReferenceArray
    public String toString() {
        String str;
        Object obj = get(1);
        if (obj == f15587O0O0oO0O0o) {
            str = "Finished";
        } else if (obj == f15585O000oO000o) {
            str = "Disposed(Sync)";
        } else if (obj == f15586O00ooO00oo) {
            str = "Disposed(Async)";
        } else {
            Object obj2 = get(2);
            if (obj2 == null) {
                str = "Waiting";
            } else {
                str = "Running on " + obj2;
            }
        }
        return RunnableC5917O0o0OO0o0O.class.getSimpleName() + "[" + str + "]";
    }

    public RunnableC5917O0o0OO0o0O(Runnable runnable, oOOoooOOoo oooooooooo, boolean z) {
        super(3);
        this.actual = runnable;
        this.interruptOnCancel = z;
        lazySet(0, oooooooooo);
    }
}
