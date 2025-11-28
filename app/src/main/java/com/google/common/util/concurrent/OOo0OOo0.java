package com.google.common.util.concurrent;

import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;

/* renamed from: com.google.common.util.concurrent.OOo0ŻOOo0૭Ż, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class OOo0OOo0 extends AtomicReference implements Runnable {

    /* renamed from: O000oŠO000o͗Š, reason: contains not printable characters */
    public static final Runnable f12616O000oO000o;

    /* renamed from: oOOooşoOOooವş, reason: contains not printable characters */
    public static final Runnable f12617oOOoooOOoo;

    /* renamed from: com.google.common.util.concurrent.OOo0ŻOOo0૭Ż$oOoOŞoOoO๓Ş, reason: invalid class name */
    public static final class oOoOoOoO implements Runnable {
        public oOoOoOoO() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* renamed from: com.google.common.util.concurrent.OOo0ŻOOo0૭Ż$oOoooĚoOoooюĚ, reason: invalid class name and case insensitive filesystem */
    public static final class RunnableC5252oOooooOooo extends AbstractOwnableSynchronizer implements Runnable {
        private final OOo0OOo0 task;

        /* renamed from: oOoooĚoOoooюĚ, reason: contains not printable characters */
        public final void m11248oOooooOooo(Thread thread) {
            super.setExclusiveOwnerThread(thread);
        }

        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return this.task.toString();
        }

        public RunnableC5252oOooooOooo(OOo0OOo0 oOo0OOo0) {
            this.task = oOo0OOo0;
        }
    }

    static {
        f12617oOOoooOOoo = new oOoOoOoO();
        f12616O000oO000o = new oOoOoOoO();
    }

    /* renamed from: O000oŠO000o͗Š */
    public abstract Object mo11227O000oO000o();

    /* renamed from: O00ooťO00ooӂť */
    public abstract String mo11228O00ooO00oo();

    /* renamed from: O0O0oŦO0O0oࢼŦ, reason: contains not printable characters */
    public final void m11245O0O0oO0O0o(Thread thread) {
        Runnable runnable = (Runnable) get();
        RunnableC5252oOooooOooo runnableC5252oOooooOooo = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof RunnableC5252oOooooOooo;
            if (!z2 && runnable != f12616O000oO000o) {
                break;
            }
            if (z2) {
                runnableC5252oOooooOooo = (RunnableC5252oOooooOooo) runnable;
            }
            i++;
            if (i > 1000) {
                Runnable runnable2 = f12616O000oO000o;
                if (runnable == runnable2 || compareAndSet(runnable, runnable2)) {
                    z = Thread.interrupted() || z;
                    LockSupport.park(runnableC5252oOooooOooo);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    /* renamed from: oOOooşoOOooವş */
    public abstract boolean mo11231oOOoooOOoo();

    /* renamed from: oOoOŞoOoO๓Ş, reason: contains not printable characters */
    public final void m11246oOoOoOoO() {
        Runnable runnable = (Runnable) get();
        if (runnable instanceof Thread) {
            RunnableC5252oOooooOooo runnableC5252oOooooOooo = new RunnableC5252oOooooOooo();
            runnableC5252oOooooOooo.m11248oOooooOooo(Thread.currentThread());
            if (compareAndSet(runnable, runnableC5252oOooooOooo)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (((Runnable) getAndSet(f12617oOOoooOOoo)) == f12616O000oO000o) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    /* renamed from: oOooOęoOooOၑę */
    public abstract void mo11232oOooOoOooO(Throwable th);

    /* renamed from: oOoooĚoOoooюĚ */
    public abstract void mo11233oOooooOooo(Object obj);

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        Object objMo11227O000oO000o = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zMo11231oOOoooOOoo = mo11231oOOoooOOoo();
            if (!zMo11231oOOoooOOoo) {
                try {
                    objMo11227O000oO000o = mo11227O000oO000o();
                } catch (Throwable th) {
                    try {
                        AbstractC5257OoO0oOoO0o.m11264oOOoooOOoo(th);
                        if (!compareAndSet(threadCurrentThread, f12617oOOoooOOoo)) {
                            m11245O0O0oO0O0o(threadCurrentThread);
                        }
                        if (zMo11231oOOoooOOoo) {
                            return;
                        }
                        mo11232oOooOoOooO(th);
                        return;
                    } finally {
                        if (!compareAndSet(threadCurrentThread, f12617oOOoooOOoo)) {
                            m11245O0O0oO0O0o(threadCurrentThread);
                        }
                        if (!zMo11231oOOoooOOoo) {
                            mo11233oOooooOooo(AbstractC5256Oo0oOOo0oO.m11257oOooOoOooO(null));
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = (Runnable) get();
        if (runnable == f12617oOOoooOOoo) {
            str = "running=[DONE]";
        } else if (runnable instanceof RunnableC5252oOooooOooo) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        return str + ", " + mo11228O00ooO00oo();
    }
}
