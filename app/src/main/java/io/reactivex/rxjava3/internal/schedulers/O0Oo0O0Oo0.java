package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: io.reactivex.rxjava3.internal.schedulers.O0Oo0ũO0Oo0ಒũ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class O0Oo0O0Oo0 extends AtomicLong implements ThreadFactory {
    private static final long serialVersionUID = -7789753024099756196L;
    final boolean nonBlocking;
    final String prefix;
    final int priority;

    /* renamed from: io.reactivex.rxjava3.internal.schedulers.O0Oo0ũO0Oo0ಒũ$oOooOęoOooOၑę, reason: invalid class name */
    public static final class oOooOoOooO extends Thread {
        public oOooOoOooO(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public O0Oo0O0Oo0(String str) {
        this(str, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        String str = this.prefix + '-' + incrementAndGet();
        Thread oooooooooo = this.nonBlocking ? new oOooOoOooO(runnable, str) : new Thread(runnable, str);
        oooooooooo.setPriority(this.priority);
        oooooooooo.setDaemon(true);
        return oooooooooo;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return "RxThreadFactory[" + this.prefix + "]";
    }

    public O0Oo0O0Oo0(String str, int i) {
        this(str, i, false);
    }

    public O0Oo0O0Oo0(String str, int i, boolean z) {
        this.prefix = str;
        this.priority = i;
        this.nonBlocking = z;
    }
}
